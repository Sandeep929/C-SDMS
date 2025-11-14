package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DBService.AttendanceDB;

/**
 * Servlet implementation class UpdateAttendance
 */
@WebServlet("/UpdateAttendance")
public class UpdateAttendance extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String subject = request.getParameter("subject");
		String [] roll_list = request.getParameterValues("attendance");
		
		AttendanceDB adb = new AttendanceDB();
		boolean ct = adb.IncrementClasses(subject);
		boolean ma = adb.MarkAttendance(subject, roll_list);
		
		if(ct && ma) {
			request.setAttribute("msg","Updated Successfully");
		}
		else {
			request.setAttribute("msg","Not Updated");
		}
		RequestDispatcher rd = request.getRequestDispatcher("/ShowStudentList");
		rd.forward(request, response);
	}
}
