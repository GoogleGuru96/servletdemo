package Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class UpdateServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Integer id = Integer.valueOf(req.getParameter("id"));

        // Fetch existing employee first
        Employee existingEmployee = EmployeeService.getEmployee(id);

        if (existingEmployee != null) {
            // Update fields with new values coming from request
            existingEmployee.setName(req.getParameter("name"));
            // If more fields exist, set them here like:
            // existingEmployee.setSalary(Double.parseDouble(req.getParameter("salary")));
            // existingEmployee.setDept(req.getParameter("dept"));

            EmployeeService.updateEmployee(existingEmployee);
            resp.getWriter().write("<h1>Employee Updated Successfully</h1>");
        } else {
            resp.getWriter().write("<h1>Employee Not Found — Update Failed</h1>");
        }
    }
}
