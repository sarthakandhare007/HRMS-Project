package dao;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import interfaces.IRoleDAO;
import model.Role;
import util.DBConnection;

public class RoleDAO implements IRoleDAO {

    @Override
    public List<Role> getActiveRoles() throws SQLException {

        List<Role> roleList = new ArrayList<>();

        String sql = "{CALL getActiveRoles()}";

        try (
            Connection con = DBConnection.getConnection();
            CallableStatement cs = con.prepareCall(sql);
            ResultSet rs = cs.executeQuery()
        ) {

            while (rs.next()) {

                Role role = new Role();

                role.setRoleId(rs.getInt("RoleId"));
                role.setRoleName(rs.getString("RoleName"));

                roleList.add(role);
            }
        }

        return roleList;
    }
}