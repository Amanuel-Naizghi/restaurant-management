package dao.employee;

import model.*;

import java.util.ArrayList;

// This class is used for connecting to other DAO for query manipulation and viewing

public class EmployeeDAO {

    private final EmployeeInsert insert = new EmployeeInsert();
    private final EmployeeReader reader = new EmployeeReader();
    private final EmployeeUpdate update = new EmployeeUpdate();
    private final EmployeeDelete delete = new EmployeeDelete();

    // ---------- CREATE ----------

    public boolean addManager(Manager manager) {
        return insert.addManager(manager);
    }

    public boolean addStaff(Staff staff) {
        return insert.addStaff(staff);
    }

    public boolean addDelivery(Delivery delivery) {
        return insert.addDelivery(delivery);
    }

    // ---------- READ ----------

    public Employee getEmployeeById(String id) {
        return reader.getEmployeeById(id);
    }

    public ArrayList<Employee> getAllEmployees() {
        return reader.getAllEmployees();
    }

    // ---------- UPDATE ----------

    public boolean updateManager(Manager manager) {
        return update.updateManager(manager);
    }

    public boolean updateStaff(Staff staff) {
        return update.updateStaff(staff);
    }

    public boolean updateDelivery(Delivery delivery) {
        return update.updateDelivery(delivery);
    }

    // ---------- DELETE ----------

    public boolean deleteEmployee(String id) {
        return delete.deleteEmployee(id);
    }

}