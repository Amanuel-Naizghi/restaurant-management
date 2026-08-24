package dao.employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.BaseDAO;
import model.Employee;
import model.Manager;
import model.Staff;


public class EmployeeDelete extends BaseDAO {
	
	private final EmployeeReader reader = new EmployeeReader();
	
	public boolean deleteEmployee(String employeeID) {

	    Connection conn = null;

	    try {

	        conn = getConnection();

	        conn.setAutoCommit(false);

	        Employee employee = reader.getEmployeeById(employeeID);

	        if (employee == null) {

	            return false;

	        }

	        PreparedStatement stmt;

	        if (employee instanceof Manager) {

	            stmt = conn.prepareStatement(
	                    "DELETE FROM managers WHERE employeeID = ?");

	        }
	        else if (employee instanceof Staff) {

	            stmt = conn.prepareStatement(
	                    "DELETE FROM staff WHERE employeeID = ?");

	        }
	        else {

	            stmt = conn.prepareStatement(
	                    "DELETE FROM delivery WHERE employeeID = ?");

	        }

	        stmt.setString(1, employeeID);
	        stmt.executeUpdate();

	        stmt = conn.prepareStatement(
	                "DELETE FROM employees WHERE employeeID = ?");

	        stmt.setString(1, employeeID);
	        stmt.executeUpdate();

	        conn.commit();

	        return true;

	    }
	    catch(SQLException e) {

	        try {

	            if(conn != null)
	                conn.rollback();

	        }
	        catch(SQLException ex) {

	            ex.printStackTrace();

	        }

	        e.printStackTrace();

	    }

	    return false;

	}

}
