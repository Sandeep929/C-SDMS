<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Login - Student Management System</title>
  <link rel = "stylesheet" href="css/login.css">
</head>
<body>
  <header>
    <h1>Student Management</h1>
    <nav>
      <a href="home.jsp">Home</a>
      <a href="login.jsp">Login</a>
      <a href="Register.jsp">Register</a>
      <a href="about.jsp">About</a>
      <a href="contact.jsp">Contact</a>
    </nav>
  </header>
  <main>
    <div class="login-container">
      <h2>Welcome Back!</h2>
      <p>Log in to access your dashboard</p>
      <p style="color: red">${msg}</p>
      <form action = "LoginServlet" method = "get">
        <input type="text" placeholder="Username" name = "username" required />
        <input type="password" placeholder="Password" name = "password" required />
        <div class="form-links">
          <a href="forgotpass.jsp">Forgot password?</a>
        </div>
        <button type="submit" value = "login" name = "b">Login</button>
      </form>
    </div>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>
