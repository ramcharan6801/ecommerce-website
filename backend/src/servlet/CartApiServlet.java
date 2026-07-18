package servlet;

import dao.CartDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CartApiServlet extends HttpServlet {

    // GET - fetch cart items
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");

        // Get email from parameter if session lost
        if(email == null) {
            email = request.getParameter("userEmail");
            if(email != null) {
                session.setAttribute("email", email);
            }
        }

        System.out.println("CartAPI email: " + email);

        if(email == null) {
            out.println("[]");
            return;
        }

        CartDAO dao = new CartDAO();
        List<String[]> items = dao.getCartItems(email);

        StringBuilder json = new StringBuilder("[");
        for(int i = 0; i < items.size(); i++) {
            String[] item = items.get(i);
            json.append("{")
                .append("\"id\":").append(item[0]).append(",")
                .append("\"name\":\"").append(item[1]).append("\",")
                .append("\"price\":").append(item[2]).append(",")
                .append("\"quantity\":").append(item[3])
                .append("}");
            if(i < items.size() - 1) json.append(",");
        }
        json.append("]");

        out.println(json.toString());
    }

    // POST - remove item from cart
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        try {
            int cartId = Integer.parseInt(request.getParameter("cart_id"));
            CartDAO dao = new CartDAO();
            boolean success = dao.removeFromCart(cartId);

            if(success) {
                out.println("{\"success\":true}");
            } else {
                out.println("{\"success\":false}");
            }
        } catch(Exception e) {
            out.println("{\"success\":false}");
            e.printStackTrace();
        }
    }
}