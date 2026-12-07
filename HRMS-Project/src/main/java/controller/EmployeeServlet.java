
package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Employee;
import model.Role;
import model.Department;

import service.EmployeeService;
import service.RoleService;
import service.DepartmentService;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private EmployeeService employeeService;
    private RoleService roleService;
    private DepartmentService departmentService;

    @Override
    public void init() throws ServletException {
        employeeService = new EmployeeService();
        roleService = new RoleService();
        departmentService = new DepartmentService();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Employee List
            List<Employee> employeeList =
                    employeeService.getAllEmployees();

            // Active Roles
            List<Role> roleList =
                    roleService.getActiveRoles();

            // Active Departments
            List<Department> departmentList =
                    departmentService.getActiveDepartments();

            // Send data to JSP
            request.setAttribute("employeeList", employeeList);
            request.setAttribute("roleList", roleList);
            request.setAttribute("departmentList", departmentList);

            request.getRequestDispatcher(
                "/WEB-INF/views/employee/employee-list.jsp"
            ).forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                "Unable to fetch Employee data", e
            );
        }
    }
}
