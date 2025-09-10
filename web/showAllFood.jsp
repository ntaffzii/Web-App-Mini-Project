<%-- 
    Document   : showAllFood
    Created on : 22 July 2025, 3:25:02 pm
    Author     : natth
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList" %>
<%@page import="model.Food" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h2>รายการอาหารทั้งหมด</h2>
        <%
            ArrayList<Food> foods = (ArrayList<Food>) session.getAttribute("foods");
            int index = 1;

            for (Food food : foods) {
                String[] nutrients = food.getNutrient();
                out.println(index + ". " + food.getFoodName()  + ", " +  food.getFoodType() + ", " + String.join(", ", nutrients) + ", " + food.getHotLevel() + ", " + food.getFoodPrice() + " บาท" + "<br/>");
                index++;
            }            
        %>
        <br/> <a href="index.html">กลับหน้าหลัก</a>
    </body>
</html>
