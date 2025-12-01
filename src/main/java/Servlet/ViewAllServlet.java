package Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ViewAllServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        List<Employee> employees = EmployeeService.viewAllEmployees();
        resp.setContentType("text/html;charset=UTF-8");

        StringBuilder sb = new StringBuilder();

        sb.append("<!DOCTYPE html>");
        sb.append("<html>");
        sb.append("<head>");
        sb.append("<title>All Employees</title>");

        sb.append("<style>");
        sb.append("body {");
        sb.append("font-family: Arial, sans-serif;");
        sb.append("background-image: url('https://cdn.pixabay.com/photo/2016/10/25/12/28/business-1767562_1280.png');");  // Group of employees
        sb.append("background-size: cover;");
        sb.append("background-position: center;");
        sb.append("background-repeat: no-repeat;");
        sb.append("background-attachment: fixed;");
        sb.append("margin: 0; padding: 0;");
        sb.append("}");

        sb.append(".overlay {");
        sb.append("background: rgba(255,255,255,0.80);");
        sb.append("min-height: 100vh;");
        sb.append("padding: 40px;");
        sb.append("}");

        sb.append(".box {");
        sb.append("background: rgba(255,255,255,0.95);");
        sb.append("padding: 25px;");
        sb.append("width: 75%;");
        sb.append("margin: auto;");
        sb.append("border-radius: 10px;");
        sb.append("box-shadow: 0 0 15px rgba(0,0,0,0.25);");
        sb.append("}");

        sb.append("table { width: 100%; border-collapse: collapse; }");
        sb.append("th, td { padding: 12px; font-size: 18px; }");
        sb.append("th { background: #3c6e71; color: white; }");
        sb.append("tr:nth-child(even) { background: #e8f0f2; }");
        sb.append("tr:nth-child(odd) { background: #ffffff; }");
        sb.append("h1 { text-align: center; color: #204051; margin-bottom: 25px; }");
        sb.append("</style>");
        sb.append("</head>");

        sb.append("<body>");
        sb.append("<div class='overlay'>");
        sb.append("<div class='box'>");
        sb.append("<h1>All Employees</h1>");
        sb.append("<table>");
        sb.append("<tr><th>ID</th><th>Name</th></tr>");

        for (Employee emp : employees) {
            sb.append("<tr>");
            sb.append("<td>").append(emp.getId()).append("</td>");
            sb.append("<td>").append(emp.getName()).append("</td>");
            sb.append("</tr>");
        }

        sb.append("</table>");
        sb.append("</div>");
        sb.append("</div>");
        sb.append("</body>");
        sb.append("</html>");

        resp.getWriter().write(sb.toString());
    }
}
