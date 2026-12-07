
package service;

import java.sql.SQLException;
import java.util.List;

import dao.EmployeeDAO;
import model.Employee;

public class EmployeeService {

    private EmployeeDAO employeeDAO;

    // Constructor
    public EmployeeService() {
        employeeDAO = new EmployeeDAO();
    }

    // Get all employees
    public List<Employee> getAllEmployees() throws SQLException {

        return employeeDAO.getAllEmployees();
    }
}
