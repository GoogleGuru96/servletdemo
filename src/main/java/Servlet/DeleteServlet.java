package Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class DeleteServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Integer id = Integer.valueOf(req.getParameter("id"));
        boolean result = EmployeeService.deleteEmployee(id);

        resp.setContentType("text/html");

        resp.getWriter().println("<!DOCTYPE html>");
        resp.getWriter().println("<html>");
        resp.getWriter().println("<head>");
        resp.getWriter().println("<title>Employee Termination</title>");

        resp.getWriter().println("<style>");
        resp.getWriter().println("body {");
        resp.getWriter().println("font-family: Arial, sans-serif;");
        resp.getWriter().println("background-image: url('https://cdn.pixabay.com/photo/2017/01/31/21/23/employee-2028536_1280.png');");   // Cartoon background
        resp.getWriter().println("background-size: cover;");
        resp.getWriter().println("background-position: center;");
        resp.getWriter().println("background-repeat: no-repeat;");
        resp.getWriter().println("background-attachment: fixed;");
        resp.getWriter().println("min-height: 100vh;");
        resp.getWriter().println("margin: 0; padding: 0;");
        resp.getWriter().println("}");

        resp.getWriter().println(".overlay {");
        resp.getWriter().println("background: rgba(255, 255, 255, 0.78);");
        resp.getWriter().println("width: 100%; height: 100vh;");
        resp.getWriter().println("display: flex; justify-content: center; align-items: center;");
        resp.getWriter().println("}");

        resp.getWriter().println(".card {");
        resp.getWriter().println("background: rgba(255, 255, 255, 0.95);");
        resp.getWriter().println("padding: 30px 40px;");
        resp.getWriter().println("border-radius: 12px;");
        resp.getWriter().println("box-shadow: 0 5px 18px rgba(0,0,0,0.30);");
        resp.getWriter().println("width: 430px; text-align: center;");
        resp.getWriter().println("}");

        resp.getWriter().println("h1 { color: #c9302c; font-size: 34px; margin-bottom: 10px; }");
        resp.getWriter().println("p { font-size: 19px; color: #333; margin: 10px 0; }");

        resp.getWriter().println(".btn {");
        resp.getWriter().println("text-decoration: none;");
        resp.getWriter().println("display: inline-block;");
        resp.getWriter().println("background: #c9302c;");
        resp.getWriter().println("padding: 12px 20px;");
        resp.getWriter().println("color: white;");
        resp.getWriter().println("border-radius: 5px;");
        resp.getWriter().println("font-weight: bold;");
        resp.getWriter().println("margin-top: 25px;");
        resp.getWriter().println("}");
        resp.getWriter().println(".btn:hover { background: #9d1c17; }");

        resp.getWriter().println("</style>");
        resp.getWriter().println("</head>");
        resp.getWriter().println("<body>");

        resp.getWriter().println("<div class='overlay'><div class='card'>");

        if (result) {
            resp.getWriter().println("<h1>Employee Terminated</h1>");
            resp.getWriter().println("<p>Employee with ID <strong>" + id + "</strong> has been removed from the system.</p>");
        } else {
            resp.getWriter().println("<h1 style='color:#9d1c17;'>Termination Failed</h1>");
            resp.getWriter().println("<p>No employee found with ID <strong>" + id + "</strong>.</p>");
        }

        resp.getWriter().println("<a href='index.html' class='btn'>Return to Home</a>");
        resp.getWriter().println("</div></div>");

        resp.getWriter().println("</body>");
        resp.getWriter().println("</html>");
    }
}
