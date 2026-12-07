package dao;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import interfaces.IDepartmentDAO;
import model.Department;
import util.DBConnection;

public class DepartmentDAO implements IDepartmentDAO {

    @Override
    public List<Department> getActiveDepartments() throws SQLException {

        List<Department> departmentList = new ArrayList<>();

        String sql = "{CALL getActiveDepartments()}";

        try (
            Connection con = DBConnection.getConnection();
            CallableStatement cs = con.prepareCall(sql);
            ResultSet rs = cs.executeQuery()
        ) {

            while (rs.next()) {

                Department department = new Department();

                department.setDepartmentId(
                    rs.getInt("DepartmentId")
                );

                department.setName(
                    rs.getString("Name")
                );

                departmentList.add(department);
            }
        }

        return departmentList;
    }
}