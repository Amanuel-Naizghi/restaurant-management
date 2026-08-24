package model;

public class Manager extends Employee {


    private int managedStaff;
    private double annualSalary;

    public Manager(String id, String firstName, String lastName, String email, String phoneNum, String jobTitle, String hireDate, String fireDate, int managedStaff, double annualSalary) {

        super(id, firstName, lastName, email, phoneNum,
              jobTitle, hireDate, fireDate, "Manager");

        this.managedStaff = managedStaff;
        this.annualSalary = annualSalary;
    }

    // Getters & Setters

    public int getManagedStaff() {
        return managedStaff;
    }

    public void setManagedStaff(int managedStaff) {
        this.managedStaff = managedStaff;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) {
        this.annualSalary = annualSalary;
    }

    // Business Methods

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nManaged Staff: " + managedStaff
                + "\nAnnual Salary: $" + annualSalary;
    }
}