<%-- 
    Document   : addNewFoodSuccess
    Created on : 15 July 2025, 12:40:47 pm
    Author     : natth
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import = "model.Food" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>addNewFoodSuccess</title>
    </head>
    <body>
        <h2>ข้อมูลอาหาร</h2>
        <% 
            Food food = (Food) session.getAttribute("food"); 
            String[] nutrients = food.getNutrient();
        %>
        ข้อมูลเดิม : <%= food.getFoodName() %>, <%= food.getFoodType() %>, <%= String.join(", ", nutrients)  %>, <%= food.getHotLevel() %>, <%= food.getFoodPrice() %><br/>
        <br/> ชื่อ: <%= food.getFoodName() %> <br/>
        ประเภท : <%= food.getFoodType() %> <br/>
        สารอาหาร : <%= String.join(", ", nutrients) %> <br/>
        รสเผ็ด : <%= food.getHotLevel() %> <br/>
        ราคา : <%= food.getFoodPrice() %> บาท <br/>
        <br/> <a href="updateFoodMySQL" >แก้ไขข้อมูล</a>
        &nbsp;&nbsp; <a href="index.html" >กลับหน้าหลัก</a>
    </body>
</html>
