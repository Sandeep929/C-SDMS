<%@page import="java.util.ArrayList"%>
<%@page import="com.pojo.StudentPOJO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Show Students - Student Management System</title>
  <link rel = "stylesheet" href="css/showStudents.css">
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
    <div class="search-container">
    	
    	<form action="ShowStudentsServlet" method = "post">
      <input type="text" placeholder="Search Student by Student ID" name = "input" />
      <div class="search-buttons">
        <button type="submit" value = "search" name = "b">Search</button>
        <button type ="submit" value = "show" name = "b">Show All</button>
        <button type ="submit" value = "back" name = "b">Back</button>
      </div>
      	</form>
    <p>${status}</p>
    </div>
    <table>
      <thead>
        <tr>
          <th>Student ID</th>
          <th>Student Name</th>
          <th>Marks</th>
          <th>Grade</th>
        </tr>
      </thead>
      <tbody>
        <%
      ArrayList<StudentPOJO> al = (ArrayList<StudentPOJO>)request.getAttribute("list");
      if(al != null){
        for(int i = 0; i < al.size(); i++){
    	  StudentPOJO s = al.get(i);
    	  %>
    	  <tr>
    	  	<td><%=s.getStudentID()%></td>
			<td><%=s.getStudentName()%></td>
			<td><%=s.getStudentMarks()%></td>
			<td><%=s.getGrade()%></td>
		  </tr>
    	  <%
        }
      }
      %>
      </tbody>
    </table>
  </main>
  <footer>
    &copy; 2025 Student Management System. All rights reserved.
  </footer>
</body>
</html>
