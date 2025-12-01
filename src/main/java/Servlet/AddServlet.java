package Servlet;

import com.mysql.cj.result.IntegerValueFactory;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
//@WebServlet("/add")
public class AddServlet extends HttpServlet {
//    public class AddServlet extends Servlet
//    public class AddServlet implements Servlet
//public class AddServlet extends GenericServlet


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {;
        Employee employee= new Employee();

        employee.setId(Integer.valueOf(req.getParameter("id")));
        employee.setName(req.getParameter("name"));
        EmployeeService.addEmployee(employee);
        resp.getWriter().write("<h1>Employee Added Successfully</h1>");

    }
}
