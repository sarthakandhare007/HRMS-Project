package service;

import java.sql.SQLException;
import java.util.List;

import dao.DesignationDAO;
import interfaces.IDesignationDAO;
import interfaces.IDesignationService;
import model.Designation;

public class DesignationService implements IDesignationService {

    private IDesignationDAO designationDAO;

    public DesignationService() {
        designationDAO = new DesignationDAO();
    }

    @Override
    public List<Designation> getDesignationsByDepartment(int departmentId)
            throws SQLException {
        return designationDAO.getDesignationsByDepartment(departmentId);
    }
}