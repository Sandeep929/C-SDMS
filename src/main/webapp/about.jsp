<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>About - Student Management System</title>
  <link rel = "stylesheet" href = "css/about.css">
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
    <div class="about-container">
      <h2>About This Project</h2>
      <p class="about-text"></p>
    </div>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
  <script>
    const text = "Hello! I'm Sandeep Sihare, and this is a small personal project of mine — a Student Management System developed mainly to practice my Java development skills and web design knowledge. This project is built using Java for backend logic and core web languages like HTML and CSS for the frontend. It showcases my understanding of Java Servlets, JSP, JDBC for database connectivity, and fundamental OOP concepts such as classes, objects, inheritance, and interfaces. In this project, I plan to implement features like student registration, login authentication, CRUD operations for student records, and a clean, responsive user interface with modern design elements and light animations. I aim to strengthen my backend skills and learn how to connect Java with databases efficiently, using best practices like MVC architecture and error handling. Thank you for visiting this project! Feel free to explore and share your feedback.";
    const container = document.querySelector(".about-text");
    let index = 0;
    function typeWriter() {
      if (index < text.length) {
        container.innerHTML += text.charAt(index);
        index++;
        setTimeout(typeWriter, 20);
      }
    }
    window.addEventListener('load', () => {
      setTimeout(typeWriter, 1000);
    });
  </script>
</body>
</html>
