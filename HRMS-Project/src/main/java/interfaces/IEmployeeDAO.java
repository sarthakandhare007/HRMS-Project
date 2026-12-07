
package interfaces;

import java.sql.SQLException;
import java.util.List;

import model.Employee;

public interface IEmployeeDAO {

    List<Employee> getAllEmployees() throws SQLException;

}
