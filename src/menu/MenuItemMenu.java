package menu;

import java.util.ArrayList;
import java.util.Scanner;

import dao.MenuItemDAO;
import helper.InputHelper;
import model.MenuItems;

public class MenuItemMenu {


    private final Scanner input;
    private final MenuItemDAO menuItemDAO;


    
    public MenuItemMenu(Scanner input) {

        this.input = input;
        this.menuItemDAO = new MenuItemDAO();

    }

    // Starts the Menu Item Management Menu

    public void start() {

        int choice;

        do {

            System.out.println("\n========== Menu Management ==========");
            System.out.println("1. Add Menu Item");
            System.out.println("2. View Menu Item");
            System.out.println("3. View All Menu Items");
            System.out.println("4. Update Menu Item");
            System.out.println("5. Delete Menu Item");
            System.out.println("0. Back");

            System.out.print("Enter your choice: ");

            choice = InputHelper.readInt(input, "Enter your choice: ");

            switch (choice) {

                case 1:
                    addMenuItem();
                    break;

                case 2:
                    viewMenuItem();
                    break;

                case 3:
                    viewAllMenuItems();
                    break;

                case 4:
                    updateMenuItem();
                    break;

                case 5:
                    deleteMenuItem();
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice.");

            }

        } while (choice != 0);

    }
    
    // Adds a new menu item

 // Adds a new menu item

    private void addMenuItem() {

        System.out.println("\n----- Add Menu Item -----");

        String itemID = InputHelper.readString(input, "Item ID: ", 4);

        // Check duplicate ID
        if (menuItemDAO.getMenuItemById(itemID) != null) {

            System.out.println("Item ID already exists.");
            return;

        }

        String itemName =
                InputHelper.readString(input, "Item Name: ");

        String category =
                InputHelper.readString(input, "Category: ");

        double price =
                InputHelper.readPositiveDouble(input, "Price: ");

        boolean available =
                InputHelper.readBoolean(input, "Available (true/false): ");

        MenuItems menuItem = new MenuItems(
                itemID,
                itemName,
                category,
                price,
                available
        );

        if (menuItemDAO.addMenuItem(menuItem)) {

            System.out.println("\nMenu item added successfully.");

        } else {

            System.out.println("\nFailed to add menu item.");

        }

    }
	 
 // Displays one menu item

    private void viewMenuItem() {

        String itemID =
                InputHelper.readString(input, "Enter Item ID: ", 4);

        MenuItems menuItem = menuItemDAO.getMenuItemById(itemID);

        if (menuItem != null) {

            menuItem.displayInfo();

        } else {

            System.out.println("Menu item not found.");

        }

    }
	
 // Displays all menu items

    private void viewAllMenuItems() {

        ArrayList<MenuItems> menuItems =
                menuItemDAO.getAllMenuItems();

        if (menuItems.isEmpty()) {

            System.out.println("No menu items found.");
            return;

        }

        for (MenuItems menuItem : menuItems) {

            menuItem.displayInfo();

            System.out.println("-------------------------");

        }

    }
 // Updates a menu item

    private void updateMenuItem() {

        System.out.println("\n----- Update Menu Item -----");

        String itemID = InputHelper.readString(input, "Enter Item ID: ", 4);

        MenuItems menuItem = menuItemDAO.getMenuItemById(itemID);

        if (menuItem == null) {

            System.out.println("Menu item not found.");
            return;

        }

        menuItem.displayInfo();

        int choice;

        do {

            System.out.println("\n===== Update Menu Item =====");
            System.out.println("1. Item Name");
            System.out.println("2. Category");
            System.out.println("3. Price");
            System.out.println("4. Availability");
            System.out.println("0. Save & Exit");

            choice = InputHelper.readInt(input, "Choice: ");

            switch (choice) {

                case 1:
                    menuItem.setItemName(
                            InputHelper.readString(input, "New Item Name: "));
                    break;

                case 2:
                    menuItem.setCategory(
                            InputHelper.readString(input, "New Category: "));
                    break;

                case 3:
                    menuItem.setPrice(
                            InputHelper.readPositiveDouble(input, "New Price: "));
                    break;

                case 4:
                    updateAvailability(menuItem);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid choice.");

            }

        } while (choice != 0);

        if (menuItemDAO.updateMenuItem(menuItem)) {

            System.out.println("\nMenu item updated successfully.");

        } else {

            System.out.println("\nUpdate failed.");

        }

    }

 // Deletes a menu item

    private void deleteMenuItem() {

        System.out.println("\n----- Delete Menu Item -----");

        String itemID = InputHelper.readString(input, "Enter Item ID: ", 4);

        MenuItems menuItem = menuItemDAO.getMenuItemById(itemID);

        if (menuItem == null) {

            System.out.println("Menu item not found.");
            return;

        }

        menuItem.displayInfo();

        if (InputHelper.confirmYesNo(input,
                "\nDelete this menu item? (Y/N): ")) {

            if (menuItemDAO.deleteMenuItem(itemID)) {

                System.out.println("Menu item deleted successfully.");

            } else {

                System.out.println("Delete failed.");

            }

        } else {

            System.out.println("Delete cancelled.");

        }

    }
	
 // Updates menu item availability

    private void updateAvailability(MenuItems menuItem) {

        boolean available = InputHelper.readBoolean(
                input,
                "Available (true/false): ");

        menuItem.setAvailable(available);

    }
}