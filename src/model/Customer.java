package model;

public class Customer extends Person {

    private String address;
    private int loyaltyPoints;


    public Customer(String id, String firstName, String lastName, String email, String phoneNum,  String address, int loyaltyPoints) {

        super(id, firstName, lastName, email, phoneNum);

        this.address = address;
        this.loyaltyPoints = loyaltyPoints;
    }

    // Getters

    public String getAddress() {
        return address;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    // Setters

    public void setAddress(String address) {
        this.address = address;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    // Business Methods

    public void addLoyaltyPoints(int points) {
        loyaltyPoints += points;
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    @Override
    public void displayInfo() {

        System.out.println("===== Customer Information =====");
        System.out.println(this);// Automatically calls toString

    }

    @Override
    public String toString() {

        return super.toString() +
                "\nAddress: " + address +
                "\nLoyalty Points: " + loyaltyPoints;
    }
}