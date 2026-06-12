import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class OrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String food = request.getParameter("food");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Order Confirmed!</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Phone: " + phone + "</p>");
        out.println("<p>Address: " + address + "</p>");
        out.println("<p>Food Item: " + food + "</p>");
        out.println("</body></html>");
    }
}