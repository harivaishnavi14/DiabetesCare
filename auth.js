```javascript
// ================= AUTHENTICATION CHECK =================

function checkLogin() {
    const userId = localStorage.getItem("userId");
    const role = localStorage.getItem("role");

    if (!userId || !role) {
        window.location.href = "../login.html";
        return false;
    }

    return true;
}


// ================= ROLE CHECK =================

function checkRole(expectedRole) {
    const userId = localStorage.getItem("userId");
    const role = (localStorage.getItem("role") || "").toLowerCase();
    expectedRole = expectedRole.toLowerCase();

    if (!userId || !role) {
        window.location.href = "../login.html";
        return false;
    }

    if (role !== expectedRole) {
        alert("You are not authorized to access this page.");

        if (role === "patient") {
            window.location.href = "../patient/dashboard.html";
        } else if (role === "doctor") {
            window.location.href = "../doctor/dashboard.html";
        } else if (role === "admin") {
            window.location.href = "../admin/dashboard.html";
        } else {
            localStorage.clear();
            window.location.href = "../login.html";
        }

        return false;
    }

    return true;
}


// ================= LOGOUT =================

function logout() {
    localStorage.removeItem("userId");
    localStorage.removeItem("fullName");
    localStorage.removeItem("email");
    localStorage.removeItem("role");

    window.location.href = "../login.html";
}
```