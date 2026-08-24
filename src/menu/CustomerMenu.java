package menu;

import java.util.ArrayList;
import java.util.Scanner;

import dao.CustomerDAO;
import helper.InputHelper;
import model.Customer;

// This class enables us to do CRUD operations for customer info

public class CustomerMenu {
	
     private final Scanner input;
     private final CustomerDAO customerDAO;
	
	 public CustomerMenu(Scanner input) {

	        // Reuse the Scanner created in MainMenu
	        this.input = input;
	        this.customerDAO = new CustomerDAO();

	 }
	
 // Methods for getting input from user and calling the DAO classes for query implementation
	
	 public void start() {

	        int choice;

	        do {

	            System.out.println("\n========== Customer Management ==========");
	            System.out.println("1. Add Customer");
	            System.out.println("2. View Customer");
	            System.out.println("3. View All Customers");
	            System.out.println("4. Update Customer");
	            System.out.println("5. Delete Customer");
	            System.out.println("0. Back");

	            choice = InputHelper.readInt(input, "Enter your choice: ");
	            
	            switch (choice) {

	                case 1:
	                    addCustomer();
	                    break;

	                case 2:
	                    viewCustomer();
	                    break;

	                case 3:
	                    viewAllCustomers();
	                    break;

	                case 4:
	                    updateCustomer();
	                    break;

	                case 5:
	                    deleteCustomer();
	                    break;

	                case 0:
	                    break;

	                default:
	                    System.out.println("Invalid choice.");

	            }

	        } while (choice != 0);

	    }
    
	 
	 // For adding new customer to our data
	 
	 private void addCustomer() {

		    System.out.println("\n----- Add Customer -----");

		    String id = InputHelper.readString(input, "Customer ID: ",4);// 4 indicate that our standard length for our db is no longer than 4 char
		    if (customerDAO.getCustomerById(id) != null) {

		        System.out.println("Customer ID already exists.");
		        return;

		    }

		    String firstName = InputHelper.readString(input, "First Name: ");
		    String lastName = InputHelper.readString(input, "Last Name: ");
		    String email = InputHelper.readString(input, "Email: ");
		    String phone = String.valueOf(InputHelper.readInt(input, "Phone Number: "));
		    String address = InputHelper.readString(input, "Address: ");
		    int points = InputHelper.readPositiveInt(input, "Loyalty Points: ");

		    Customer customer = new Customer(
		            id,
		            firstName,
		            lastName,
		            email,
		            phone,
		            address,
		            points
		    );

		    if (customerDAO.addCustomer(customer)) {

		        System.out.println("\nCustomer added successfully.");

		    } else {

		        System.out.println("\nFailed to add customer.");

		    }

		}
	 
	// Displays customer info based on the give id#
    
	 private void viewCustomer() {

		    System.out.println("\n----- View Customer -----");

		    String id = InputHelper.readString(input, "Customer ID: ");

		    Customer customer = customerDAO.getCustomerById(id);

		    if (customer != null) {

		        customer.displayInfo();

		    } else {

		        System.out.println("Customer not found.");

		    }

		}
    
    private void viewAllCustomers() {

        ArrayList<Customer> customers =
                customerDAO.getAllCustomers();

        if (customers.isEmpty()) {

            System.out.println("No customers found.");
            return;

        }

        for (Customer customer : customers) {

            customer.displayInfo();

            System.out.println("-------------------------");

        }

    }
    

 // Updates an existing customer's information

    private void updateCustomer() {

        System.out.println("\n----- Update Customer -----");

        String id = InputHelper.readString(input, "Customer ID: ");

        Customer customer = customerDAO.getCustomerById(id);

        if (customer == null) {

            System.out.println("Customer not found.");
            return;

        }

        customer.displayInfo();

        int choice;

        do {

            System.out.println("\n===== Update Customer =====");
            System.out.println("1. First Name");
            System.out.println("2. Last Name");
            System.out.println("3. Email");
            System.out.println("4. Phone Number");
            System.out.println("5. Address");
            System.out.println("6. Loyalty Points");
            System.out.println("0. Save & Exit");

            choice = InputHelper.readInt(input, "Choice: ");

            switch (choice) {

                case 1:
                    customer.setFirstName(
                            InputHelper.readString(input, "New First Name: "));
                    break;

                case 2:
                    customer.setLastName(
                            InputHelper.readString(input, "New Last Name: "));
                    break;

                case 3:
                    customer.setEmail(
                            InputHelper.readString(input, "New Email: "));
                    break;

                case 4:
                    customer.setPhoneNum(
                    		String.valueOf(InputHelper.readInt(input, "Phone Number: ")));
                    break;

                case 5:
                    customer.setAddress(
                            InputHelper.readString(input, "New Address: "));
                    break;

                case 6:
                    customer.setLoyaltyPoints(
                            InputHelper.readPositiveInt(input, "New Loyalty Points: "));
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");

            }

        } while (choice != 0);

        if (customerDAO.updateCustomer(customer)) {

            System.out.println("\nCustomer updated successfully.");

        } else {

            System.out.println("\nUpdate failed.");

        }

    }
    

	// Deletes a customer from the database

    private void deleteCustomer() {

        System.out.println("\n----- Delete Customer -----");

        String id = InputHelper.readString(input, "Customer ID: ");

        Customer customer = customerDAO.getCustomerById(id);

        if (customer == null) {

            System.out.println("Customer not found.");
            return;

        }

        customer.displayInfo();

        String answer = InputHelper.readString(input,
                "\nDelete this customer? (Y/N): ");

        if (answer.equalsIgnoreCase("Y")) {

            if (customerDAO.deleteCustomer(id)) {

                System.out.println("Customer deleted successfully.");

            } else {

                System.out.println("Delete failed.");

            }

        } else {

            System.out.println("Delete cancelled.");

        }

    }

}
