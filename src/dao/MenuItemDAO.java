package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.MenuItems;

public class MenuItemDAO extends BaseDAO {
	
	// Adds a menu item to the database

	public boolean addMenuItem(MenuItems menuItem) {

	    String sql = """
	            INSERT INTO menu_items
	            VALUES (?, ?, ?, ?, ?)
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, menuItem.getItemID());
	        stmt.setString(2, menuItem.getItemName());
	        stmt.setString(3, menuItem.getCategory());
	        stmt.setDouble(4, menuItem.getPrice());
	        stmt.setBoolean(5, menuItem.isAvailable());

	        return stmt.executeUpdate() > 0;

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}
	
	// Returns one menu item by its ID

	public MenuItems getMenuItemById(String itemID) {

	    String sql = """
	            SELECT *
	            FROM menu_items
	            WHERE itemID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, itemID);

	        ResultSet rs = stmt.executeQuery();

	        if (rs.next()) {

	            return new MenuItems(

	                    rs.getString("itemID"),
	                    rs.getString("itemName"),
	                    rs.getString("category"),
	                    rs.getDouble("price"),
	                    rs.getBoolean("available")

	            );

	        }

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return null;

	}
	
	// Returns all menu items

	public ArrayList<MenuItems> getAllMenuItems() {

	    ArrayList<MenuItems> menuItems = new ArrayList<>();

	    String sql = "SELECT * FROM menu_items";

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            ResultSet rs = stmt.executeQuery();
	    ) {

	        while (rs.next()) {

	            MenuItems menuItem = new MenuItems(

	                    rs.getString("itemID"),
	                    rs.getString("itemName"),
	                    rs.getString("category"),
	                    rs.getDouble("price"),
	                    rs.getBoolean("available")

	            );

	            menuItems.add(menuItem);

	        }

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return menuItems;

	}
	
	// Updates a menu item

	public boolean updateMenuItem(MenuItems menuItem) {

	    String sql = """
	            UPDATE menu_items
	            SET itemName = ?,
	                category = ?,
	                price = ?,
	                available = ?
	            WHERE itemID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, menuItem.getItemName());
	        stmt.setString(2, menuItem.getCategory());
	        stmt.setDouble(3, menuItem.getPrice());
	        stmt.setBoolean(4, menuItem.isAvailable());
	        stmt.setString(5, menuItem.getItemID());

	        return stmt.executeUpdate() > 0; // return boolean true or false if any row is updated

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}
	
	// Deletes a menu item

	public boolean deleteMenuItem(String itemID) {

	    String sql = """
	            DELETE FROM menu_items
	            WHERE itemID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, itemID);

	        return stmt.executeUpdate() > 0; // return boolean true or false if any row is updated

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}

}