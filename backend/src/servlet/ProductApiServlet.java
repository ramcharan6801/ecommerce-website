package servlet;

import dao.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductApiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        ProductDAO dao = new ProductDAO();
        List<String[]> products = dao.getAllProducts();

        StringBuilder json = new StringBuilder("[");
        for(int i = 0; i < products.size(); i++) {
            String[] p = products.get(i);
            json.append("{")
                .append("\"id\":").append(p[0]).append(",")
                .append("\"name\":\"").append(p[1]).append("\",")
                .append("\"price\":").append(p[2]).append(",")
                .append("\"image\":\"").append(p[3]).append("\"")
                .append("}");
            if(i < products.size() - 1) json.append(",");
        }
        json.append("]");

        out.println(json.toString());
    }
}