/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author natth
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Food;


public class DBConnection {
    String url = "jdbc:mysql://localhost:3306/srikai";
    String user = "root";
    String password = "uBu_12345678!?";
    
    public boolean insertNewFood(Food food) {
        boolean result = false;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
        
            String foodName = food.getFoodName();
            String foodType = food.getFoodType();
            String hotLevel = food.getHotLevel();
            int foodPrice = food.getFoodPrice();

        
            String[] nutrients = food.getNutrient();
            String joinedNutrient = (nutrients != null) ? String.join(", ", nutrients) : "";

        
            String sql = "INSERT INTO food (name, type, nutrient, hotLevel, price) VALUES ('"
                + foodName + "', '"
                + foodType + "', '"
                + joinedNutrient + "', '"
                + hotLevel + "', "
                + foodPrice + ")";

            System.out.println(">>> SQL Query: " + sql);

            Statement stmt = connection.createStatement();
            int rows = stmt.executeUpdate(sql);

            if (rows > 0) {
                result = true;
            }

            stmt.close();
            connection.close();
            System.out.println(">>> Connection closed");

        } catch (ClassNotFoundException e) {
            System.out.println(">>> JDBC Driver not found");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println(">>> SQL Error");
            e.printStackTrace();
        } 
        return result;
    }
    
    public boolean updateFood(Food food) {
        boolean result = false;
        
        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            String[] nutrients = food.getNutrient();
            String joinedNutrient = (nutrients != null) ? String.join(", ", nutrients) : "";
            
            String sql = "UPDATE food SET "
                        + "type = '" + food.getFoodType().replace("'", "''") + "', "
                        + "nutrient = '" + joinedNutrient.replace("'", "''") + "', "
                        + "hotLevel = '" + food.getHotLevel().replace("'", "''") + "', "
                        + "price = " + food.getFoodPrice() + " "
                        + "WHERE name = '" + food.getFoodName().replace("'", "''") + "' "
                        + "AND type = '" + food.getFoodType().replace("'", "''") + "'";
            
            Statement statement = connection.createStatement();
            int i = statement.executeUpdate(sql);
            
            if (i > 0) {
                result = true;
            }
            
            statement.close();
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
    
     public List<Food> retrieveAllFood() {
        List<Food> foods = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);

            String sql = "SELECT * FROM food";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Food food = new Food();
                food.setFoodName(rs.getString("name").trim());
                food.setFoodType(rs.getString("type").trim());
                food.setHotLevel(rs.getString("hotLevel").trim());
                food.setFoodPrice(rs.getInt("price"));

                String nutrient = rs.getString("nutrient");
                if (nutrient != null && !nutrient.trim().isEmpty()) {
                    food.setNutrient(nutrient.split(",\\s*"));
                } else {
                    food.setNutrient(new String[0]);
                }

                foods.add(food);
            }

            rs.close();
            stmt.close();
            connection.close();

        } catch (ClassNotFoundException e) {
            System.out.println(">>> JDBC Driver not found");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println(">>> SQL Error");
            e.printStackTrace();
        }

        return foods;
    }   

}