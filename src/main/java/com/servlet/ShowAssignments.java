package com.servlet;

import java.io.IOException;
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
 * Servlet implementation class ShowAssignments
 */
@WebServlet("/ShowAssignments")
public class ShowAssignments extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		AssignmentDB asdb = new AssignmentDB();
		ArrayList<Assignment> as = asdb.getAssignment();
		request.setAttribute("asl", as);
		RequestDispatcher rd = request.getRequestDispatcher("/assignment.jsp");
		
		rd.forward(request, response);
	}

}
