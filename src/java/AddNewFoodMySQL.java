/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import controller.DBConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Food;

/**
 *
 * @author natth
 */
@WebServlet(urlPatterns = {"/AddNewFoodMySQL"})
public class AddNewFoodMySQL extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            HttpSession session = request.getSession();
            Food userinfo = (Food) session.getAttribute("user");
            String foodName = request.getParameter("foodName");
            String foodType = request.getParameter("foodType");
            String[] nutrient = request.getParameterValues("nutrient");
            String hotLevel = request.getParameter("hotLevel");
            int foodPrice = Integer.parseInt(request.getParameter("foodPrice"));
            
        if (foodName == null || foodName.trim().isEmpty() || nutrient == null || nutrient.length == 0 || hotLevel == null ) {
            response.sendRedirect("error.html");
            return;
        }
    
        if (userinfo == null) {
            Food food = new Food();
            food.setFoodType(foodType);
            food.setHotLevel(hotLevel);
            food.setFoodPrice(foodPrice);
            food.setFoodName(foodName);
            food.setNutrient(nutrient);
        
            DBConnection dbConnection = new DBConnection();
            boolean result = false;
            
            Food existing = (Food) session.getAttribute("food");
            
            if (existing != null && existing.getFoodName().equals(foodName)) {
                result = dbConnection.updateFood(food);
            } else {
                    result = dbConnection.insertNewFood(food);
            }
            
            if (!result) {
                System.out.println(">>> AddNewFoodMySQL ERROR");
            }
        
            session.setAttribute("food", food);
            ServletContext sc = getServletContext();
            RequestDispatcher rd = sc.getRequestDispatcher("/addNewFoodSuccess.jsp");
            rd.forward(request, response);
            
        } else {
            Food food = new Food();
            food.setFoodType(foodType);
            food.setHotLevel(hotLevel);
            food.setFoodPrice(foodPrice);
            food.setFoodName(foodName);
            food.setNutrient(nutrient);
        
            DBConnection dbConnection = new DBConnection();
            boolean result = false;
            
            Food existing = (Food) session.getAttribute("food");
            
            if (existing != null && existing.getFoodName().equals(foodName)) {
                result = dbConnection.updateFood(food);
            } else {
                    result = dbConnection.insertNewFood(food);
            }
            
            if (!result) {
                System.out.println(">>> AddNewFoodMySQL ERROR");
            }
        
            session.setAttribute("food", food);
            ServletContext sc = getServletContext();
            RequestDispatcher rd = sc.getRequestDispatcher("/addNewFoodSuccess.jsp");
            rd.forward(request, response);
            }
        } catch (Exception e) {
                response.sendRedirect("error.html");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
