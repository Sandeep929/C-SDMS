<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Contact - Student Management System</title>
  <link rel = "stylesheet" href = "css/contact.css">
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
    <div class="contact-container">
      <h2>Contact Me</h2>
      <p>If you have any questions or feedback about this Student Management System project, feel free to reach out to me.</p>
      <p>Email: <a href="mailto:siharesandeep25@gmail.com">siharesandeep25@gmail.com</a></p>
      <form action = "FeedbackServlet" method = "post">
        <input type="text" placeholder="Your Name" name = "name" required />
        <input type="email" placeholder="Your Email" name = "email" required />
        <textarea rows="5" placeholder="Your Feedback" name = "feedback" required></textarea>
        <p>${status}</p>
        <button type="submit">Send Feedback</button>
      </form>
    </div>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>
