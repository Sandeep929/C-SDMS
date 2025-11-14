package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DBService.StudentDB;
import com.pojo.StudentPOJO;

/**
 * Servlet implementation class StudentInfo
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
@WebServlet("/StudentInfo")
public class StudentInfo extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		String Name = (String)session.getAttribute("username");
		
		StudentPOJO student = new StudentPOJO();
		student.setStudentName(Name);
		
		StudentDB sdb = new StudentDB();
		StudentPOJO nStu =  sdb.getStudent(student);
		
		System.out.println("Hiiiiiiii");
		System.out.println(nStu.getStudentName());
		session.setAttribute("stu", nStu);
		RequestDispatcher rd = request.getRequestDispatcher("/CF_Percentage");
		rd.forward(request, response);
	}
}
