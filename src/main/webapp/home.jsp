<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Student Management System</title>
  <link rel = "stylesheet" href="css/home.css">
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
    <div class="content">
      <h2>Welcome to the Student Management System</h2>
      <h2>${username}</h2>
      <p>Manage student records easily and efficiently with a beautiful UI.</p>
      <form action="CheckLogin" method = "post">
      <button type="submit">Get Started</button>
      </form>
    </div>
  </main>

  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>
