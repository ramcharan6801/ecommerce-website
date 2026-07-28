function signup() {

    let username = document.getElementById("username").value;
    let email = document.getElementById("email").value;
    let password = document.getElementById("password").value;
    let message = document.getElementById("message");

    if(username === "" || email === "" || password === "") {
        message.innerText = "Please fill all fields";
        message.style.color = "red";
        return;
    }

    fetch("https://btech-deals-backend.onrender.com/backend/signup", {
        method: "POST",
        credentials: "include",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: "username=" + encodeURIComponent(username) +
              "&email=" + encodeURIComponent(email) +
              "&password=" + encodeURIComponent(password)
    })
    .then(response => {
        if(response.ok || response.redirected) {
            message.style.color = "green";
            message.innerText = "Account created! Redirecting to login...";
            setTimeout(function() {
                window.location.href = "login.html";
            }, 1200);
        } else {
            message.innerText = "Signup failed. Try a different email.";
            message.style.color = "red";
        }
    })
    .catch(error => {
        message.innerText = "Server error. Please try again.";
        message.style.color = "red";
    });
}
