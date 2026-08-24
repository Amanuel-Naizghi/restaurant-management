package model;

/**
 * Person is the abstract parent class for all people in the restaurant system.
 * It contains the common information shared by Customers and Employees.
 */

public abstract class Person {
	private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNum;


    public Person(String id, String firstName,String lastName, String email,String phoneNum) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNum = phoneNum;
    }

    // Getters

    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    // ==========================
    // Setters
    // ==========================

    public void setId(String id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    // ==========================
    // Business Methods
    // ==========================

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getRole() {
        return "Person";
    }

    public abstract void displayInfo();

    @Override
    public String toString() {
        return "ID: " + id +
               "\nName: " + getFullName() +
               "\nEmail: " + email +
               "\nPhone: " + phoneNum;
    }
}
