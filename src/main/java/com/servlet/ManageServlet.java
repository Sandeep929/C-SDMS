package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DBService.StudentDB;
import com.pojo.StudentPOJO;


@WebServlet("/ManageServlet")
public class ManageServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String b = request.getParameter("b");
		StudentPOJO s = new StudentPOJO();
		StudentDB dbs = new StudentDB();
		String target = "";
		if(b.equals("Add")) {
			s.setStudentID(request.getParameter("id"));
			s.setStudentName(request.getParameter("name"));
			s.setStudentMarks(Integer.parseInt(request.getParameter("marks")));
			s.setGrade(request.getParameter("grade"));
			
			if(dbs.addStudent(s)) {
				target = "/manage.jsp";
				RequestDispatcher rd = request.getRequestDispatcher(target);
				request.setAttribute("status", "Student Added Successfully");
				rd.forward(request, response);
			}
			else {
				target = "/manage.jsp";
				RequestDispatcher rd = request.getRequestDispatcher(target);
				request.setAttribute("status", "Student cant be added");
				rd.forward(request, response);
			}
		}
		else if (b.equals("Update")) {
			s.setStudentID(request.getParameter("id"));
			s.setStudentName(request.getParameter("name"));
			s.setStudentMarks(Integer.parseInt(request.getParameter("marks")));
			s.setGrade(request.getParameter("grade"));
			
			if(dbs.updateStudent(s)) {
				target = "/manage.jsp";
				RequestDispatcher rd = request.getRequestDispatcher(target);
				request.setAttribute("status", "Student Updated Successfully");
				rd.forward(request, response);
			}
			else {
				target = "/manage.jsp";
				RequestDispatcher rd = request.getRequestDispatcher(target);
				request.setAttribute("status", "Student cant be updated");
				rd.forward(request, response);
			}
		}
		else if (b.equals("Delete")) {
			s.setStudentID(request.getParameter("id"));
			if(dbs.deleteStudent(s)) {
				target = "/manage.jsp";
				RequestDispatcher rd = request.getRequestDispatcher(target);
				request.setAttribute("status", "Student Deleted Successfully");
				rd.forward(request, response);
			}
			else {
				target = "/manage.jsp";
				RequestDispatcher rd = request.getRequestDispatcher(target);
				request.setAttribute("status", "Student cant be deleted");
				rd.forward(request, response);
			}
			
		}
				
	}

}
