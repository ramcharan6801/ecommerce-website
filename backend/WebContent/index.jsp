<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>B-Tech Deals</title>
    <style>
        body { font-family: Arial; margin: 0; padding: 0; background: #f3f3f3; }
        .navbar { background: #1b1f3b; color: white; padding: 10px 20px; display: flex; justify-content: space-between; align-items: center; }
        .navbar h1 { color: #7c5cff; margin: 0; font-size: 28px; }
        .navbar a { color: white; text-decoration: none; margin-left: 20px; }
        .navbar a:hover { color: #7c5cff; }
        .products { display: flex; flex-wrap: wrap; padding: 20px; gap: 20px; justify-content: center; }
        .product-card { border: 1px solid #ddd; padding: 15px; width: 220px; border-radius: 8px; text-align: center; background: white; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .product-card img { width: 150px; height: 150px; object-fit: contain; }
        .product-card h3 { font-size: 14px; margin: 10px 0; }
        .product-card p { color: #00d9a3; font-weight: bold; font-size: 18px; }
        .product-card button { background: #7c5cff; border: none; padding: 8px 15px; cursor: pointer; border-radius: 4px; width: 100%; font-size: 14px; }
        .product-card button:hover { background: #6440e0; }
    </style>
</head>
<body>

<div class="navbar">
    <h1>B-Tech Deals</h1>
    <span>Welcome, <%= session.getAttribute("email") %></span>
    <div>
        <a href="cart">🛒 Cart</a>
        <a href="orders">📦 Orders</a>
        <a href="login.html">Logout</a>
    </div>
</div>

<div class="products">
<%
    List<String[]> products = (List<String[]>) request.getAttribute("products");
    if(products != null && products.size() > 0) {
        for(String[] p : products) {
            int price = (int) Double.parseDouble(p[2]);
%>
    <div class="product-card">
        <img src="http://127.0.0.1:5501/<%= p[3] %>" alt="<%= p[1] %>"/>
        <h3><%= p[1] %></h3>
        <p>₹<%= price %></p>
        <form action="cart" method="post">
            <input type="hidden" name="product_id" value="<%= p[0] %>"/>
            <button type="submit">Add to Cart</button>
        </form>
    </div>
<%
        }
    } else {
%>
    <p style="text-align:center;">No products found!</p>
<%
    }
%>
</div>

</body>
</html>