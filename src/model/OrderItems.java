package model;

public class OrderItems {



	private int orderItemID;
	private String orderID;
	private String itemID;
	private int quantity;
	private double subtotal;

	public OrderItems(
	        int orderItemID,
	        String orderID,
	        String itemID,
	        int quantity,
	        double subtotal) {

	    this.orderItemID = orderItemID;
	    this.orderID = orderID;
	    this.itemID = itemID;
	    this.quantity = quantity;
	    this.subtotal = subtotal;

	}

    // Getters

    public String getOrderID() {
        return orderID;
    }

    public String getItemID() {
        return itemID;
    }

    public int getQuantity() {
        return quantity;
    }
    
    public int getOrderItemID() {
        return orderItemID;
    }

    public double getSubtotal() {
        return subtotal;
    }

    // Setters

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public void setOrderItemID(int orderItemID) {
        this.orderItemID = orderItemID;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    // Display Information

    public void displayInfo() {

        System.out.println(this);

    }

    @Override
    public String toString() {

        return """
               ===== Order Item =====
               Order Item ID: %d
               Order ID: %s
               Item ID: %s
               Quantity: %d
               Subtotal: $%.2f
               """.formatted(
                orderItemID,
                orderID,
                itemID,
                quantity,
                subtotal
        );

    }

}