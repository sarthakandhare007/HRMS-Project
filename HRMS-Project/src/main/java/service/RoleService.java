package service;

import java.sql.SQLException;
import java.util.List;

import dao.RoleDAO;
import interfaces.IRoleDAO;
import interfaces.IRoleService;
import model.Role;

public class RoleService implements IRoleService {

    private IRoleDAO roleDAO;

    public RoleService() {
        roleDAO = new RoleDAO();
    }

    @Override
    public List<Role> getActiveRoles() throws SQLException {
        return roleDAO.getActiveRoles();
    }
}