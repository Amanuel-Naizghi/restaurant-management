package dao.employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.BaseDAO;
import model.Delivery;
import model.Employee;
import model.Manager;
import model.Staff;

public class EmployeeInsert extends BaseDAO {
	
	private void insertEmployee(Connection conn, Employee employee, String employeeType) throws SQLException {

	    String sql = """
	            INSERT INTO employees
	            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
	            """;

	    PreparedStatement stmt = conn.prepareStatement(sql);

	    stmt.setString(1, employee.getId());
	    stmt.setString(2, employee.getFirstName());
	    stmt.setString(3, employee.getLastName());
	    stmt.setString(4, employee.getEmail());
	    stmt.setString(5, employee.getPhoneNum());
	    stmt.setString(6, employee.getJobTitle());
	    stmt.setString(7, employee.getHireDate());
	    stmt.setString(8, employee.getFireDate());
	    stmt.setString(9, employeeType);

	    stmt.executeUpdate();

	}

	// Adds a manager to the database

	public boolean addManager(Manager manager) {

	    String sql =
	            """
	            INSERT INTO managers
	            VALUES (?, ?, ?)
	            """;

	    Connection conn = null;

	    try {

	        conn = getConnection();
	        //We are inserting data into multiple related tables, so we are preventing commit before one is completed
	        conn.setAutoCommit(false);

	        // Insert into employees table
	        insertEmployee(conn, manager, "Manager");

	        // Insert manager-specific information
	        PreparedStatement stmt =
	                conn.prepareStatement(sql);

	        stmt.setString(1, manager.getId());
	        stmt.setInt(2, manager.getManagedStaff());
	        stmt.setDouble(3, manager.getAnnualSalary());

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
	
	// Adds a staff to the database
	
	public boolean addStaff(Staff staff) {

	    String sql =
	            """
	            INSERT INTO staff
	            VALUES (?, ?, ?)
	            """;

	    Connection conn = null;

	    try {

	        conn = getConnection();
	      //We are inserting data into multiple related tables, so we are preventing commit before one is completed
	        conn.setAutoCommit(false);
	     // Insert into employees table
	        insertEmployee(conn, staff, "Staff");

	        PreparedStatement stmt =
	                conn.prepareStatement(sql);
	     // Insert manager-specific information
	        stmt.setString(1, staff.getId());
	        stmt.setString(2, staff.getShiftSchedule());
	        stmt.setDouble(3, staff.getHourlyRate());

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
	
	
	// Adds a delivery  to the database
	
	public boolean addDelivery(Delivery delivery) {

	    String sql =
	            """
	            INSERT INTO delivery
	            VALUES (?, ?, ?, ?)
	            """;

	    Connection conn = null;

	    try {

	        conn = getConnection();
	      //We are inserting data into multiple related tables, so we are preventing commit before one is completed
	        conn.setAutoCommit(false);
	     // Insert into employees table
	        insertEmployee(conn, delivery, "Delivery");

	        PreparedStatement stmt =
	                conn.prepareStatement(sql);
	     // Insert manager-specific information
	        stmt.setString(1, delivery.getId());
	        stmt.setString(2, delivery.getAssignedVehiclePlate());
	        stmt.setString(3, delivery.getDriverLicenseNum());
	        stmt.setDouble(4, delivery.getHourlyRate());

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
