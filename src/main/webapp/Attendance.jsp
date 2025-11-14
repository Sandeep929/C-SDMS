<%@page import="com.pojo.StudentPOJO"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Update Attendance - Teacher Portal</title>
<link rel="stylesheet" href="css/Attendance.css">
</head>
<body>
<header>
<h1>Teacher Portal</h1>
<nav>
<a href="home.jsp">Home</a>
<a href="Attendance.jsp" style="color: #007BFF;">Attendance</a>
<a href="ShowAssignments">Assignment</a>
</nav>
</header>

<main>
<div class="content">
<h2>Update Attendance</h2>
<p style="color: ${msg eq 'Updated Successfully' ? 'green' : 'red'}">${msg}</p> <%-- eq is equivalent to .equals --%>
<br>
<form class="form-section" action = "UpdateAttendance">
<div class="form-row">
<div>
<label for="subject">Select Subject</label>
<select id="subject" name = "subject" required>
<option value="">Choose a subject...</option>
<option value="Operating System">Operating System</option>
<option value="Database Management">Database Management</option>
<option value="Software Engineering">Software Engineering</option>
<option value="Business Communication">Business Communication</option>
<option value="Theory of Computation">Theory of Computation</option>
</select>
</div>
<div>
<label for="date">Select Date</label>
<input type="date" id="date" required>
</div>
</div>

<div class="student-list">
<h3>Student List</h3>

<% ArrayList<StudentPOJO> sal = (ArrayList<StudentPOJO>)request.getAttribute("list"); 
		
		for(int i = 0; i<sal.size(); i++){	
		StudentPOJO sp = sal.get(i);
%>

<!-- Student 1 -->
<div class="student-item">
<div class="student-info">
<div class="student-details">
<div class="student-name"><%=sp.getStudentName()%></div>
<div class="student-roll">Roll No: <%=sp.getStudentID()%></div>
</div>
</div>
<div class="attendance-toggle">
<input type="checkbox" id="<%=sp.getStudentID()%>" name="attendance" class="attendance-radio" value="<%=sp.getStudentID()%>">
<label for="<%=sp.getStudentID()%>" class="attendance-label label-present">Present</label>
</div>
</div>
<% }
	%>
</div>

<button type="submit" class="submit-btn">Submit Attendance</button>
</form>
</div>
</main>

<footer>
<p>&copy; 2025 School Management System. All rights reserved.</p>
</footer>
</body>
</html>