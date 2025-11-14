<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Register - Student Management System</title>
  <link rel = "stylesheet" href="css/Register.css">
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
    <div class="register-container">
      <h2>Register</h2>
      <form action="Register" method="post">
        <input type="text" list = "user-type" placeholder="e.g.Teacher" name = "userType" required />
        <datalist id = "user-type">
        	<option value = "Teacher"></option>
        	<option value = "Student"></option>
        </datalist>
        <input type="text" placeholder="Full Name" name = "username" required />
        <input type="text" placeholder="Teacher/Student ID" name = "uid" required />
        <input type="email" placeholder="Email Address" name = "email" required />
        <input type="password" placeholder="Create Password" name = "pass" required />
        <input type="password" placeholder="Confirm Password" name = "c-pass" required />
        <div class="buttons">
          <button type="submit">Continue to OTP</button>
        </div>
      </form>
    </div>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>