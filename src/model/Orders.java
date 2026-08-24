package model;

public class Orders {

    // ==========================================
    // Attributes
    // ==========================================

    private String orderID;
    private String customerID;
    private String employeeID;
    private String orderDate;
    private String status;
    private double subtotal;
    private double discount;
    private double tax;

    private static final double GST = 0.05;

    private double tip;

    private double totalAmount;


    public Orders(String orderID, String customerID,String employeeID, String orderDate, String status,
            double subtotal,
            double discount,
            double tax,
            double tip,
            double totalAmount) {

        this.orderID = orderID;
        this.customerID = customerID;
        this.employeeID = employeeID;
        this.orderDate = orderDate;
        this.status = status;
        this.subtotal = subtotal;
        this.discount = discount;
        this.tax = tax;
        this.tip = tip;
        this.totalAmount = totalAmount;


    }

    // Getters

    public String getOrderID() {
        return orderID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public String getStatus() {
        return status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
    
    public double getSubtotal() {
        return subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTax() {
        return tax;
    }

    public double getTip() {
        return tip;
    }

    // Setters

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public void setTip(double tip) {
        this.tip = tip;
    }

    // Business Methods

    public void updateStatus(String status) {

        this.status = status;

    }

    public void addToSubtotal(double amount) {

        subtotal += amount;

    }
    
    public void calculateTax() {

        tax = (subtotal - discount) * GST;

    }
    
    public void calculateTotal() {

        totalAmount = subtotal - discount + tax + tip;

    }

    // Display Information

    public void displayInfo() {

        System.out.println(this);

    }

    @Override
    public String toString() {

        return """
               ===== Order =====
               Order ID: %s
               Customer ID: %s
               Employee ID: %s
               Order Date: %s
               Status: %s
               -----------------------
               Subtotal: $%.2f
               Discount: $%.2f
               GST (5%%): $%.2f
               Tip: $%.2f
               -----------------------
               Total: $%.2f
               """.formatted(
                orderID,
                customerID,
                employeeID,
                orderDate,
                status,
                subtotal,
                discount,
                tax,
                tip,
                totalAmount
        );

    }

}