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

function formatCard(input) {
    let value = input.value.replace(/\D/g, "");
    let formatted = value.match(/.{1,4}/g);
    input.value = formatted ? formatted.join(" ") : value;
}

function loadCheckout() {
    fetch("https://btech-deals-backend.onrender.com/backend/api/cart?userEmail=" + encodeURIComponent(userEmail), {
        method: "GET",
        credentials: "include"
    })
    .then(response => response.json())
    .then(items => renderCheckout(items))
    .catch(error => {
        console.log("Error:", error);
        restoreSession().then(() => {
            fetch("https://btech-deals-backend.onrender.com/backend/api/cart?userEmail=" + encodeURIComponent(userEmail), {
                method: "GET",
                credentials: "include"
            })
            .then(response => response.json())
            .then(items => renderCheckout(items))
            .catch(err => console.log("Error:", err));
        });
    });
}

function renderCheckout(items) {
    let container = document.getElementById("cart-container");
    container.innerHTML = "";
    let total = 0;

    if(items.length === 0) {
        container.innerHTML = "<p style='text-align:center'>Your cart is empty! <a href='index.html'>Shop Now</a></p>";
        document.getElementById("payment-section").style.display = "none";
        document.getElementById("total-price").innerText = "₹0";
        document.getElementById("payment-total").innerText = "₹0";
        return;
    }

    items.forEach(item => {
        total += item.price * item.quantity;
        container.innerHTML += `
        <div style="border:1px solid #ddd; margin:10px 20px; padding:15px;
                    border-radius:8px; display:flex; justify-content:space-between; align-items:center;">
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

    document.getElementById("total-price").innerText = "₹" + total;
    document.getElementById("payment-total").innerText = "₹" + total;
    window.orderTotal = total;
}

function processPayment() {
    let cardNumber = document.getElementById("card-number").value;
    let expiry = document.getElementById("expiry").value;
    let cvv = document.getElementById("cvv").value;
    let cardName = document.getElementById("card-name").value;

    if(cardNumber === "" || expiry === "" || cvv === "" || cardName === "") {
        alert("Please fill all payment details!");
        return;
    }
    let address = document.getElementById("address").value;
let phone = document.getElementById("phone").value;

if(address === "" || phone === "") {
    alert("Please fill your address and phone number!");
    return;
}

    if(cardNumber.replace(/\s/g,"").length < 16) {
        alert("Please enter valid 16 digit card number!");
        return;
    }

    document.getElementById("payment-modal").style.display = "block";

    setTimeout(() => {
        document.getElementById("processing-text").innerHTML = `
            <h3 style="color:green;">✅ Payment Successful!</h3>
            <p>Amount Paid: <strong>₹${window.orderTotal || 0}</strong></p>
            <p>Transaction ID: <strong>TXN${Math.random().toString(36).substr(2,9).toUpperCase()}</strong></p>
            <br>
            <button onclick="placeOrder()"
                    style="background:#ff9900; border:none; padding:10px 20px;
                           cursor:pointer; border-radius:5px; font-size:16px;">
                Confirm Order
            </button>
        `;
    }, 3000);
}

function placeOrder() {
    let address = document.getElementById("address").value;
    let phone = document.getElementById("phone").value;

    fetch("https://btech-deals-backend.onrender.com/backend/orders?userEmail=" + encodeURIComponent(userEmail), {
        method: "POST",
        credentials: "include",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: "userEmail=" + encodeURIComponent(userEmail) +
              "&address=" + encodeURIComponent(address) +
              "&phone=" + encodeURIComponent(phone)
    })
    .then(() => {
        localStorage.removeItem("cartItems");
        localStorage.setItem("cartCount", 0);
        document.getElementById("processing-text").innerHTML = `
            <h3 style="color:green;">🎉 Order Placed Successfully!</h3>
            <p>Thank you for shopping with us!</p>
            <br>
            <button onclick="window.location.href='index.html'"
                    style="background:#ff9900; border:none; padding:10px 20px;
                           cursor:pointer; border-radius:5px;">
                Continue Shopping
            </button>
        `;
    })
    .catch(error => console.log("Error placing order:", error));
}

function removeItem(cartId) {
    fetch("https://btech-deals-backend.onrender.com/backend/api/cart/remove", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        credentials: "include",
        body: "cart_id=" + cartId
    })
    .then(() => loadCheckout())
    .catch(error => console.log("Error:", error));
}

restoreSession().then(() => loadCheckout());