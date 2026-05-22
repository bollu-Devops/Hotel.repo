import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class BookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String name = request.getParameter("name");
        String room = request.getParameter("room");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h1>Booking Successful</h1>");
        out.println("<h2>Customer Name: " + name + "</h2>");
        out.println("<h2>Room Type: " + room + "</h2>");
    }
}
