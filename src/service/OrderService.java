package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import dao.CustomerDAO;
import dao.MenuItemDAO;
import dao.OrderDAO;
import dao.OrderItemDAO;
import dao.employee.EmployeeDAO;
import helper.InputHelper;
import model.Customer;
import model.Employee;
import model.MenuItems;
import model.OrderItems;
import model.Orders;

public class OrderService {

    private final Scanner input;

    private final OrderDAO orderDAO;
    private final OrderItemDAO orderItemDAO;
    private final CustomerDAO customerDAO;
    private final EmployeeDAO employeeDAO;
    private final MenuItemDAO menuItemDAO;

    public OrderService(
            Scanner input,
            OrderDAO orderDAO,
            OrderItemDAO orderItemDAO,
            CustomerDAO customerDAO,
            EmployeeDAO employeeDAO,
            MenuItemDAO menuItemDAO) {

        this.input = input;

        this.orderDAO = orderDAO;
        this.orderItemDAO = orderItemDAO;
        this.customerDAO = customerDAO;
        this.employeeDAO = employeeDAO;
        this.menuItemDAO = menuItemDAO;
    }
    
    
 // Gets order information from the user

    public Orders createOrderInformation() {

        String orderID = InputHelper.readString(input, "Order ID: ", 4);

        // Check duplicate Order ID
        if (orderDAO.getOrderById(orderID) != null) {

            System.out.println("Order ID already exists.");
            return null;

        }

        Customer customer = selectCustomer();

        if (customer == null) {
            return null;
        }

        Employee employee = selectEmployee();

        if (employee == null) {
            return null;
        }

        String orderDate = LocalDate.now().toString();
        String status = "Pending";

        return new Orders(

                orderID,
                customer.getId(),
                employee.getId(),
                orderDate,
                status,
                0,
                0,
                0,
                0,
                0

        );

    }
 		
 // Selects a customer

    private Customer selectCustomer() {

        System.out.println("\n========== Customers ==========");

        ArrayList<Customer> customers = customerDAO.getAllCustomers();

        for (Customer customer : customers) {

            System.out.printf("%-6s %-15s %-15s%n",
                    customer.getId(),
                    customer.getFirstName(),
                    customer.getLastName());

        }

        String customerID =
                InputHelper.readString(input, "\nEnter Customer ID: ", 4);

        Customer customer = customerDAO.getCustomerById(customerID);

        if (customer == null) {

            System.out.println("Customer not found.");
            return null;

        }

        return customer;

    }
 		

 // Selects an employee

    private Employee selectEmployee() {

        System.out.println("\n========== Employees ==========");

        ArrayList<Employee> employees = employeeDAO.getAllEmployees();

        for (Employee employee : employees) {

            System.out.printf("%-6s %-15s %-15s%n",
                    employee.getId(),
                    employee.getFirstName(),
                    employee.getLastName());

        }

        String employeeID =
                InputHelper.readString(input, "\nEnter Employee ID: ", 4);

        Employee employee = employeeDAO.getEmployeeById(employeeID);

        if (employee == null) {

            System.out.println("Employee not found.");
            return null;

        }

        return employee;

    }
 		
 		
 // Adds menu items to an order

    public ArrayList<OrderItems> addItemsToOrder(Orders order) {

        ArrayList<OrderItems> orderItems = new ArrayList<>();

        do {

            MenuItems menuItem = selectMenuItem();

            if (menuItem == null) {
                continue;
            }

            int quantity = InputHelper.readInt(input, "Quantity: ");

            double lineSubtotal = menuItem.getPrice() * quantity;

            OrderItems orderItem = new OrderItems(

                    0,
                    order.getOrderID(),
                    menuItem.getItemID(),
                    quantity,
                    lineSubtotal

            );

            orderItems.add(orderItem);

            order.addToSubtotal(lineSubtotal);

            System.out.printf(
                    "Added %d x %s%n",
                    quantity,
                    menuItem.getItemName());

            System.out.printf(
                    "Current Subtotal: $%.2f%n",
                    order.getSubtotal());

        } while (InputHelper.confirmYesNo(input,
                "\nAdd another item? (Y/N): "));

        return orderItems;

    }
 		
 // Selects a menu item

    private MenuItems selectMenuItem() {

        System.out.println("\n========== Menu ==========");

        ArrayList<MenuItems> menuItems = menuItemDAO.getAllMenuItems();

        for (MenuItems item : menuItems) {

            if (item.isAvailable()) {

                System.out.printf(
                        "%-6s %-20s %-12s $%.2f%n",
                        item.getItemID(),
                        item.getItemName(),
                        item.getCategory(),
                        item.getPrice());

            }

        }

        String itemID =
                InputHelper.readString(input, "\nEnter Item ID: ", 4);

        MenuItems menuItem = menuItemDAO.getMenuItemById(itemID);

        if (menuItem == null) {

            System.out.println("Menu item not found.");
            return null;

        }

        return menuItem;

    }

 // Calculates discount, tax and total

    public void calculateOrderTotal(Orders order) {

        System.out.println("\n========== Checkout ==========");

        System.out.printf("Subtotal: $%.2f%n",
                order.getSubtotal());

        double discount;

        do {

            discount = InputHelper.readPositiveDouble(input, "Discount ($): ");

            if (discount > order.getSubtotal()) {

                System.out.println("Discount cannot exceed subtotal.");

            }

        } while (discount > order.getSubtotal());

        order.setDiscount(discount);

        order.calculateTax();

        System.out.printf("GST (5%%): $%.2f%n",
                order.getTax());

        double tip =
                InputHelper.readPositiveDouble(input, "Tip ($): ");

        order.setTip(tip);

        order.calculateTotal();

    }


 	// Displays a receipt preview before saving

 	public void previewOrder(Orders order, ArrayList<OrderItems> orderItems) {

 	    // Get customer and employee information
 	    Customer customer = customerDAO.getCustomerById(order.getCustomerID());
 	    Employee employee = employeeDAO.getEmployeeById(order.getEmployeeID());

 	    System.out.println("\n=================================");
 	    System.out.println("          ORDER RECEIPT");
 	    System.out.println("=================================");

 	    System.out.println("Order ID : " + order.getOrderID());
 	    System.out.println("Customer : " + customer.getFirstName() + " " + customer.getLastName());
 	    System.out.println("Employee : " + employee.getFirstName() + " " + employee.getLastName());
 	    System.out.println("Date     : " + order.getOrderDate());

 	    System.out.println("\n---------------------------------");
 	    System.out.printf("%-25s %-5s %-10s%n", "Item", "Qty", "Subtotal");
 	    System.out.println("---------------------------------");

 	    // Display each menu item in the order
 	    for (OrderItems item : orderItems) {

 	        MenuItems menuItem = menuItemDAO.getMenuItemById(item.getItemID());

 	        System.out.printf(
 	                "%-25s x%-3d $%.2f%n",
 	                menuItem.getItemName(),
 	                item.getQuantity(),
 	                item.getSubtotal());

 	    }

 	    System.out.println("---------------------------------");

 	    System.out.printf("Subtotal : $%.2f%n", order.getSubtotal());
 	    System.out.printf("Discount : $%.2f%n", order.getDiscount());
 	    System.out.printf("GST (5%%) : $%.2f%n", order.getTax());
 	    System.out.printf("Tip      : $%.2f%n", order.getTip());

 	    System.out.println("---------------------------------");

 	    System.out.printf("TOTAL    : $%.2f%n", order.getTotalAmount());

 	    System.out.println("=================================");

 	}
 		
 	// Saves the complete order

 	public boolean saveCompleteOrder(
 	        Orders order,
 	        ArrayList<OrderItems> orderItems) {

 	    if (!orderDAO.addOrder(order)) {

 	        return false;

 	    }

 	   for (OrderItems item : orderItems) {

 		    item.setOrderID(order.getOrderID());

 		    if (!orderItemDAO.addOrderItem(item)) {

 		        return false;

 		    }

 		}

 	    return true;

 	}

}

