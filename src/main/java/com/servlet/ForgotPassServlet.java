package com.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DBService.UserDB;
import com.beans.GenOTP;
import com.pojo.UserPojo;

@WebServlet("/ForgotPassServlet")
public class ForgotPassServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		UserPojo u = new UserPojo();
		UserDB dbs = new UserDB();
		int sotp = 0;
		String target = "/forgotpass.jsp";
		String b = request.getParameter("b");
		HttpSession session = request.getSession();
		
		if(b.equals("send")) {
			String email = request.getParameter("email");
			GenOTP go = new GenOTP();
			sotp = go.getOTP(email);
			session.setAttribute("otp", sotp);
			session.setAttribute("email", email);
			if(sotp != 0) {
				request.setAttribute("status", "OTP sent");
			}
			else {
				request.setAttribute("status", "Cannot send otp");
			}
			RequestDispatcher rd = request.getRequestDispatcher(target);
			rd.forward(request, response);
		}
		
		else if(b.equals("reset")) {
			int uotp = Integer.parseInt(request.getParameter("votp"));
			String fpass = request.getParameter("fpass");
			String spass = request.getParameter("spass");
			String email = (String)session.getAttribute("email");
			sotp = (Integer)session.getAttribute("otp");
			if(uotp == sotp && fpass.equals(spass)) {
				u.setEmail(email);
				u.setPass(fpass);
				if(dbs.changePass(u)) {
					target = "/login.jsp";
				}
				else {
					request.setAttribute("status", "Password cannot be changed");
				}
			}
			else {
				request.setAttribute("status", "Invalid OTP or Password");
			}
			RequestDispatcher rd = request.getRequestDispatcher(target);
			rd.forward(request, response);
		}
	}

}
