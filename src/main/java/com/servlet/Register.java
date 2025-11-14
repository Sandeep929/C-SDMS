package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.beans.GenOTP;

@WebServlet("/Register")
public class Register extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String target = "/otp.jsp";
		String username = request.getParameter("username");
		String uid = request.getParameter("uid");
		String email = request.getParameter("email");
		String user_type = request.getParameter("userType");
		System.out.println(request.getParameter("userType"));
		String pass = request.getParameter("pass");
		String c_pass = request.getParameter("c-pass");
		if(pass.equals(c_pass) && pass != "") {
			pass = request.getParameter("pass");
		}
		GenOTP go = new GenOTP();
		int otp = go.getOTP(email);
		
		HttpSession session = request.getSession();
		
		session.setAttribute("uid", uid);
		session.setAttribute("username", username);
		session.setAttribute("email", email);
		session.setAttribute("user-type", user_type);
		session.setAttribute("pass", pass);
		session.setAttribute("otp", otp);
		
		RequestDispatcher rd = request.getRequestDispatcher(target);
		rd.forward(request, response);
	}

}
