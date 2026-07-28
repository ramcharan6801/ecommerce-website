// Check login
let userEmail = localStorage.getItem("userEmail");
if(!userEmail) {
    window.location.href = "login.html";
} else {
    document.getElementById("user-name").innerText = "Hello, " + userEmail;
}

// Logout function
function logout() {
    localStorage.removeItem("userEmail");
    localStorage.removeItem("cartItems");
    localStorage.setItem("cartCount", 0);
    fetch("https://btech-deals-backend.onrender.com/backend/logout", {
        method: "GET",
        credentials: "include"
    });
    window.location.href = "login.html";
}

// Cart count
let productsContainer = document.getElementById("products");
let cart = document.getElementById("cart-count");
let cartCount = Number(localStorage.getItem("cartCount")) || 0;
cart.innerText = cartCount;

// Load products from backend
function loadProductsFromDB() {
    fetch("https://btech-deals-backend.onrender.com/backend/api/products", {
        method: "GET",
        credentials: "include"
    })
    .then(response => response.json())
    .then(products => {
        productsContainer.innerHTML = "";
        products.forEach(product => {
            productsContainer.innerHTML += `
            <div class="card product">
                <img src="${product.image}">
                <h3 class="product-name">${product.name}</h3>
                <p class="price">₹${product.price}</p>
                <button class="add-cart" onclick="addToCart(${product.id}, '${product.name}', ${product.price})">
                    Add to Cart
                </button>
            </div>
            `;
        });

        // Search functionality
        let search = document.getElementById("search");
        search.addEventListener("keyup", () => {
            let value = search.value.toLowerCase();
            document.querySelectorAll(".product").forEach(product => {
                let name = product.querySelector(".product-name").innerText.toLowerCase();
                product.style.display = name.includes(value) ? "block" : "none";
            });
        });
    })
    .catch(error => {
        console.log("Error loading products:", error);
        loadHardcodedProducts();
    });
}

// Add to cart
function addToCart(productId, name, price) {
    console.log("Adding to cart:", productId, name, price);

    let userEmail = localStorage.getItem("userEmail");

    fetch("https://btech-deals-backend.onrender.com/backend/cart", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        credentials: "include",
        body: "product_id=" + productId + "&userEmail=" + encodeURIComponent(userEmail)
    })
    .then(response => {
        console.log("Cart response status:", response.status);
        return response.json();
    })
    .then(data => {
        console.log("Cart response:", data);
        if(data.success) {
            cartCount++;
            cart.innerText = cartCount;
            localStorage.setItem("cartCount", cartCount);
            alert(name + " added to cart!");
        }
    })
    .catch(error => {
        console.log("Error adding to cart:", error);
    });
}

// Fallback hardcoded products
function loadHardcodedProducts() {
    let productData = [
        { id:1, name:"iPhone 15", price:"79999", image:"images/phone.jpg" },
        { id:2, name:"Gaming Laptop", price:"65999", image:"images/laptop.jpg" },
        { id:3, name:"Headphones", price:"2999", image:"images/headphones.jpg" }
    ];

    productData.forEach(product => {
        productsContainer.innerHTML += `
        <div class="card product">
            <img src="${product.image}">
            <h3 class="product-name">${product.name}</h3>
            <p class="price">₹${product.price}</p>
            <button class="add-cart" onclick="addToCart(${product.id}, '${product.name}', ${product.price})">
                Add to Cart
            </button>
        </div>
        `;
    });

    // Search functionality
    let search = document.getElementById("search");
    search.addEventListener("keyup", () => {
        let value = search.value.toLowerCase();
        document.querySelectorAll(".product").forEach(product => {
            let name = product.querySelector(".product-name").innerText.toLowerCase();
            product.style.display = name.includes(value) ? "block" : "none";
        });
    });
}

// Start loading products
loadProductsFromDB();