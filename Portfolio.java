import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Portfolio extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Satoru Gojo's Portfolio</title>");
        out.println("</head><body>");
        
        out.println("<h1>Satoru Gojo</h1>");
        out.println("<p><strong>Sorcerer Student | Jujutsu Kaisen</strong></p>");
        
        out.println("<h3>Technical Skills</h3>");
        out.println("<span class=\"tag\">neutral \"Infinity\"</span>");
        out.println("<span class=\"tag\">offense-focused \"Blue\" (attraction)</span>");
        out.println("<span class=\"tag\">\"Red\" (repulsion), and the combined \"Hollow Purple\"</span>");
        
        out.println("<h3>Featured Project</h3>");
        out.println("<p>uses the \"Limitless\" technique, which allows for advanced manipulation of space at an atomic level.</p>");
        out.println("<p>Gojo acts as a mentor to students like Yuji Itadori, using his influence to foster a stronger, more capable jujutsu society.</p>");
        
        out.println("</body></html>");
    }
}