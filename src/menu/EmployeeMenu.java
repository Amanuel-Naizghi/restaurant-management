package menu;

import java.util.ArrayList;
import java.util.Scanner;

import model.Delivery;
import model.Employee;
import model.Manager;
import model.Staff;
import dao.employee.*;
import helper.InputHelper;

public class EmployeeMenu {

    private final Scanner input;
	private EmployeeDAO employeeDAO;
    
    // sharing input from MainMenu
    public EmployeeMenu(Scanner input) {

        this.input = input;
        this.employeeDAO = new EmployeeDAO();

    }
    
    
 // Starts the Employee Management Menu

	 public void start() {
	
	     int choice;
	
	     do {
	
	         System.out.println("\n========== Employee Management ==========");
	         System.out.println("1. Add Employee");
	         System.out.println("2. View Employee");
	         System.out.println("3. View All Employees");
	         System.out.println("4. Update Employee");
	         System.out.println("5. Delete Employee");

	
	         choice = InputHelper.readInt(input, "Enter your choice: ");
	
	         switch (choice) {
	
	             case 1:
	                 addEmployee();
	                 break;
	
	             case 2:
	                 viewEmployee();
	                 break;
	
	             case 3:
	                 viewAllEmployees();
	                 break;
	
	             case 4:
	                 updateEmployee();
	                 break;
	
	             case 5:
	                 deleteEmployee();
	                 break;
	
	             case 0:
	                 System.out.println("Returning to Main Menu...");
	                 break;
	
	             default:
	                 System.out.println("Invalid choice.");
	
	         }
	
	     } while (choice != 0);
	
	 }


	 // Displays the employee type menu
	
	 private void addEmployee() {
	
	     int choice;
	
	     System.out.println("\n----- Add Employee -----");
	     System.out.println("1. Manager");
	     System.out.println("2. Staff");
	     System.out.println("3. Delivery");
	     
	     choice = InputHelper.readInt(input, "Enter your choice: ");//Integer validation applied for the choice input
	     switch(choice) {
	
	         case 1:
	             addManager();
	             break;
	
	         case 2:
	             addStaff();
	             break;
	
	         case 3:
	             addDelivery();
	             break;
	
	         default:
	             System.out.println("Invalid choice.");
	
	     }
	
	 }
	 
	 
	// For adding a new manager from user input by using getEmployeeInfo method
	 
	 private void addManager() {

	     String[] info = getEmployeeInfo();

	     if (info == null) {
	         return;
	     }

	     double salary = InputHelper.readPositiveDouble(input, "Annual Salary: ");
	     int managedStaff = InputHelper.readInt(input, "Managed Staff: ");

	     Manager manager = new Manager(

	             info[0],
	             info[1],
	             info[2],
	             info[3],
	             info[4],
	             info[5],
	             info[6],
	             info[7],
	             managedStaff,
	             salary

	     );

	     if (employeeDAO.addManager(manager)) {

	         System.out.println("\nManager added successfully.");

	     } else {

	         System.out.println("\nFailed to add manager.");

	     }

	 }
	
	
	// For adding a new staff from user input by using getEmployeeInfo method
	 private void addStaff() {

	     String[] info = getEmployeeInfo();

	     if (info == null) {
	         return;
	     }

	     String shift = InputHelper.readString(input, "Shift Schedule: ");
	     double rate = InputHelper.readPositiveDouble(input, "Hourly Rate: ");

	     Staff staff = new Staff(

	             info[0],
	             info[1],
	             info[2],
	             info[3],
	             info[4],
	             info[5],
	             info[6],
	             info[7],
	             shift,
	             rate

	     );

	     if (employeeDAO.addStaff(staff)) {

	         System.out.println("Staff member added.");

	     } else {

	         System.out.println("Failed.");

	     }

	 }
	
	// For adding a new delivery person from user input by using getEmployeeInfo method
	 private void addDelivery() {

	     String[] info = getEmployeeInfo();

	     if (info == null) {
	         return;
	     }

	     String plate = InputHelper.readString(input, "Vehicle Plate: ");
	     String license = InputHelper.readString(input, "Driver License Number: ");
	     double rate = InputHelper.readPositiveDouble(input, "Hourly Rate: ");

	     Delivery delivery = new Delivery(

	             info[0],
	             info[1],
	             info[2],
	             info[3],
	             info[4],
	             info[5],
	             info[6],
	             info[7],
	             plate,
	             license,
	             rate

	     );

	     if (employeeDAO.addDelivery(delivery)) {

	         System.out.println("Delivery employee added.");

	     } else {

	         System.out.println("Failed.");

	     }

	 }
	
	// Displays all employees

	private void viewAllEmployees() {

	    ArrayList<Employee> employees =
	            employeeDAO.getAllEmployees();

	    if(employees.isEmpty()) {

	        System.out.println("No employees found.");

	        return;

	    }

	    for(Employee employee : employees) {

	        employee.displayInfo();

	        System.out.println("-------------------------");

	    }

	}
	 
	// Collects common employee information

	private String[] getEmployeeInfo() {

	    String[] info = new String[8];

	    info[0] = InputHelper.readString(input, "Employee ID: ",4);

	    // Check for duplicate Employee ID
	    if (employeeDAO.getEmployeeById(info[0]) != null) {

	        System.out.println("Employee ID already exists.");
	        return null;

	    }

	    info[1] = InputHelper.readString(input, "First Name: ");
	    info[2] = InputHelper.readString(input, "Last Name: ");
	    info[3] = InputHelper.readString(input, "Email: ");
	    info[4] = String.valueOf(InputHelper.readInt(input, "Phone Number: "));
	    info[5] = InputHelper.readString(input, "Job Title: ");
	    info[6] = InputHelper.readDate(input, "Hire Date (yyyy-mm-dd): ");

	    System.out.print("Fire Date (yyyy-mm-dd, leave blank if none): ");

	    info[7] = InputHelper.readOptionalDate(
	            input,
	            "Fire Date (yyyy-mm-dd, leave blank if none): ");

	    return info;

	}
	
	// Displays one employee

	private void viewEmployee() {

	    String id = InputHelper.readString(input, "Enter Employee ID: ");

	    Employee employee = employeeDAO.getEmployeeById(id);

	    if (employee != null) {

	        employee.displayInfo();

	    } else {

	        System.out.println("Employee not found.");

	    }

	}
	
	// Updates an existing employee

	private void updateEmployee() {

	    System.out.println("\n----- Update Employee -----");

	    String id = InputHelper.readString(input, "Enter Employee ID: ");

	    Employee employee = employeeDAO.getEmployeeById(id);

	    if (employee == null) {

	        System.out.println("Employee not found.");
	        return;

	    }

	    employee.displayInfo();

	    // Redirect to the correct update menu based on employee type
	    if (employee instanceof Manager) {

	        updateManager((Manager) employee);

	    } else if (employee instanceof Staff) {

	        updateStaff((Staff) employee);

	    } else if (employee instanceof Delivery) {

	        updateDelivery((Delivery) employee);

	    }

	}
	
	// Updates manager information

	private void updateManager(Manager manager) {

	    int choice;

	    do {

	        System.out.println("\n===== Update Manager =====");
	        System.out.println("1. First Name");
	        System.out.println("2. Last Name");
	        System.out.println("3. Email");
	        System.out.println("4. Phone Number");
	        System.out.println("5. Job Title");
	        System.out.println("6. Annual Salary");
	        System.out.println("7. Managed Staff");
	        System.out.println("0. Save & Exit");

	        choice = InputHelper.readInt(input, "Choice: ");

	        switch (choice) {

	            case 1:
	                manager.setFirstName(
	                        InputHelper.readString(input, "New First Name: "));
	                break;

	            case 2:
	                manager.setLastName(
	                        InputHelper.readString(input, "New Last Name: "));
	                break;

	            case 3:
	                manager.setEmail(
	                        InputHelper.readString(input, "New Email: "));
	                break;

	            case 4:
	                manager.setPhoneNum(
	                		String.valueOf(InputHelper.readInt(input, "Phone Number: ")));
	                break;

	            case 5:
	                manager.setJobTitle(
	                        InputHelper.readString(input, "New Job Title: "));
	                break;

	            case 6:
	                manager.setAnnualSalary(
	                        InputHelper.readPositiveDouble(input, "New Annual Salary: "));
	                break;

	            case 7:
	                manager.setManagedStaff(
	                        InputHelper.readPositiveInt(input, "Managed Staff: "));
	                break;

	            case 0:
	                break;

	            default:
	                System.out.println("Invalid choice.");

	        }

	    } while (choice != 0);

	    if (employeeDAO.updateManager(manager)) {

	        System.out.println("\nManager updated successfully.");

	    } else {

	        System.out.println("\nUpdate failed.");

	    }

	}
	
	// Updates staff information

	private void updateStaff(Staff staff) {

	    int choice;

	    do {

	        System.out.println("\n===== Update Staff =====");
	        System.out.println("1. First Name");
	        System.out.println("2. Last Name");
	        System.out.println("3. Email");
	        System.out.println("4. Phone Number");
	        System.out.println("5. Job Title");
	        System.out.println("6. Shift Schedule");
	        System.out.println("7. Hourly Rate");
	        System.out.println("0. Save & Exit");

	        choice = InputHelper.readInt(input, "Choice: ");

	        switch (choice) {

	            case 1:
	                staff.setFirstName(
	                        InputHelper.readString(input, "New First Name: "));
	                break;

	            case 2:
	                staff.setLastName(
	                        InputHelper.readString(input, "New Last Name: "));
	                break;

	            case 3:
	                staff.setEmail(
	                        InputHelper.readString(input, "New Email: "));
	                break;

	            case 4:
	                staff.setPhoneNum(
	                		String.valueOf(InputHelper.readInt(input, "Phone Number: ")));
	                break;

	            case 5:
	                staff.setJobTitle(
	                        InputHelper.readString(input, "New Job Title: "));
	                break;

	            case 6:
	                staff.setShiftSchedule(
	                        InputHelper.readString(input, "New Shift Schedule: "));
	                break;

	            case 7:
	                staff.setHourlyRate(
	                        InputHelper.readPositiveDouble(input, "New Hourly Rate: "));
	                break;

	            case 0:
	                break;

	            default:
	                System.out.println("Invalid choice.");

	        }

	    } while (choice != 0);

	    if (employeeDAO.updateStaff(staff)) {

	        System.out.println("\nStaff updated successfully.");

	    } else {

	        System.out.println("\nUpdate failed.");

	    }

	}
	
	// Updates delivery employee information

	private void updateDelivery(Delivery delivery) {

	    int choice;

	    do {

	        System.out.println("\n===== Update Delivery =====");
	        System.out.println("1. First Name");
	        System.out.println("2. Last Name");
	        System.out.println("3. Email");
	        System.out.println("4. Phone Number");
	        System.out.println("5. Job Title");
	        System.out.println("6. Vehicle Plate");
	        System.out.println("7. Driver License");
	        System.out.println("8. Hourly Rate");
	        System.out.println("0. Save & Exit");

	        choice = InputHelper.readInt(input, "Choice: ");

	        switch (choice) {

	            case 1:
	                delivery.setFirstName(
	                        InputHelper.readString(input, "New First Name: "));
	                break;

	            case 2:
	                delivery.setLastName(
	                        InputHelper.readString(input, "New Last Name: "));
	                break;

	            case 3:
	                delivery.setEmail(
	                        InputHelper.readString(input, "New Email: "));
	                break;

	            case 4:
	                delivery.setPhoneNum(
	                		String.valueOf(InputHelper.readInt(input, "Phone Number: ")));
	                break;

	            case 5:
	                delivery.setJobTitle(
	                        InputHelper.readString(input, "New Job Title: "));
	                break;

	            case 6:
	                delivery.setAssignedVehiclePlate(
	                        InputHelper.readString(input, "New Vehicle Plate: "));
	                break;

	            case 7:
	                delivery.setDriverLicenseNum(
	                        InputHelper.readString(input, "New Driver License: "));
	                break;

	            case 8:
	                delivery.setHourlyRate(
	                        InputHelper.readPositiveDouble(input, "New Hourly Rate: "));
	                break;

	            case 0:
	                break;

	            default:
	                System.out.println("Invalid choice.");

	        }

	    } while (choice != 0);

	    if (employeeDAO.updateDelivery(delivery)) {

	        System.out.println("\nDelivery employee updated.");

	    } else {

	        System.out.println("\nUpdate failed.");

	    }

	}
	
	// Deletes an employee

	private void deleteEmployee() {

	    System.out.println("\n----- Delete Employee -----");

	    String id = InputHelper.readString(input, "Enter Employee ID: ");

	    Employee employee = employeeDAO.getEmployeeById(id);

	    if (employee == null) {

	        System.out.println("Employee not found.");
	        return;

	    }

	    employee.displayInfo();

	    if (InputHelper.confirmYesNo(input,
	            "\nDelete this employee? (Y/N): ")) {

	        if (employeeDAO.deleteEmployee(id)) {

	            System.out.println("Employee deleted successfully.");

	        } else {

	            System.out.println("Delete failed.");

	        }

	    } else {

	        System.out.println("Delete cancelled.");

	    }

	}
    
}