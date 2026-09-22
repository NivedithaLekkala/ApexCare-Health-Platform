function login() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;
    const message = document.getElementById("message");

    if (username === "" || password === "") {
        message.innerText = "Please enter username and password.";
        message.style.color = "red";
        return;
    }

    fetch("http://localhost:8081/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            username: username,
            password: password
        })
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Login failed: " + response.status);
        }

        return response.json();
    })
    .then(data => {

        localStorage.setItem("jwtToken", data.token);

        message.innerText = "Login successful!";
        message.style.color = "green";

        console.log("JWT Token:", data.token);
    })
    .catch(error => {

        message.innerText = "Login failed. Please check credentials.";
        message.style.color = "red";

        console.error(error);
    });
}