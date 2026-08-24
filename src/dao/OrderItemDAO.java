package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.OrderItems;

public class OrderItemDAO extends BaseDAO {
	
	// Adds an item to an order

	public boolean addOrderItem(OrderItems orderItem) {

		String sql = """
				INSERT INTO order_items
				(orderID,
				itemID,
				quantity,
				subtotal)
				VALUES (?, ?, ?, ?)
				""";

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, orderItem.getOrderID());
	        stmt.setString(2, orderItem.getItemID());
	        stmt.setInt(3, orderItem.getQuantity());
	        stmt.setDouble(4, orderItem.getSubtotal());

	        return stmt.executeUpdate() > 0;

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}
	
	// Returns all items in an order

	public ArrayList<OrderItems> getOrderItemsByOrderID(String orderID) {

	    ArrayList<OrderItems> orderItems = new ArrayList<>();

	    String sql = """
	            SELECT *
	            FROM order_Items
	            WHERE orderID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, orderID);

	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {

	        	OrderItems orderItem = new OrderItems(

	        	        rs.getInt("orderItemID"),
	        	        rs.getString("orderID"),
	        	        rs.getString("itemID"),
	        	        rs.getInt("quantity"),
	        	        rs.getDouble("subtotal")

	        	);

	            orderItems.add(orderItem);

	        }

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return orderItems;

	}
	
	// Deletes all items belonging to an order

	public boolean deleteOrderItems(String orderID) {

	    String sql = """
	            DELETE FROM order_Items
	            WHERE orderID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, orderID);

	        return stmt.executeUpdate() > 0;

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}

}
