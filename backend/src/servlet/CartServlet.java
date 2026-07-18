package servlet;

import dao.CartDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");

        System.out.println("Session email: " + email);

        // Get email from parameter if session lost
        if(email == null) {
            email = request.getParameter("userEmail");
            System.out.println("Email from parameter: " + email);
            if(email != null) {
                session.setAttribute("email", email);
            }
        }

        if(email == null) {
            response.setContentType("application/json");
            response.getWriter().println("{\"error\":\"not logged in\"}");
            return;
        }

        String productIdStr = request.getParameter("product_id");
        System.out.println("Product ID: " + productIdStr);

        int productId = Integer.parseInt(productIdStr);
        CartDAO dao = new CartDAO();
        boolean success = dao.addToCart(email, productId);
        System.out.println("Cart add success: " + success);

        response.setContentType("application/json");
        response.getWriter().println("{\"success\":" + success + "}");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");

        if(email == null) {
            response.sendRedirect("login.html");
            return;
        }

        CartDAO dao = new CartDAO();
        List<String[]> items = dao.getCartItems(email);
        request.setAttribute("cartItems", items);
        request.getRequestDispatcher("cart.jsp").forward(request, response);
    }
}