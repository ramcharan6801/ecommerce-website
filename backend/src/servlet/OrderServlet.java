package servlet;

import dao.OrderDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");

        if(email == null) {
            email = request.getParameter("userEmail");
            if(email != null) {
                session.setAttribute("email", email);
            }
        }

        String address = request.getParameter("address");
        String phone = request.getParameter("phone");

        System.out.println("Order email: " + email);

        if(email == null) {
            response.setContentType("application/json");
            response.getWriter().println("{\"error\":\"not logged in\"}");
            return;
        }

        OrderDAO dao = new OrderDAO();
        boolean success = dao.placeOrder(email, address, phone);

        response.setContentType("application/json");
        response.getWriter().println("{\"success\":" + success + "}");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");

        if(email == null) {
            email = request.getParameter("userEmail");
        }

        if(email == null) {
            response.sendRedirect("login.html");
            return;
        }

        OrderDAO dao = new OrderDAO();
        List<String[]> orders = dao.getOrders(email);
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("orders.jsp").forward(request, response);
    }
}
