package model;

public class Delivery extends Employee {

    private String assignedVehiclePlate;
    private String driverLicenseNum;
    private double hourlyRate;


    public Delivery(String id, String firstName, String lastName, String email, String phoneNum, String jobTitle, String hireDate, String fireDate, String assignedVehiclePlate, String driverLicenseNum, double hourlyRate) {

        super(id, firstName, lastName, email, phoneNum,
              jobTitle, hireDate, fireDate,"Delivery");

        this.assignedVehiclePlate = assignedVehiclePlate;
        this.driverLicenseNum = driverLicenseNum;
        this.hourlyRate = hourlyRate;
    }

    // Getters & Setters

    public String getAssignedVehiclePlate() {
        return assignedVehiclePlate;
    }

    public void setAssignedVehiclePlate(String assignedVehiclePlate) {
        this.assignedVehiclePlate = assignedVehiclePlate;
    }

    public String getDriverLicenseNum() {
        return driverLicenseNum;
    }

    public void setDriverLicenseNum(String driverLicenseNum) {
        this.driverLicenseNum = driverLicenseNum;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    // Business Methods

    @Override
    public String getRole() {
        return "Delivery";
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nVehicle Plate: " + assignedVehiclePlate
                + "\nDriver License: " + driverLicenseNum
                + "\nHourly Rate: $" + hourlyRate;
    }
}