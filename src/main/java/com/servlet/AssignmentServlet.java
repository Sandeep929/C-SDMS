package com.servlet;

import java.io.IOException;
import java.nio.file.Paths;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.DBService.AssignmentDB;
import com.pojo.Assignment;

/**
 * Servlet implementation class AssignmentServlet
 */
@MultipartConfig
@WebServlet("/AssignmentServlet")
public class AssignmentServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String Subject = request.getParameter("Subject");
		String date = request.getParameter("due_date");
		String title = request.getParameter("title");
		Part filepart = request.getPart("file");
		String marks = request.getParameter("marks");
		String priority = request.getParameter("priority");
		String filename = Paths.get(filepart.getSubmittedFileName()).getFileName().toString();
		
		Assignment as = new Assignment();
		
		as.setSubject(Subject);
		as.setTitle(title);
		as.setDate(date);
		as.setFilepart(filepart);
		as.setMimeType(filepart.getContentType());
		as.setMarks(marks);
		as.setPriority(priority);
		as.setFilename(filename);
		AssignmentDB asdb = new AssignmentDB();
		
		if(asdb.AddAssignment(as)) {
			request.setAttribute("msg","Uploaded Successfully");
		}
		else {
			request.setAttribute("msg","Failed");			
		}
		
		RequestDispatcher rd = request.getRequestDispatcher("/ShowAssignments");
		rd.forward(request, response);
	}
}
