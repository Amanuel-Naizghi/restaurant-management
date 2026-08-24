package app;

import menu.*;



import java.util.Scanner;

import helper.InputHelper;


public class MainMenu {

	private final Scanner input = new Scanner(System.in);
	
	
	//Creating instance for accessing the menus
	
	private final CustomerMenu customerMenu;
	private final EmployeeMenu employeeMenu;
	private final MenuItemMenu menuItemMenu;
	private final IngredientMenu ingredientMenu;
	private final OrderMenu orderMenu;
	
	
	// Constructor is passing scanner input into other menu classes
	public MainMenu() {

	    customerMenu = new CustomerMenu(input);
	    employeeMenu = new EmployeeMenu(input);
	    menuItemMenu = new MenuItemMenu(input);
	    ingredientMenu = new IngredientMenu(input);
	    orderMenu = new OrderMenu(input);

	}

    public void start() {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println(" Restaurant Management System");
            System.out.println("======================================");
            System.out.println("1. Customer Management");
            System.out.println("2. Employee Management");
            System.out.println("3. Menu Management");
            System.out.println("4. Order Management");
            System.out.println("5. Ingredient Management");
            System.out.println("0. Exit");

            choice = InputHelper.readInt(input, "Enter your choice: ");

            switch (choice) {

                case 1:
                    customerMenu.start();
                    break;

                case 2:
                    employeeMenu.start();
                    break;

                case 3:
                    menuItemMenu.start();
                    break;

                case 4:
                    orderMenu.start();
                    break;

                case 5:
                    ingredientMenu.start();
                    break;

                case 0:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice.");

            }

        } while (choice != 0);

    }
  

}