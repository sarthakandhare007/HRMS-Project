package interfaces;

import java.sql.SQLException;
import java.util.List;
import model.Department;

public interface IDepartmentService {
    List<Department> getActiveDepartments() throws SQLException;
}