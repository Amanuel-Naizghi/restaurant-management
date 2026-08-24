package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Customer;

public class CustomerDAO extends BaseDAO {
	
	// This method is used for adding customers by getting customer info from Customer class
    public boolean addCustomer(Customer customer) {

        String sql =
                "INSERT INTO customers VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conn = getConnection();
        		//PrepardStatement help us to manipulate or get information using user input
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {

            stmt.setString(1, customer.getId());
            stmt.setString(2, customer.getFirstName());
            stmt.setString(3, customer.getLastName());
            stmt.setString(4, customer.getEmail());
            stmt.setString(5, customer.getPhoneNum());
            stmt.setString(6, customer.getAddress());
            stmt.setInt(7, customer.getLoyaltyPoints());

            return stmt.executeUpdate() > 0;

        }
        catch (SQLException e) {

            e.printStackTrace();

            return false;

        }

    }
    
    // This method is used for getting customer info from db using its customer id
    public Customer getCustomerById(String customerID) {

        String sql =
                "SELECT * FROM customers WHERE customerID = ?";

        try (
                Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {

            stmt.setString(1, customerID);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                return new Customer(
                        rs.getString("customerID"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("email"),
                        rs.getString("phoneNum"),
                        rs.getString("address"),
                        rs.getInt("loyaltyPoints")
                );

            }

        }
        catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }
    // This method is used for getting all customers from the db and storing it in an array list
    public ArrayList<Customer> getAllCustomers() {

        ArrayList<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (
                Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
        ) {

            while (rs.next()) {

                Customer customer = new Customer(
                        rs.getString("customerID"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("email"),
                        rs.getString("phoneNum"),
                        rs.getString("address"),
                        rs.getInt("loyaltyPoints")
                );

                customers.add(customer);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return customers;

    }
    
    // For updating customer information
    public boolean updateCustomer(Customer customer) {

        String sql = """
                UPDATE customers
                SET firstName = ?,
                    lastName = ?,
                    email = ?,
                    phoneNum = ?,
                    address = ?,
                    loyaltyPoints = ?
                WHERE customerID = ?
                """;

        try (
                Connection conn = getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
        ) {

            stmt.setString(1, customer.getFirstName());
            stmt.setString(2, customer.getLastName());
            stmt.setString(3, customer.getEmail());
            stmt.setString(4, customer.getPhoneNum());
            stmt.setString(5, customer.getAddress());
            stmt.setInt(6, customer.getLoyaltyPoints());
            stmt.setString(7, customer.getId());

            return stmt.executeUpdate() > 0;// return boolean true or false if any row is updated

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }
    
 // Deletes a customer from the database

	 public boolean deleteCustomer(String customerID) {
	
	     String sql = """
	             DELETE FROM customers
	             WHERE customerID = ?
	             """;
	
	     try (
	             Connection conn = getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql);
	     ) {
	
	         stmt.setString(1, customerID);
	
	         return stmt.executeUpdate() > 0;// return boolean true or false if any row is updated
	
	     } catch (SQLException e) {
	
	         e.printStackTrace();
	
	     }
	
	     return false;
	
	 }

}