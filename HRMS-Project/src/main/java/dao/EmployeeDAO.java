
package dao;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Employee;
import util.DBConnection;

public class EmployeeDAO {

    // Fetch all users from database
    public List<Employee> getAllEmployees() throws SQLException {

        List<Employee> employeeList = new ArrayList<>();

        String sql = "{CALL listEmps()}";

        try (
            Connection con = DBConnection.getConnection();
            CallableStatement cs = con.prepareCall(sql);
            ResultSet rs = cs.executeQuery()
        ) {

            while (rs.next()) {

                Employee emp = new Employee();

                emp.setUserId(rs.getInt("UserId"));
                emp.setEmployeeCode(rs.getString("EmployeeCode"));
                emp.setProfilePicture(rs.getString("ProfilePicture"));
                emp.setFirstName(rs.getString("FirstName"));
                emp.setLastName(rs.getString("LastName"));
                emp.setEmail(rs.getString("Email"));
                emp.setPhoneNumber(rs.getString("PhoneNumber"));

                emp.setDepartmentName(
                    rs.getString("DepartmentName")
                );

                emp.setDesignationName(
                    rs.getString("DesignationName")
                );

                emp.setReportingManager(
                    rs.getString("ReportingManager")
                );

                emp.setDateOfJoining(
                    rs.getString("DateOfJoining")
                );

                emp.setStatus(rs.getString("Status"));
                emp.setCreatedBy(rs.getString("CreatedBy"));
                emp.setModifiedBy(rs.getString("ModifiedBy"));

                employeeList.add(emp);
            }
        }

        return employeeList;
    }
}
