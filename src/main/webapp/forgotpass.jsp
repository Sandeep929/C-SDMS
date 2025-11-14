<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Forgot Password - Student Management System</title>
  <link rel = "stylesheet" href="css/forgotpass.css">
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
    <div class="forgot-container">
      <h2>Forgot Password</h2>
      <p>Enter your registered email to receive an OTP and reset your password.</p>
        <form action="ForgotPassServlet" method = "post">
        <input type="email" placeholder="Email Address" name = "email" required />
        <div class="buttons">
          <button type="submit" value = "send" name = "b">Send OTP</button>
        </div>
        </form>
      <form action="ForgotPassServlet" method = "post">
        <input type="text" placeholder="Enter OTP" name = "votp" required />
        <input type="password" placeholder="New Password" name = "fpass" required />
        <input type="password" placeholder="Confirm New Password" name = "spass" required />
        <div class="buttons">
          <button type="submit" value = "reset" name = "b">Reset Password</button>
        </div>
      </form>
    </div>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>
