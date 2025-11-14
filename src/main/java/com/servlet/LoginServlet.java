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

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
       
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }   
    
    String target = "";
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		
		String source = request.getParameter("b");
		
		
		UserPojo u = new UserPojo();
		UserDB dbs = new UserDB();
		u.setUser(request.getParameter("username"));
		u.setPass(request.getParameter("password"));
		
		if(dbs.checkuser(u)) {
			HttpSession session = request.getSession(false);
			if(session != null) {
				session.invalidate();
			}
			session = request.getSession(true);
			session.setAttribute("username", u.getUser());
			session.setAttribute("welcome", "Welcome");
			System.out.println(dbs.ifteacher(u));
			if(dbs.ifteacher(u)) {
//				System.out.println("Sandeep is a teacher");
			target = "/home.jsp";
			}else {
				target = "/StudentInfo";
			}
		}
		else {
			target = "/login.jsp";
			request.setAttribute("msg", "Invalid Username or Password");
		}
		RequestDispatcher rd = request.getRequestDispatcher(target);
		rd.forward(request, response);
		}
	}
