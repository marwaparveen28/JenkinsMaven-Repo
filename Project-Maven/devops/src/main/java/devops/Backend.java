package devops;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
//import java.io.IOException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hello")
public class Backend extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Read the "name" field from the HTML form
        String userName = request.getParameter("name");
        
        // Set the response type to text/html
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Send a dynamic HTML page back to the user's browser
        out.println("<html><body>");
        out.println("<h1>Hello, " + userName + "!</h1>");
        out.println("<p>Your DevOps web application backend is running perfectly.</p>");
        out.println("<a href='index.jsp'>Go Back</a>");
        out.println("</body></html>");
    }
}
