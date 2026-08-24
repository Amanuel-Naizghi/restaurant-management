package menu;

import java.util.ArrayList;
import java.util.Scanner;

import dao.IngredientDAO;
import helper.InputHelper;
import model.Ingredients;

public class IngredientMenu {

    private final Scanner input;
    private final IngredientDAO ingredientDAO;


    public IngredientMenu(Scanner input) {

        this.input = input;
        this.ingredientDAO = new IngredientDAO();

    }
    
 // Starts the Ingredient Management Menu

	 public void start() {
	
	     int choice;
	
	     do {
	
	         System.out.println("\n========== Ingredient Management ==========");
	         System.out.println("1. Add Ingredient");
	         System.out.println("2. View Ingredient");
	         System.out.println("3. View All Ingredients");
	         System.out.println("4. Update Ingredient");
	         System.out.println("5. Add Stock");
	         System.out.println("6. Use Stock");
	         System.out.println("7. Delete Ingredient");
	         System.out.println("0. Back");
	
	         choice = InputHelper.readInt(input, "Enter your choice: ");
	
	         switch (choice) {
	
	             case 1:
	                 addIngredient();
	                 break;
	
	             case 2:
	                 viewIngredient();
	                 break;
	
	             case 3:
	                 viewAllIngredients();
	                 break;
	
	             case 4:
	                 updateIngredient();
	                 break;
	
	             case 5:
	                 addStock();
	                 break;
	
	             case 6:
	                 useStock();
	                 break;
	
	             case 7:
	                 deleteIngredient();
	                 break;
	
	             case 0:
	                 System.out.println("Returning to Main Menu...");
	                 break;
	
	             default:
	                 System.out.println("Invalid choice.");
	
	         }
	
	     } while (choice != 0);
	
	 }
	 
	// Adds a new ingredient

	 private void addIngredient() {

	     System.out.println("\n----- Add Ingredient -----");

	     String ingredientID = InputHelper.readString(input, "Ingredient ID: ",4);

	     // Check duplicate ID
	     if (ingredientDAO.getIngredientById(ingredientID) != null) {

	         System.out.println("Ingredient ID already exists.");
	         return;

	     }

	     String ingredientName =
	             InputHelper.readString(input, "Ingredient Name: ");

	     int stockQuantity =
	             InputHelper.readPositiveInt(input, "Stock Quantity: ");

	     String unit =
	             InputHelper.readString(input, "Unit: ");

	     Ingredients ingredient = new Ingredients(

	             ingredientID,
	             ingredientName,
	             stockQuantity,
	             unit

	     );

	     if (ingredientDAO.addIngredient(ingredient)) {

	         System.out.println("\nIngredient added successfully.");

	     } else {

	         System.out.println("\nFailed to add ingredient.");

	     }

	 }
	
	// Displays one ingredient

	 private void viewIngredient() {

	     String ingredientID =
	             InputHelper.readString(input, "Enter Ingredient ID: ");

	     Ingredients ingredient =
	             ingredientDAO.getIngredientById(ingredientID);

	     if (ingredient != null) {

	         ingredient.displayInfo();

	     } else {

	         System.out.println("Ingredient not found.");

	     }

	 }
	
	// Displays all ingredients

	 private void viewAllIngredients() {

	     ArrayList<Ingredients> ingredients =
	             ingredientDAO.getAllIngredients();

	     if (ingredients.isEmpty()) {

	         System.out.println("No ingredients found.");
	         return;

	     }

	     for (Ingredients ingredient : ingredients) {

	         ingredient.displayInfo();

	         System.out.println("-------------------------");

	     }

	 }
	
	// Updates ingredient information

	 private void updateIngredient() {

	     System.out.println("\n----- Update Ingredient -----");

	     String ingredientID =
	             InputHelper.readString(input, "Enter Ingredient ID: ");

	     Ingredients ingredient = ingredientDAO.getIngredientById(ingredientID);

	     if (ingredient == null) {

	         System.out.println("Ingredient not found.");
	         return;

	     }

	     ingredient.displayInfo();

	     int choice;

	     do {

	         System.out.println("\n===== Update Ingredient =====");
	         System.out.println("1. Ingredient Name");
	         System.out.println("2. Unit");
	         System.out.println("0. Save & Exit");

	         choice = InputHelper.readInt(input, "Choice: ");

	         switch (choice) {

	             case 1:
	                 ingredient.setIngredientName(
	                         InputHelper.readString(input, "New Ingredient Name: "));
	                 break;

	             case 2:
	                 ingredient.setUnit(
	                         InputHelper.readString(input, "New Unit: "));
	                 break;

	             case 0:
	                 break;

	             default:
	                 System.out.println("Invalid choice.");

	         }

	     } while (choice != 0);

	     if (ingredientDAO.updateIngredient(ingredient)) {

	         System.out.println("\nIngredient updated successfully.");

	     } else {

	         System.out.println("\nUpdate failed.");

	     }

	 }

	// Adds stock to an ingredient

	 private void addStock() {

	     String ingredientID =
	             InputHelper.readString(input, "Enter Ingredient ID: ");

	     Ingredients ingredient = ingredientDAO.getIngredientById(ingredientID);

	     if (ingredient == null) {

	         System.out.println("Ingredient not found.");
	         return;

	     }

	     ingredient.displayInfo();

	     int quantity =
	             InputHelper.readPositiveInt(input, "\nQuantity to add: ");

	     ingredient.addStock(quantity);

	     if (ingredientDAO.updateIngredient(ingredient)) {

	         System.out.println("\nStock updated successfully.");

	     } else {

	         System.out.println("\nUpdate failed.");

	     }

	 }

	// Uses stock from an ingredient

	 private void useStock() {

	     String ingredientID =
	             InputHelper.readString(input, "Enter Ingredient ID: ");

	     Ingredients ingredient = ingredientDAO.getIngredientById(ingredientID);

	     if (ingredient == null) {

	         System.out.println("Ingredient not found.");
	         return;

	     }

	     ingredient.displayInfo();

	     int quantity =
	             InputHelper.readPositiveInt(input, "\nQuantity to use: ");

	     if (!ingredient.useStock(quantity)) {

	         System.out.println("\nNot enough stock available.");
	         return;

	     }

	     if (ingredientDAO.updateIngredient(ingredient)) {

	         System.out.println("\nStock updated successfully.");

	     } else {

	         System.out.println("\nUpdate failed.");

	     }

	 }

	// Deletes an ingredient

	 private void deleteIngredient() {

	     System.out.println("\n----- Delete Ingredient -----");

	     String ingredientID =
	             InputHelper.readString(input, "Enter Ingredient ID: ");

	     Ingredients ingredient = ingredientDAO.getIngredientById(ingredientID);

	     if (ingredient == null) {

	         System.out.println("Ingredient not found.");
	         return;

	     }

	     ingredient.displayInfo();

	     if (InputHelper.confirmYesNo(input,
	             "\nDelete this ingredient? (Y/N): ")) {

	         if (ingredientDAO.deleteIngredient(ingredientID)) {

	             System.out.println("Ingredient deleted successfully.");

	         } else {

	             System.out.println("Delete failed.");

	         }

	     } else {

	         System.out.println("Delete cancelled.");

	     }

	 }
}