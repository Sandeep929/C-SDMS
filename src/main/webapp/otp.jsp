 <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>OTP Verification - Student Management System</title>
  <link rel = "stylesheet" href="css/otp.css">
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
    <div class="otp-container">
      <h2>OTP Verification</h2>
      <p>Please enter the OTP sent to your email to complete registration.</p>
      <form action="otpServlet" method = "post">
        <input type="text" placeholder="Enter OTP" name = "votp" required />
        <div class="buttons">
          <button type="submit" name = "b" value="Verify OTP">Verify OTP</button>
          <button type="submit" name = "b" value="Resend OTP">Resend OTP</button>
        </div>
      </form>
    </div>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>
