package model;

public class MenuItems {

    // ==========================================
    // Attributes
    // ==========================================

    private String itemID;
    private String itemName;
    private String category;
    private double price;
    private boolean available;


    public MenuItems(String itemID, String itemName, String category, double price, boolean available) {

        this.itemID = itemID;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.available = available;

    }

    // Getters

    public String getItemID() {
        return itemID;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Business Methods

    public void updatePrice(double price) {

        this.price = price;

    }

    public void updateAvailability(boolean available) {

        this.available = available;

    }

    // Display Information

    public void displayInfo() {

        System.out.println(this);

    }

    @Override
    public String toString() {

        return """
               ===== Menu Item =====
               ID: %s
               Name: %s
               Category: %s
               Price: $%.2f
               Available: %s
               """.formatted(
                itemID,
                itemName,
                category,
                price,
                available ? "Yes" : "No"
        );

    }

}