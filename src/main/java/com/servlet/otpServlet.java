package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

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


@WebServlet("/otpServlet")
public class otpServlet extends HttpServlet {
    
    String target = "";
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession();
		String b = request.getParameter("b");
		
		if(b.equals("Verify OTP")) {
			
			out.println("Verify OTP clicked");
			
		UserPojo u = new UserPojo();
		UserDB dbs = new UserDB();
		String sotp = String.valueOf(session.getAttribute("otp"));
		String uotp = request.getParameter("votp");
		System.out.println(uotp);
		if(sotp != null && sotp.equals(uotp)) {
			u.setUser_type((String)session.getAttribute("user-type"));
			u.setUser((String)session.getAttribute("username"));
			u.setUid((String)session.getAttribute("uid"));
			u.setEmail((String)session.getAttribute("email"));
			u.setPass((String)session.getAttribute("pass"));
			
			out.println("OTP is valid");
			
			if(dbs.createUser(u)) {
				out.println("user created");
				target = "/login.jsp";
				RequestDispatcher rd = request.getRequestDispatcher(target);
				rd.forward(request, response);
			}
			else {
				out.println("user exist");
				target = "/login.jsp";
				RequestDispatcher rd = request.getRequestDispatcher(target);
				request.setAttribute("msg", "User already exist");
				rd.forward(request, response);
			}
		}
		else {
			out.println("otp invalid");
			target = "/otp.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(target);
			rd.forward(request, response);
			}
		}
		else if(b.equals("Resend OTP")) {
			out.println("Resend OTP is Clicked");
			GenOTP go = new GenOTP();
			int otp = go.getOTP((String)session.getAttribute("email"));
			target = "/otp.jsp";
			RequestDispatcher rd = request.getRequestDispatcher(target);
			request.setAttribute("otp_msg", "OTP resent");
			session.setAttribute("otp", otp);
			rd.forward(request, response);
		}
	}

}
