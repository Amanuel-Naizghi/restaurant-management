package model;

public class Staff extends Employee {

    private String shiftSchedule;
    private double hourlyRate;


    public Staff(String id, String firstName, String lastName, String email, String phoneNum, String jobTitle, String hireDate, String fireDate, String shiftSchedule, double hourlyRate) {

        super(id, firstName, lastName, email, phoneNum,
              jobTitle, hireDate, fireDate, "Staff");

        this.shiftSchedule = shiftSchedule;
        this.hourlyRate = hourlyRate;
    }

    // Getters & Setters

    public String getShiftSchedule() {
        return shiftSchedule;
    }

    public void setShiftSchedule(String shiftSchedule) {
        this.shiftSchedule = shiftSchedule;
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
        return "Staff";
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nShift Schedule: " + shiftSchedule
                + "\nHourly Rate: $" + hourlyRate;
    }
}