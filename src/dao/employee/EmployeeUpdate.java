package dao.employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.BaseDAO;
import model.Delivery;
import model.Employee;
import model.Manager;
import model.Staff;

public class EmployeeUpdate extends BaseDAO {
	
	// Updates the common employee information

			private void updateEmployee(Connection conn, Employee employee) throws SQLException {

			    String sql = """
			            UPDATE employees
			            SET firstName = ?,
			                lastName = ?,
			                email = ?,
			                phoneNum = ?,
			                jobTitle = ?,
			                hireDate = ?,
			                fireDate = ?
			            WHERE employeeID = ?
			            """;

			    PreparedStatement stmt = conn.prepareStatement(sql);

			    stmt.setString(1, employee.getFirstName());
			    stmt.setString(2, employee.getLastName());
			    stmt.setString(3, employee.getEmail());
			    stmt.setString(4, employee.getPhoneNum());
			    stmt.setString(5, employee.getJobTitle());
			    stmt.setString(6, employee.getHireDate());
			    stmt.setString(7, employee.getFireDate());
			    stmt.setString(8, employee.getId());

			    stmt.executeUpdate();

			}
			
			// Updates manager information & employee table also gets updated parallel to it

			public boolean updateManager(Manager manager) {

			    String sql = """
			            UPDATE managers
			            SET annualSalary = ?,
			                managedStaff = ?
			            WHERE employeeID = ?
			            """;

			    Connection conn = null;

			    try {

			        conn = getConnection();

			        conn.setAutoCommit(false);

			        // Update the common employee information
			        updateEmployee(conn, manager);

			        // Update manager-specific information
			        PreparedStatement stmt = conn.prepareStatement(sql);

			        stmt.setDouble(1, manager.getAnnualSalary());
			        stmt.setInt(2, manager.getManagedStaff());
			        stmt.setString(3, manager.getId());

			        stmt.executeUpdate();

			        conn.commit();

			        return true;

			    }
			    catch (SQLException e) {

			        try {

			            if (conn != null)
			                conn.rollback();

			        } catch (SQLException ex) {

			            ex.printStackTrace();

			        }

			        e.printStackTrace();

			    }

			    return false;

			}
			
			// Updates staff information & employee table also gets updated parallel to it
			
			public boolean updateStaff(Staff staff) {

			    String sql = """
			            UPDATE staff
			            SET shiftSchedule = ?,
			                hourlyRate = ?
			            WHERE employeeID = ?
			            """;

			    Connection conn = null;

			    try {

			        conn = getConnection();

			        conn.setAutoCommit(false);

			        updateEmployee(conn, staff);

			        PreparedStatement stmt = conn.prepareStatement(sql);

			        stmt.setString(1, staff.getShiftSchedule());
			        stmt.setDouble(2, staff.getHourlyRate());
			        stmt.setString(3, staff.getId());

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
			
			// Updates delivery information & employee table also gets updated parallel to it
			
			public boolean updateDelivery(Delivery delivery) {

			    String sql = """
			            UPDATE delivery
			            SET assignedVehiclePlate = ?,
			                driverLicenseNum = ?,
			                hourlyRate = ?
			            WHERE employeeID = ?
			            """;

			    Connection conn = null;

			    try {

			        conn = getConnection();

			        conn.setAutoCommit(false);

			        updateEmployee(conn, delivery);

			        PreparedStatement stmt = conn.prepareStatement(sql);

			        stmt.setString(1, delivery.getAssignedVehiclePlate());
			        stmt.setString(2, delivery.getDriverLicenseNum());
			        stmt.setDouble(3, delivery.getHourlyRate());
			        stmt.setString(4, delivery.getId());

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
