<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Get Started - Student Management System</title>
  <link rel = "stylesheet" href = "css/getstarted.css">
</head>
<body>
  <header>
    <h1>Student Management</h1>
    <nav>
      <a href="home.jsp">Home</a>
      <a href="about.jsp">About</a>
      <a href="contact.jsp">Contact</a>
      <a href="LogoutServlet">LogOut</a>
    </nav>
  </header>
  <main>
    <div class="tiles">
  	  
      <a style = "text-decoration: none;" href = "manage.jsp" class="tile">
        <h2>Manage Students</h2>
        <p>Add, update, or delete student records easily with this feature.</p>
      </a>
      
      <a style = "text-decoration: none;" href = "showStudents.jsp" class="tile">
        <h2>Show Students</h2>
        <p>Search for students by ID and view the complete list of all students.</p>
      </a>
      
      <a style = "text-decoration: none;" href = "ShowStudentList" class="tile">
        <h2>Update Attendance</h2>
        <p>Update the date wise Attendance of Students</p>
      </a>
      
      <a style = "text-decoration: none;" href = "ShowAssignments" class="tile">
        <h2>Give Assignment</h2>
        <p>Assign the Assignment to all Student</p>
      </a>
      
    </div>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>
