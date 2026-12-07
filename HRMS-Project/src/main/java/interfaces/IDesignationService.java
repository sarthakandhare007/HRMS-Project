package interfaces;

import java.sql.SQLException;
import java.util.List;
import model.Designation;

public interface IDesignationService {
    List<Designation> getDesignationsByDepartment(int departmentId)
            throws SQLException;
}