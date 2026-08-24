package model;

public class Ingredients {


    private String ingredientID;
    private String ingredientName;
    private int stockQuantity;
    private String unit;

    public Ingredients(String ingredientID,
                      String ingredientName,
                      int stockQuantity,
                      String unit) {

        this.ingredientID = ingredientID;
        this.ingredientName = ingredientName;
        this.stockQuantity = stockQuantity;
        this.unit = unit;

    }

    // Getters

    public String getIngredientID() {
        return ingredientID;
    }

    public String getIngredientName() {
        return ingredientName;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getUnit() {
        return unit;
    }

    // Setters

    public void setIngredientID(String ingredientID) {
        this.ingredientID = ingredientID;
    }

    public void setIngredientName(String ingredientName) {
        this.ingredientName = ingredientName;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    // Business Methods

    public void addStock(int quantity) {

        stockQuantity += quantity;

    }

    public boolean useStock(int quantity) {

        if (quantity > stockQuantity) {

            return false;

        }

        stockQuantity -= quantity;

        return true;

    }

    // Display Information

    public void displayInfo() {

        System.out.println(this);

    }

    @Override
    public String toString() {

        return """
               ===== Ingredient =====
               ID: %s
               Name: %s
               Stock: %d %s
               """.formatted(
                ingredientID,
                ingredientName,
                stockQuantity,
                unit
        );

    }

}