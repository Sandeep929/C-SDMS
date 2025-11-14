<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Manage Students - Student Management System</title>
  <link rel = "stylesheet" href="css/manage.css">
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
    <div class="form-container">
      <h2>Manage Student</h2>
      <form action = "ManageServlet" method = "post">
        <input type="text" placeholder="Student ID" name = "id" />
        <input type="text" placeholder="Student Name" name = "name" />
        <input type="number" placeholder="Marks" name = "marks" />
        <input type="text" placeholder="Grade" name = "grade" />
        <p>${status}</p>
        <div class="buttons">
          <button type="submit" value = "Add" name = "b">Add</button>
          <button type="submit" value = "Update" name = "b">Update</button>
          <button type="submit" value = "Delete" name = "b">Delete</button>
          <button type="button" value = "Back" name = "b"><a style = "text-decoration: none; color: white;" href = "getstarted.jsp">Back</a></button>
        </div>
      </form>
    </div>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>
