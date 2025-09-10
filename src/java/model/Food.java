/*
    Getter & Setter User
 */
package model;

/**
 *
 * @author natth
 */
public class Food {

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public void setNutrient(String[] nutrient) {
        this.nutrient = nutrient;
    }

    public void setHotLevel(String hotLevel) {
        this.hotLevel = hotLevel;
    }

    public void setFoodPrice(int foodPrice) {
        this.foodPrice = foodPrice;
    }

    public String getFoodName() {
        return foodName;
    }

    public String getFoodType() {
        return foodType;
    }

    public String[] getNutrient() {
        return nutrient;
    }

    public String getHotLevel() {
        return hotLevel;
    }

    public int getFoodPrice() {
        return foodPrice;
    }
    
    String foodName;
    String foodType;
    String[] nutrient;
    String hotLevel;
    int foodPrice;

    public void setName(String name) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void setPrice(int price) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}