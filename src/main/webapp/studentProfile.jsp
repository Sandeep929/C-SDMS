<%@page import="com.pojo.Assignment"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="com.pojo.StudentPOJO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Student Profile</title>
  <style>
    @charset "UTF-8";
    /* Basic Reset */
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }

    body {
      background: linear-gradient(135deg, #f5f7fa, #c3cfe2);
      min-height: 100vh;
      display: flex;
      flex-direction: column;
    }

    header {
      background: rgba(255, 255, 255, 0.9);
      backdrop-filter: blur(5px);
      padding: 20px 40px;
      display: flex;
      justify-content: space-between;
      align-items: center;
      box-shadow: 0 8px 20px rgba(0,0,0,0.1);
    }

    header h1 {
      font-size: 1.5rem;
      color: #333;
    }

    nav a {
      margin-left: 20px;
      text-decoration: none;
      color: #333;
      position: relative;
      transition: color 0.3s ease;
    }

    nav a::after {
      content: '';
      position: absolute;
      width: 0%;
      height: 2px;
      left: 0;
      bottom: -5px;
      background: #007BFF;
      transition: width 0.3s ease;
    }

    nav a:hover::after {
      width: 100%;
    }

    nav a:hover {
      color: #007BFF;
    }

    main {
      flex: 1;
      padding: 40px;
      display: flex;
      justify-content: center;
      align-items: flex-start;
    }

    .content {
      background: rgba(255, 255, 255, 0.85);
      backdrop-filter: blur(10px);
      padding: 40px;
      border-radius: 15px;
      box-shadow: 0 12px 30px rgba(0,0,0,0.1);
      width: 100%;
      max-width: 1000px;
      animation: fadeInUp 1s ease forwards;
    }

    @keyframes fadeInUp {
      from {opacity: 0; transform: translateY(50px);}
      to {opacity: 1; transform: translateY(0);}
    }

    h2 {
      margin-bottom: 15px;
      color: #007BFF;
      text-align: left;
    }

    .profile, .attendance, .assignments {
      margin-bottom: 30px;
      text-align: left;
    }

    .profile p, .attendance p {
      margin: 8px 0;
      color: #333;
    }

    table {
      width: 100%;
      border-collapse: collapse;
      margin-top: 15px;
    }

    table th, table td {
      padding: 12px;
      border-bottom: 1px solid #ddd;
      text-align: left;
      vertical-align: middle;
    }

    table th {
      background: #007BFF;
      color: white;
      border-radius: 5px 5px 0 0;
    }

    /* Assignment submission styles */
    .submit-form {
      display: flex;
      gap: 10px;
      align-items: center;
    }

    .submit-form input[type="file"] {
      flex: 1;
      padding: 5px;
      font-size: 0.9rem;
    }

    .submit-form button {
      background: #007BFF;
      color: white;
      padding: 8px 15px;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      transition: transform 0.2s ease, box-shadow 0.2s ease;
    }

    .submit-form button:hover {
      transform: translateY(-2px);
      box-shadow: 0 6px 15px rgba(0,123,255,0.3);
    }

    footer {
      text-align: center;
      padding: 20px;
      background: rgba(255, 255, 255, 0.8);
    }

    /* 3D-like background shapes */
    body::before {
      content: '';
      position: fixed;
      top: -100px;
      right: -100px;
      width: 300px;
      height: 300px;
      background: radial-gradient(circle, #007BFF 0%, transparent 70%);
      border-radius: 50%;
      z-index: -1;
      animation: float 8s ease-in-out infinite alternate;
    }

    @keyframes float {
      0% { transform: translateY(0) translateX(0); }
      100% { transform: translateY(50px) translateX(50px); }
    }
  </style>
</head>
<body>
  <header>
    <h1>Student Portal</h1>
    <nav>
      <a href="LogoutServlet">LogOut</a>
    </nav>
  </header>
	<% 
	StudentPOJO s = (StudentPOJO)session.getAttribute("stu"); 
	ArrayList<Assignment> asl = (ArrayList<Assignment>) request.getAttribute("asl");
	%>
  <main>
    <div class="content">
      <!-- Profile Section -->
      <section class="profile">
        <h2>Student Profile</h2>
        <p><b>Name:</b> <%= s.getStudentName() %></p>
        <p><b>Roll No:</b> <%= s.getStudentID() %></p>
        <p><b>CGPA:</b> <%= s.getStudentMarks() %></p>
        <p><b>Grade:</b> <%= s.getGrade() %></p>
      </section>

      <!-- Attendance Section -->
      <section class="attendance">
        <h2>Attendance</h2>
        <p><b>Overall Attendance:</b> ${ cfa }%</p>
        <table>
          <tr>
            <th>Subject</th>
            <th>Attendance %</th>
          </tr>
        <%
        	Map<String, Integer> am = (Map<String, Integer>)session.getAttribute("am");
        	List<String> keys = new ArrayList<>(am.keySet());
        	for(int i = 0; i<am.size(); i++){
        		
        %>
          <tr>
            <td><%=keys.get(i)%></td>
            <td><%= am.get(keys.get(i))%>%</td>
          </tr>
          <%
        	}
          %>
        </table>
      </section>

      <!-- Assignments Section -->
      <section class="assignments">
        <h2>Assignments</h2>
        <table>
          <tr>
            <th>Subject</th>
            <th>Assignment</th>
            <th>Due Date</th>
            <th>Download Here</th>
          </tr>
          <%
          	for(int i = 0; i<asl.size(); i++){
          		Assignment as = asl.get(i);
          %>
          <tr>
            <td><%= as.getSubject() %></td>
            <td><%= as.getTitle() %></td>
            <td><%= as.getDate() %></td>
            <td>
              <div class="submit-form">
                <a href="DAssignment?sub=<%=as.getSubject()%>&title=<%=as.getTitle()%>&date=<%=as.getDate()%>">
    				<button type="button">Download</button>
				</a>
              </div>
            </td>
          </tr>
          <%
          	}
          %>
        </table>
      </section>
    </div>
  </main>

  <footer>
    <p>&copy; 2025 Student Portal</p>
  </footer>
</body>
</html>
