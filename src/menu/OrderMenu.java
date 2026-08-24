package menu;

import java.util.ArrayList;
import java.util.Scanner;

import dao.CustomerDAO;
import dao.employee.EmployeeDAO;
import helper.InputHelper;
import dao.MenuItemDAO;
import dao.OrderDAO;
import dao.OrderItemDAO;


import model.Orders;
import model.OrderItems;

import service.OrderService;

public class OrderMenu {

    private final Scanner input;

    private final OrderDAO orderDAO;
    private final OrderItemDAO orderItemDAO;

    private final CustomerDAO customerDAO;
    private final EmployeeDAO employeeDAO;
    private final MenuItemDAO menuItemDAO;
    
    private final OrderService orderService;

    public OrderMenu(Scanner input) {

        this.input = input;

        orderDAO = new OrderDAO();
        orderItemDAO = new OrderItemDAO();

        customerDAO = new CustomerDAO();
        employeeDAO = new EmployeeDAO();
        menuItemDAO = new MenuItemDAO();
        
        orderService = new OrderService(
                input,
                orderDAO,
                orderItemDAO,
                customerDAO,
                employeeDAO,
                menuItemDAO
        );

    }
    
	 // Starts Order Management Menu

	 public void start() {
	
	     int choice;
	
	     do {
	
	         System.out.println("\n========== Order Management ==========");
	         System.out.println("1. Create Order");
	         System.out.println("2. View Order");
	         System.out.println("3. View All Orders");
	         System.out.println("4. Update Order");
	         System.out.println("5. Delete Order");
	         System.out.println("0. Back");
	
	         System.out.print("Enter your choice: ");
	
	         choice = InputHelper.readInt(input, "Enter your choice: ");

	
	         switch (choice) {
	
	             case 1:
	                 createOrder();
	                 break;
	
	             case 2:
	                 viewOrder();
	                 break;
	
	             case 3:
	                 viewAllOrders();
	                 break;
	
	             case 4:
	                 updateOrder();
	                 break;
	
	             case 5:
	                 deleteOrder();
	                 break;
	
	             case 0:
	                 System.out.println("Returning to Main Menu...");
	                 break;
	
	             default:
	                 System.out.println("Invalid choice.");
	
	         }
	
	     } while (choice != 0);
	
	 }
	 
	// Creates a new order

	 private void createOrder() {

	     Orders order = orderService.createOrderInformation();

	     if (order == null) {
	         return;
	     }

	     ArrayList<OrderItems> orderItems =
	             orderService.addItemsToOrder(order);

	     if (orderItems.isEmpty()) {
	         return;
	     }

	     orderService.calculateOrderTotal(order);

	     orderService.previewOrder(order, orderItems);

	     if (!InputHelper.confirmYesNo(input,
	             "\nSave this order? (Y/N): ")) {

	         System.out.println("Order cancelled.");
	         return;

	     }

	     if (orderService.saveCompleteOrder(order, orderItems)) {

	         System.out.println("\nOrder created successfully!");
	         orderService.previewOrder(order, orderItems);

	     } else {

	         System.out.println("\nFailed to create order.");

	     }

	 }
	 
	// Displays one order

	 public void viewOrder() {

	     String orderID =
	             InputHelper.readString(input, "Enter Order ID: ", 4);

	     Orders order = orderDAO.getOrderById(orderID);

	     if (order == null) {

	         System.out.println("Order not found.");
	         return;

	     }

	     ArrayList<OrderItems> orderItems =
	             orderItemDAO.getOrderItemsByOrderID(orderID);

	     orderService.previewOrder(order, orderItems);

	 }
	 
	
	 
	 //displays all orders
	 
	 public void viewAllOrders() {

		    ArrayList<Orders> orders =
		            orderDAO.getAllOrders();

		    if(orders.isEmpty()) {

		        System.out.println("No orders found.");
		        return;

		    }

		    for(Orders order : orders) {

		        order.displayInfo();

		        System.out.println("-----------------------");

		    }

		}
	 
	// Updates an order payment status

	 public void updateOrder() {

	     String orderID =
	             InputHelper.readString(input, "Enter Order ID: ", 4);

	     Orders order = orderDAO.getOrderById(orderID);

	     if (order == null) {

	         System.out.println("Order not found.");
	         return;

	     }

	     order.displayInfo();

	     System.out.println("\n===== Payment Status =====");
	     System.out.println("1. Pending");
	     System.out.println("2. Paid");
	     System.out.println("3. Cancelled");

	     int choice = InputHelper.readInt(input, "Choose Status: ");

	     switch (choice) {

	         case 1:
	             order.setStatus("Pending");
	             break;

	         case 2:
	             order.setStatus("Paid");
	             break;

	         case 3:
	             order.setStatus("Cancelled");
	             break;

	         default:
	             System.out.println("Invalid choice.");
	             return;

	     }

	     if (orderDAO.updateOrder(order)) {

	         System.out.println("Order updated successfully.");

	     } else {

	         System.out.println("Update failed.");

	     }

	 }
	 
	// Removes an order and its order items

	 public void deleteOrder() {

	     String orderID =
	             InputHelper.readString(input, "Enter Order ID: ", 4);

	     Orders order = orderDAO.getOrderById(orderID);

	     if (order == null) {

	         System.out.println("Order not found.");
	         return;

	     }

	     orderService.previewOrder(
	             order,
	             orderItemDAO.getOrderItemsByOrderID(orderID));

	     if (!InputHelper.confirmYesNo(input,
	             "\nDelete this order? (Y/N): ")) {

	         System.out.println("Delete cancelled.");
	         return;

	     }

	     if (orderItemDAO.deleteOrderItems(orderID)
	             && orderDAO.deleteOrder(orderID)) {

	         System.out.println("Order deleted successfully.");

	     } else {

	         System.out.println("Failed to delete order.");

	     }

	 }
	
    
}