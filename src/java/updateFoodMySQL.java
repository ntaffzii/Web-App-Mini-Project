
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import model.Food;

@WebServlet("/updateFoodMySQL")
public class updateFoodMySQL extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        Food food = (Food) request.getSession().getAttribute("food");
        
        StringBuilder nutrients = new StringBuilder();
        
        if (food.getNutrient() != null) {
            for (String n : food.getNutrient()) {
                nutrients.append(n).append(", ");
            }
            if (nutrients.length() > 0) {
                nutrients.setLength(nutrients.length() - 2);
            }
        }
      
        out.println("<html><body>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>updateFood</title>");
        out.println("<h2>แก้ไขข้อมูลอาหาร</h2>");
        out.println("<form action='AddNewFoodMySQL' method='post'>");
        out.println("ชื่อ: <input type='text' name='foodName' value='" + food.getFoodName() + "'><br/>");
        String[] types = {"ต้ม", "ผัด", "แกง", "ทอด", "ยำ"};
        out.println("ประเภท: <select name='foodType'>");
        
        for (String type : types) {
            String selected = type.equals(food.getFoodType()) ? "selected" : "";
            out.println("<option value='" + type + "' " + selected + ">" + type + "</option>");
        }
        
        out.println("</select><br/>");
        
        String[] allNutrients = {"โปรตีน", "ไขมัน", "วิตามิน", "คาร์โบไฮเดรต"};
        
        out.println("<br>สารอาหาร:<br/>");  
        List<String> selectedNutrients = Arrays.asList(food.getNutrient());
        
        for (String n : allNutrients) {
            String checked = selectedNutrients.contains(n) ? "checked" : "";
            out.println("<input type='checkbox' name='nutrient' value='" + n + "' " + checked + ">" + n + "<br/>");
        }
        
        String[] levels = {"ไม่เผ็ด", "เผ็ดน้อย", "เผ็ดมาก"};
        out.println("<br>รสเผ็ด:<br/>");
        
        for (String level : levels) {
            String checked = level.equals(food.getHotLevel()) ? "checked" : "";
            out.println("<input type='radio' name='hotLevel' value='" + level + "' " + checked + ">" + level + "<br/>");
        }
        
        out.println("<br>ราคา: <input type='text' name='foodPrice' value='" + food.getFoodPrice() + "'><br/>");
        out.println("<br><input type='submit' value='บันทึกข้อมูลใหม่'>");
        out.println("</form>");
        out.println("</body></html>");
    } 
}
