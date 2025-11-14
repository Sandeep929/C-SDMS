package com.servlet;

import java.io.IOException;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DBService.AttendanceDB;
import com.pojo.StudentPOJO;

/**
 * Servlet implementation class CF_Percentage
 */
@WebServlet("/CF_Percentage")
public class CF_Percentage extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		StudentPOJO s = (StudentPOJO)session.getAttribute("stu");
		
		AttendanceDB adb = new AttendanceDB();
		int cfa = adb.cfAttendance(s.getStudentID());
		
		System.out.println(s.getStudentID());
		System.out.println(adb.cfAttendance(s.getStudentID()));
		
		Map<String, Integer> am = adb.SAttendance(s.getStudentID());
		if(am != null) {
			session.setAttribute("am", am);
		}
		else {
			System.out.println("am is null");
		}
		session.setAttribute("cfa", cfa);
//		request.setAttribute("flag", "student");
		RequestDispatcher rd = request.getRequestDispatcher("/GetAssignment");
		rd.forward(request, response);
	}
}
