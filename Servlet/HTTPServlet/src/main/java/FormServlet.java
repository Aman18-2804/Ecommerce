import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class FormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<h2>Welcome to CFS </h2>");
        out.println("<p2>You can contact us at 626357xxxx</p>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("POST method called!!!");
        String name = req.getParameter("name");
        String course = req.getParameter("course");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<h2>Student Details:</h2>");
        out.println("<p>Student Name :"+name +"</p>");
        out.println("Student Course :"+course+"</p>");
    }
}
