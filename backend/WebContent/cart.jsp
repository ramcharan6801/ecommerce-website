<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Cart</title>
    <style>
        body { font-family: Arial; margin: 0; padding: 0; }
        .navbar { background: #1b1f3b; color: white; padding: 10px 20px; display: flex; justify-content: space-between; align-items: center; }
        .navbar h1 { color: #7c5cff; margin: 0; }
        .cart { padding: 20px; }
        table { width: 100%; border-collapse: collapse; }
        th { background: #f0f0f0; padding: 10px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .total { font-size: 20px; font-weight: bold; color: #00d9a3; padding: 20px 0; }
        .btn { background: #7c5cff; border: none; padding: 8px 15px; cursor: pointer; border-radius: 4px; }
    </style>
</head>
<body>

<div class="navbar">
    <h1>B-Tech Deals</h1>
    <span>Welcome, <%= session.getAttribute("email") %></span>
    <a href="products" style="color:white;">Continue Shopping</a>
    <a href="login.html" style="color:white;">Logout</a>
</div>

<div class="cart">
    <h2>My Cart</h2>
    <%
        List<String[]> items = (List<String[]>) request.getAttribute("cartItems");
        double total = 0;
        if(items != null && items.size() > 0) {
    %>
    <table>
        <tr>
            <th>Product</th>
            <th>Price</th>
            <th>Quantity</th>
            <th>Subtotal</th>
        </tr>
        <%
            for(String[] item : items) {
                double price = Double.parseDouble(item[2]);
                int qty = Integer.parseInt(item[3]);
                double subtotal = price * qty;
                total += subtotal;
        %>
        <tr>
            <td><%= item[1] %></td>
            <td>₹<%= item[2] %></td>
            <td><%= item[3] %></td>
            <td>₹<%= subtotal %></td>
        </tr>
        <% } %>
    </table>
    <div class="total">Total: ₹<%= total %></div>
   <form action="orders" method="post">
    <button type="submit" class="btn">Place Order</button>
</form>
    <% } else { %>
        <p>Your cart is empty! <a href="products">Shop Now</a></p>
    <% } %>
</div>

</body>
</html>