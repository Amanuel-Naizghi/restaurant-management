package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Orders;

public class OrderDAO extends BaseDAO {
	
	// Adds a new order
	
	public boolean addOrder(Orders order) {

		String sql = """
				INSERT INTO orders
				(orderID,
				customerID,
				employeeID,
				orderDate,
				paymentStatus,
				totalAmount,
				subtotal,
				discount,
				tax,
				tip)
				VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
				""";

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	    	stmt.setString(1, order.getOrderID());
	    	stmt.setString(2, order.getCustomerID());
	    	stmt.setString(3, order.getEmployeeID());
	    	stmt.setString(4, order.getOrderDate());
	    	stmt.setString(5, order.getStatus());

	    	stmt.setDouble(6, order.getTotalAmount());
	    	stmt.setDouble(7, order.getSubtotal());
	    	stmt.setDouble(8, order.getDiscount());
	    	stmt.setDouble(9, order.getTax());
	    	stmt.setDouble(10, order.getTip());

	        return stmt.executeUpdate() > 0;// return boolean true or false if any row is inserted

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}

	// Returns an order by ID

	public Orders getOrderById(String orderID) {

	    String sql = """
	            SELECT *
	            FROM orders
	            WHERE orderID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, orderID);

	        ResultSet rs = stmt.executeQuery();

	        if (rs.next()) {

	            return new Orders(

	                    rs.getString("orderID"),
	                    rs.getString("customerID"),
	                    rs.getString("employeeID"),
	                    rs.getString("orderDate"),
	                    rs.getString("paymentStatus"),
	                    rs.getDouble("subtotal"),
	                    rs.getDouble("discount"),
	                    rs.getDouble("tax"),
	                    rs.getDouble("tip"),
	                    rs.getDouble("totalAmount")

	            );

	        }

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return null;

	}
	
	// Returns all orders

	public ArrayList<Orders> getAllOrders() {

	    ArrayList<Orders> orders = new ArrayList<>();

	    String sql = "SELECT * FROM orders";

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            ResultSet rs = stmt.executeQuery();
	    ) {

	        while (rs.next()) {

	            Orders order = new Orders(

	                    rs.getString("orderID"),
	                    rs.getString("customerID"),
	                    rs.getString("employeeID"),
	                    rs.getString("orderDate"),
	                    rs.getString("paymentStatus"),
	                    rs.getDouble("subtotal"),
	                    rs.getDouble("discount"),
	                    rs.getDouble("tax"),
	                    rs.getDouble("tip"),
	                    rs.getDouble("totalAmount")

	            );

	            orders.add(order);

	        }

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return orders;

	}
	
	// Updates an order

	public boolean updateOrder(Orders order) {

	    String sql = """
	            UPDATE orders
	            SET customerID = ?,
	                employeeID = ?,
	                orderDate = ?,
	                paymentStatus = ?,
	                subtotal = ?,
	                discount = ?,
	                tax = ?,
	                tip = ?,
	                totalAmount = ?
	            WHERE orderID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, order.getCustomerID());
	        stmt.setString(2, order.getEmployeeID());
	        stmt.setString(3, order.getOrderDate());
	        stmt.setString(4, order.getStatus());
	        stmt.setDouble(5, order.getSubtotal());
	        stmt.setDouble(6, order.getDiscount());
	        stmt.setDouble(7, order.getTax());
	        stmt.setDouble(8, order.getTip());
	        stmt.setDouble(9, order.getTotalAmount());
	        stmt.setString(10, order.getOrderID());

	        return stmt.executeUpdate() > 0;// return boolean true or false if any row is updated

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}
	
	// Deletes an order

	public boolean deleteOrder(String orderID) {

	    String sql = """
	            DELETE FROM orders
	            WHERE orderID = ?
	            """;

	    try (
	            Connection conn = getConnection();
	            PreparedStatement stmt = conn.prepareStatement(sql);
	    ) {

	        stmt.setString(1, orderID);

	        return stmt.executeUpdate() > 0;// return boolean true or false if any row is deleted

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;

	}

}