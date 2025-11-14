package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.beans.GenOTP;

@WebServlet("/FeedbackServlet")
public class FeedbackServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		GenOTP go = new GenOTP();
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String feedback = request.getParameter("feedback");
		
		if(go.sendMail(name, email, feedback)) {
			request.setAttribute("status", "Feedback sent successfully");
		}
		else {
			request.setAttribute("status", "Feedback not sent");
		}
		RequestDispatcher rd = request.getRequestDispatcher("/contact.jsp");
		rd.forward(request, response);
	}

}
