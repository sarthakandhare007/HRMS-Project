
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Designation;
import service.DesignationService;

@WebServlet("/designations")
public class DesignationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private DesignationService designationService;

    @Override
    public void init() throws ServletException {
        designationService = new DesignationService();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String departmentIdValue =
                request.getParameter("departmentId");

        if (departmentIdValue == null ||
                departmentIdValue.trim().isEmpty()) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Department ID is required"
            );
            return;
        }

        try {
            int departmentId =
                    Integer.parseInt(departmentIdValue);

            List<Designation> designations =
                    designationService.getDesignationsByDepartment(
                            departmentId
                    );

            PrintWriter out = response.getWriter();

            out.print("[");

            for (int i = 0; i < designations.size(); i++) {

                Designation designation = designations.get(i);

                if (i > 0) {
                    out.print(",");
                }

                out.print("{");
                out.print("\"designationId\":"
                        + designation.getDesignationId() + ",");
                out.print("\"name\":\""
                        + escapeJson(designation.getName()) + "\"");
                out.print("}");
            }

            out.print("]");

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid Department ID"
            );

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to fetch Designations", e
            );
        }
    }

    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r");
    }
}
