<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Orders</title>
    <style>
        body { font-family: Arial; margin: 0; padding: 0; }
        .navbar { background: #1b1f3b; color: white; padding: 10px 20px; display: flex; justify-content: space-between; align-items: center; }
        .navbar h1 { color: #7c5cff; margin: 0; }
        .orders { padding: 20px; }
        table { width: 100%; border-collapse: collapse; }
        th { background: #f0f0f0; padding: 10px; text-align: left; }
        td { padding: 10px; border-bottom: 1px solid #ddd; }
        .success { background: #d4edda; padding: 15px; border-radius: 5px; margin-bottom: 20px; color: #155724; }
    </style>
</head>
<body>

<div class="navbar">
    <h1>B-Tech Deals</h1>
    <span>Welcome, <%= session.getAttribute("email") %></span>
    <a href="products" style="color:white;">🛍 Shop</a>
    <a href="cart" style="color:white;">🛒 Cart</a>
    <a href="login.html" style="color:white;">Logout</a>
</div>

<div class="orders">
    <div class="success">✅ Order Placed Successfully!</div>
    <h2>My Orders</h2>
    <%
        List<String[]> orders = (List<String[]>) request.getAttribute("orders");
        if(orders != null && orders.size() > 0) {
    %>
    <table>
        <tr>
            <th>Order ID</th>
            <th>Product</th>
            <th>Quantity</th>
            <th>Total Price</th>
            <th>Order Date</th>
        </tr>
        <%
            for(String[] order : orders) {
        %>
        <tr>
            <td>#<%= order[0] %></td>
            <td><%= order[1] %></td>
            <td><%= order[2] %></td>
            <td>₹<%= order[3] %></td>
            <td><%= order[4] %></td>
        </tr>
        <% } %>
    </table>
    <% } else { %>
        <p>No orders yet! <a href="products">Shop Now</a></p>
    <% } %>
</div>

</body>
</html>