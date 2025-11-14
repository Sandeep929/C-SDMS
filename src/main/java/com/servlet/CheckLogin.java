package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/CheckLogin")
public class CheckLogin extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		String target = "";
		if(session != null && session.getAttribute("username") != null) {
			target = "/getstarted.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(target);
			rd.forward(request, response);
		}
		else {
			target = "/login.jsp";
//			request.setAttribute("msg", "Login karo");
			RequestDispatcher rd = request.getRequestDispatcher(target);
			rd.forward(request, response);
		}
	}
}
