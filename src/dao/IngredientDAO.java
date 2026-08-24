package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Ingredients;

public class IngredientDAO extends BaseDAO {
	
	// Adds a new ingredient

	public boolean addIngredient(Ingredients ingredient) {

	    String sql = """
	            INSERT INTO ingredients
	            VALUES (?, ?, ?, ?)
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, ingredient.getIngredientID());
	        stmt.setString(2, ingredient.getIngredientName());
	        stmt.setInt(3, ingredient.getStockQuantity());
	        stmt.setString(4, ingredient.getUnit());

	        return stmt.executeUpdate() > 0;

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}
	
	// Returns an ingredient by ID
	
	public Ingredients getIngredientById(String ingredientID) {

	    String sql = """
	            SELECT *
	            FROM ingredients
	            WHERE ingredientID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, ingredientID);

	        ResultSet rs = stmt.executeQuery();

	        if (rs.next()) {

	            return new Ingredients(

	                    rs.getString("ingredientID"),
	                    rs.getString("ingredientName"),
	                    rs.getInt("quantityInStock"),
	                    rs.getString("unit")

	            );

	        }

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return null;

	}
	
	// Returns all ingredients from the database

	public ArrayList<Ingredients> getAllIngredients() {

	    ArrayList<Ingredients> ingredients = new ArrayList<>();

	    String sql = "SELECT * FROM ingredients";

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            ResultSet rs = stmt.executeQuery();
	    ) {

	        while (rs.next()) {

	            Ingredients ingredient = new Ingredients(

	                    rs.getString("ingredientID"),
	                    rs.getString("ingredientName"),
	                    rs.getInt("quantityInStock"),
	                    rs.getString("unit")

	            );

	            ingredients.add(ingredient);

	        }

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return ingredients;

	}
	
	// Updates ingredient information

	public boolean updateIngredient(Ingredients ingredient) {

	    String sql = """
	            UPDATE ingredients
	            SET ingredientName = ?,
	                quantityInStock = ?,
	                unit = ?
	            WHERE ingredientID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, ingredient.getIngredientName());
	        stmt.setInt(2, ingredient.getStockQuantity());
	        stmt.setString(3, ingredient.getUnit());
	        stmt.setString(4, ingredient.getIngredientID());

	        return stmt.executeUpdate() > 0;// return boolean true or false if any row is updated

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}
	
	// Deletes an ingredient

	public boolean deleteIngredient(String ingredientID) {

	    String sql = """
	            DELETE FROM ingredients
	            WHERE ingredientID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, ingredientID);

	        return stmt.executeUpdate() > 0; // return boolean true or false if any row is updated

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}

}