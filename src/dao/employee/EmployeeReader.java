package dao.employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import dao.BaseDAO;
import model.Delivery;
import model.Employee;
import model.Manager;
import model.Staff;

public class EmployeeReader extends BaseDAO {
	
	// Returns an employee based on the employee ID

		public Employee getEmployeeById(String employeeID) {

		    String sql = """
		            SELECT *
		            FROM employees
		            WHERE employeeID = ?
		            """;

		    try (
		            Connection conn = getConnection();
		            PreparedStatement stmt = conn.prepareStatement(sql);
		    ) {

		        stmt.setString(1, employeeID);

		        ResultSet rs = stmt.executeQuery();

		        if (rs.next()) {

		            String employeeType = rs.getString("employeeType");// getting the type of employee from employee table 

		            switch (employeeType) {

		                case "Manager":
		                    return getManager(conn, rs);

		                case "Staff":
		                    return getStaff(conn, rs);

		                case "Delivery":
		                    return getDelivery(conn, rs);

		                default:
		                    return null;

		            }

		        }

		    } catch (SQLException e) {

		        e.printStackTrace();

		    }

		    return null;

		}
		
		
		// Builds a Manager object

		private Manager getManager(Connection conn, ResultSet employeeRS) throws SQLException {

		    String sql = """
		            SELECT *
		            FROM managers
		            WHERE employeeID = ?
		            """;

		    PreparedStatement stmt = conn.prepareStatement(sql);

		    stmt.setString(1, employeeRS.getString("employeeID"));

		    ResultSet rs = stmt.executeQuery();

		    if (rs.next()) {

		        return new Manager(

		                employeeRS.getString("employeeID"),
		                employeeRS.getString("firstName"),
		                employeeRS.getString("lastName"),
		                employeeRS.getString("email"),
		                employeeRS.getString("phoneNum"),
		                employeeRS.getString("jobTitle"),
		                employeeRS.getString("hireDate"),
		                employeeRS.getString("fireDate"),
		                
		                rs.getInt("managedStaff"),
		                rs.getDouble("annualSalary")
		                

		        );

		    }

		    return null;

		}
		
		// Builds a Staff object
		
		private Staff getStaff(Connection conn, ResultSet employeeRS) throws SQLException {

			String sql = """
			 SELECT *
			 FROM staff
			 WHERE employeeID = ?
			 """;
			
			PreparedStatement stmt = conn.prepareStatement(sql);
			
			stmt.setString(1, employeeRS.getString("employeeID"));
			
			ResultSet rs = stmt.executeQuery();
			
			if (rs.next()) {
			
			return new Staff(
			
			     employeeRS.getString("employeeID"),
			     employeeRS.getString("firstName"),
			     employeeRS.getString("lastName"),
			     employeeRS.getString("email"),
			     employeeRS.getString("phoneNum"),
			     employeeRS.getString("jobTitle"),
			     employeeRS.getString("hireDate"),
			     employeeRS.getString("fireDate"),
			
			     rs.getString("shiftSchedule"),
			     rs.getDouble("hourlyRate")
			
			);
			
			}
			
			return null;
			
		}
		
		
		private Delivery getDelivery(Connection conn, ResultSet employeeRS) throws SQLException {

			String sql = """
			SELECT *
			FROM delivery
			WHERE employeeID = ?
			""";
			
			PreparedStatement stmt = conn.prepareStatement(sql);
			
			stmt.setString(1, employeeRS.getString("employeeID"));
			
			ResultSet rs = stmt.executeQuery();
			
			if (rs.next()) {
			
			return new Delivery(
			
				employeeRS.getString("employeeID"),
				employeeRS.getString("firstName"),
				employeeRS.getString("lastName"),
				employeeRS.getString("email"),
				employeeRS.getString("phoneNum"),
				employeeRS.getString("jobTitle"),
				employeeRS.getString("hireDate"),
				employeeRS.getString("fireDate"),
				
				rs.getString("assignedVehiclePlate"),
				rs.getString("driverLicenseNum"),
				rs.getDouble("hourlyRate")
			
			);
			
			}
			
			return null;
		
		}
		
		// Returns all employees id

			public ArrayList<Employee> getAllEmployees() {

			    ArrayList<Employee> employees = new ArrayList<>();

			    String sql = """
			            SELECT employeeID
			            FROM employees
			            """;

			    try(
			            Connection conn = getConnection();
			            PreparedStatement stmt = conn.prepareStatement(sql);
			            ResultSet rs = stmt.executeQuery();
			    ){

			        while(rs.next()) {

			            Employee employee =
			                    getEmployeeById(rs.getString("employeeID"));

			            if(employee != null) {

			                employees.add(employee);

			            }

			        }

			    }
			    catch(SQLException e){

			        e.printStackTrace();

			    }

			    return employees;

			}

}
