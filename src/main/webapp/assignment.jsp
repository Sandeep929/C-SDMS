<%@page import="com.pojo.Assignment"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Create Assignment - Teacher Portal</title>
<link rel="stylesheet" href="css/assignment.css">
</head>
<body>
<header>
<h1>Teacher Portal</h1>
<nav>
<a href="home.jsp">Home</a>
<a href="ShowStudentList">Attendance</a>
<a href="ShowAssignments" style="color: #007BFF;">Assignment</a>
</nav>
</header>

<main>
<div class="content">
<h2>Create New Assignment</h2>

<form class="form-section" action = "AssignmentServlet" method = "post" enctype="multipart/form-data">
<div class="form-row">
<div class="form-group">
<label for="subject">Subject</label>
<select id="subject" name = "Subject" required>
<option value="">Choose a subject...</option>
<option value="Operating System">Operating System</option>
<option value="Database Management">Database Management</option>
<option value="Software Engineering">Software Engineering</option>
<option value="Business Communication">Business Communication</option>
<option value="Theory of Computation">Theory of Computation</option>
</select>
</div>
<div class="form-group">
<label for="dueDate">Due Date</label>
<input type="date" id="dueDate" name = "due_date" required>
</div>
</div>

<div class="form-group">
<label for="title">Assignment Title</label>
<input type="text" id="title" name = "title" placeholder="Enter assignment title..." required>
</div>

<div class="form-group">
<label for="fileInput">Attach File (Optional)</label>
<div class="file-upload">
<input type="file" name = "file" id="fileInput">
</div>
</div>

<div class="form-row">
<div class="form-group">
<label for="maxMarks">Maximum Marks</label>
<input type="number" id="maxMarks" name = "marks" placeholder="100" min="1" required>
</div>
<div class="form-group">
<label for="priority">Priority</label>
<select id="priority" name = "priority">
<option value="normal">Normal</option>
<option value="high">High</option>
<option value="urgent">Urgent</option>
</select>
</div>
</div>

<button type="submit" class="submit-btn">Create Assignment</button>
</form>

<div class="assignments-list">
<h3>Recent Assignments</h3>
<% ArrayList<Assignment> asl = (ArrayList<Assignment>)request.getAttribute("asl"); 
		if(asl == null){
			out.println("Nothing to Show");
		}
		else{
	for(int i = 0; i<asl.size(); i++){
		Assignment as = asl.get(i);
%>
<div class="assignment-card">
<div class="assignment-header">
<div>
<div class="assignment-title"><%=as.getTitle() %></div>
<div class="assignment-subject"><%= as.getSubject() %></div>
</div>
<span class="badge badge-<%= as.getPriority() %>"><%= as.getPriority() %></span>
</div>
<div class="assignment-meta">
<span>📅 Due: <%= as.getDate() %></span>
<span>📝 Marks: <%= as.getMarks() %> </span>
</div>
</div>
<%
		}
	}
%>
</div>
</div>
</main>

<footer>
<p>&copy; 2025 School Management System. All rights reserved.</p>
</footer>
</body>
</html>