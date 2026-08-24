package model;

public abstract class Employee extends Person {


    private String jobTitle;
    private String hireDate;
    private String fireDate;
    private String employeeType;


    public Employee(String id, String firstName, String lastName, String email, String phoneNum, String jobTitle, String hireDate, String fireDate,String employeeType) {

        super(id, firstName, lastName, email, phoneNum);

        this.jobTitle = jobTitle;
        this.hireDate = hireDate;
        this.fireDate = fireDate;
        this.employeeType = employeeType;
    }

    // Getters

    public String getJobTitle() {
        return jobTitle;
    }

    public String getHireDate() {
        return hireDate;
    }

    public String getFireDate() {
        return fireDate;
    }
    
    public String getEmployeeType() {
        return employeeType;
    }

    // Setters

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

    public void setFireDate(String fireDate) {
        this.fireDate = fireDate;
    }
    
    public void setEmployeeType(String employeeType) {
        this.employeeType = employeeType;
    }

    // Business Methods


    public void updateJobTitle(String newTitle) {
        this.jobTitle = newTitle;
    }

    public void terminateEmployment(String fireDate) {
        this.fireDate = fireDate;
    }

    @Override
    public String getRole() {
        return "Employee";
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nJob Title: " + jobTitle +
                "\nHire Date: " + hireDate +
                "\nFire Date: " + fireDate;
    }
}