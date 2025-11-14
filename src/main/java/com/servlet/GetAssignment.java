package com.servlet;

import java.io.IOException;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DBService.AssignmentDB;
import com.pojo.Assignment;

/**
 * Servlet implementation class GetAssignment
 */
@WebServlet("/GetAssignment")
public class GetAssignment extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ArrayList<Assignment> as = new ArrayList<Assignment>();
		AssignmentDB adb = new AssignmentDB();
		as = adb.getAssignment();
		request.setAttribute("asl", as);
		RequestDispatcher rd = request.getRequestDispatcher("/studentProfile.jsp");
		rd.forward(request, response);		
	}
}
