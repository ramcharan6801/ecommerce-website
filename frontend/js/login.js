function login() {

    let email = document.getElementById("email").value;
    let password = document.getElementById("password").value;
    let message = document.getElementById("message");

    // Validate fields
    if(email === "" || password === "") {
        message.innerText = "Please fill all fields";
        message.style.color = "red";
        return;
    }

    // Send to backend
    fetch("https://btech-deals-backend.onrender.com/backend/login", {
        method: "POST",
        credentials: "include",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: "email=" + encodeURIComponent(email) +
              "&password=" + encodeURIComponent(password)
    })
    .then(response => {
        if(response.ok || response.redirected) {
            // Save email and password in localStorage
            localStorage.setItem("userEmail", email);
            localStorage.setItem("userPassword", password);
            // Redirect to frontend home
            window.location.href = "index.html";
        } else {
            message.innerText = "Invalid Email or Password";
            message.style.color = "red";
        }
    })
    .catch(error => {
        message.innerText = "Server error. Please try again.";
        message.style.color = "red";
    });
}