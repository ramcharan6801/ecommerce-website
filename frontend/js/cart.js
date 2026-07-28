let userEmail = localStorage.getItem("userEmail");
let userPassword = localStorage.getItem("userPassword");

if(!userEmail) {
    window.location.href = "login.html";
}

function restoreSession() {
    return fetch("https://btech-deals-backend.onrender.com/backend/login", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        credentials: "include",
        body: "email=" + encodeURIComponent(userEmail) +
              "&password=" + encodeURIComponent(userPassword)
    });
}

function loadCartFromDB() {
    fetch("https://btech-deals-backend.onrender.com/backend/api/cart?userEmail=" + encodeURIComponent(userEmail), {
        method: "GET",
        credentials: "include"
    })
    .then(response => response.json())
    .then(items => renderCart(items))
    .catch(error => {
        console.log("Error:", error);
        restoreSession().then(() => {
            fetch("https://btech-deals-backend.onrender.com/backend/api/cart?userEmail=" + encodeURIComponent(userEmail), {
                method: "GET",
                credentials: "include"
            })
            .then(response => response.json())
            .then(items => renderCart(items))
            .catch(err => console.log("Error:", err));
        });
    });
}

function renderCart(items) {
    let cartContainer = document.getElementById("cart-container");
    cartContainer.innerHTML = "";
    let total = 0;

    if(items.length === 0) {
        cartContainer.innerHTML = `
            <p style="text-align:center; margin:20px;">
                Your cart is empty!
                <a href="index.html">Shop Now</a>
            </p>`;
        return;
    }

    items.forEach(item => {
        total += item.price * item.quantity;
        cartContainer.innerHTML += `
        <div style="border:1px solid #ddd; margin:10px 20px; padding:15px;
                    border-radius:8px; display:flex; justify-content:space-between;
                    align-items:center;">
            <div>
                <h3>${item.name}</h3>
                <p>Price: ₹${item.price}</p>
                <p>Quantity: ${item.quantity}</p>
                <p>Subtotal: ₹${item.price * item.quantity}</p>
            </div>
            <button onclick="removeItem(${item.id})"
                    style="background:red; color:white; border:none;
                           padding:8px 15px; cursor:pointer; border-radius:5px;">
                Remove
            </button>
        </div>
        `;
    });

    cartContainer.innerHTML += `
    <div style="text-align:center; margin:20px;">
        <h2>Total: ₹${total}</h2>
        <a href="checkout.html">
            <button style="background:#ff9900; border:none; padding:15px 30px;
                           font-size:16px; cursor:pointer; border-radius:5px;">
                Proceed to Checkout
            </button>
        </a>
    </div>
    `;
}

function removeItem(cartId) {
    fetch("https://btech-deals-backend.onrender.com/backend/api/cart/remove", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        credentials: "include",
        body: "cart_id=" + cartId
    })
    .then(() => loadCartFromDB())
    .catch(error => console.log("Error:", error));
}

restoreSession().then(() => loadCartFromDB());