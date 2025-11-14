package com.DBService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.pojo.UserPojo;

public class UserDB {
	
	Connection con = null;
	public UserDB() {
		// TODO Auto-generated constructor stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/WebDB", "Enter YOUR USERNAME", "Enter YOUR PASSWORD");
		}
		catch(Exception e) {
			System.out.println("Error in Connection: "+e.getMessage());
		}
	}
	
	public boolean ifteacher (UserPojo u) {
		boolean b = false;
		
		try {
			PreparedStatement ps = con.prepareStatement("select * from Teachers where TeacherName = ? and pass = ?");
			ps.setString(1, u.getUser());
			ps.setString(2, u.getPass());
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				if(rs.getString("type").equals("Teacher")) {
					b = true;
				}
			}
		}
		catch(SQLException e) {
			System.out.println("Error in Query: "+ e.getMessage());
		}
		
		return b;
	}
	
	public boolean checkuser (UserPojo u) {
		boolean b = false;
		
		try {
			PreparedStatement ps = con.prepareStatement("select * from Teachers where TeacherName = ? and pass = ?");
			ps.setString(1, u.getUser());
			ps.setString(2, u.getPass());
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				b = true;
			}
			else {
				PreparedStatement ps2 = con.prepareStatement("select * from Students where name = ? and pass = ?");
				ps2.setString(1, u.getUser());
				ps2.setString(2, u.getPass());
				
				ResultSet rs2 = ps2.executeQuery();
				if(rs2.next()) {
					b = true;
				}
			}
		}
		catch(SQLException e) {
			System.out.println("Error in Query: "+ e.getMessage());
		}
		
		return b;
	}
	
	public boolean createUser(UserPojo u) {
		boolean b = false;
		
		try {
			PreparedStatement ps = null;
			if(u.getUser_type().equals("Teacher")) {
			ps = con.prepareStatement("insert into Teachers values(?,?,?,?,?)");
			}
			else {
				ps = con.prepareStatement("insert into Students values(?,?,?,?,?)");				
			}
			ps.setString(1, u.getUid());
			ps.setString(2, u.getUser());
			ps.setString(3, u.getPass());
			ps.setString(4, u.getUser_type());			
			ps.setString(5, u.getEmail());
			int count = ps.executeUpdate();
			if(count > 0 ) {
				b = true;
			}
		}
		catch(Exception e) {
			System.out.println("Error in Query: "+e.getMessage());
		}
		
		return b;
	}
	
	public boolean changePass(UserPojo u) {
		boolean b = false;
		
		try {
			PreparedStatement ps = con.prepareStatement("update userInfo set Pass = ? where Email = ?");
			ps.setString(1, u.getPass());
			ps.setString(2, u.getEmail());
			int count = ps.executeUpdate();
			if(count > 0) {
				b = true;
			}
		}
		catch(SQLException e) {
			System.out.println("Error in Query: "+e.getMessage());
		}
		
		return b;
	}
	
//	public static void main(String args[]) {
//		UserDB udb = new UserDB();
//		UserPojo u = new UserPojo();
//		u.setUser("Arvind Upadhyay");
//		u.setPass("arvind");
//		System.out.println(udb.ifteacher(u));
//	}
}
