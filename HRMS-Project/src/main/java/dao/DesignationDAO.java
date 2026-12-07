
package dao;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import interfaces.IDesignationDAO;
import model.Designation;
import util.DBConnection;

public class DesignationDAO implements IDesignationDAO {

    @Override
    public List<Designation> getDesignationsByDepartment(
            int departmentId) throws SQLException {

        List<Designation> designationList = new ArrayList<>();

        String sql = "{CALL getDesignationsByDepartment(?)}";

        try (
            Connection con = DBConnection.getConnection();
            CallableStatement cs = con.prepareCall(sql)
        ) {

            cs.setInt(1, departmentId);

            try (ResultSet rs = cs.executeQuery()) {

                while (rs.next()) {

                    Designation designation = new Designation();

                    designation.setDesignationId(
                        rs.getInt("DesignationId")
                    );

                    designation.setDepartmentId(
                        rs.getInt("DepartmentId")
                    );

                    designation.setName(
                        rs.getString("Name")
                    );

                    designationList.add(designation);
                }
            }
        }

        return designationList;
    }
}
