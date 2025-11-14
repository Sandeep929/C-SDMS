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

/**
 * Servlet implementation class UpdateAttendance
 */
@WebServlet("/ShowStudentList")
public class ShowStudentList extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		StudentPOJO s = new StudentPOJO();
		StudentDB dbs = new StudentDB();
		String target = "/Attendance.jsp";
		
		ArrayList<StudentPOJO> al = new ArrayList();
		al = dbs.getStudent();
		if(!al.isEmpty() && al != null) {
			request.setAttribute("list", al);
		}
		else {
			System.out.println("No Student Registered");
			request.setAttribute("status", "No Student Registered");
		}
		RequestDispatcher rd = request.getRequestDispatcher(target);
		rd.forward(request, response);		
	}
}
