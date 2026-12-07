package service;

import java.sql.SQLException;
import java.util.List;

import dao.DepartmentDAO;
import interfaces.IDepartmentDAO;
import interfaces.IDepartmentService;
import model.Department;

public class DepartmentService implements IDepartmentService {

    private IDepartmentDAO departmentDAO;

    public DepartmentService() {
        departmentDAO = new DepartmentDAO();
    }

    @Override
    public List<Department> getActiveDepartments() throws SQLException {
        return departmentDAO.getActiveDepartments();
    }
}