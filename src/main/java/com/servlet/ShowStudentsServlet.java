package com.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DBService.StudentDB;
import com.pojo.StudentPOJO;

@WebServlet("/ShowStudentsServlet")
public class ShowStudentsServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		StudentPOJO s = new StudentPOJO();
		StudentDB dbs = new StudentDB();
		String target = "/showStudents.jsp";
		String b = request.getParameter("b");
		
		if(b.equals("search")) {
			String id = request.getParameter("input");
			if(id != "" && id != null){
			s.setStudentID(id);
			ArrayList<StudentPOJO> al = new ArrayList();
			al = dbs.searchStudent(s);
			if(!al.isEmpty() && al != null) {
				request.setAttribute("list", al);
			}
			else {
				request.setAttribute("status", "Student not found");
			}
			RequestDispatcher rd = request.getRequestDispatcher(target);
			rd.forward(request, response);
			}
			else {
				request.setAttribute("status", "*Enter a valid ID");
				RequestDispatcher rd = request.getRequestDispatcher(target);
				rd.forward(request, response);
			}
		}
		
		else if(b.equals("show")) {
			ArrayList<StudentPOJO> al = new ArrayList();
			al = dbs.getStudent();
			if(!al.isEmpty() && al != null) {
				request.setAttribute("list", al);
			}
			else {
				request.setAttribute("status", "No Student Registered");
			}
			RequestDispatcher rd = request.getRequestDispatcher(target);
			rd.forward(request, response);
		}
		
		else if(b.equals("back")) {
			target = "/getstarted.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(target);
			rd.forward(request, response);
		}
	}

}
