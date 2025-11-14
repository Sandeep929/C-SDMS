package com.DBService;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.pojo.Assignment;
import com.pojo.StudentPOJO;

public class AssignmentDB {
	
	Connection con = null;
	public AssignmentDB() {
		// TODO Auto-generated constructor stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/WebDb","Enter YOUR USERNAME","Enter YOUR PASSWORD");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public boolean AddAssignment(Assignment as) {
		boolean b = false;
		try {
			PreparedStatement ps = con.prepareStatement("insert into Assignments (Subject, Title, File, due_date, MaxMarks, Priority, filetype, filename) values(?,?,?,?,?,?,?,?)");			
			ps.setString(1, as.getSubject());
			ps.setString(2, as.getTitle());
			InputStream inputStream = as.getFilepart().getInputStream();
			ps.setBlob(3, inputStream);

			ps.setString(4,as.getDate());
			ps.setString(5, as.getMarks());
			ps.setString(6, as.getPriority());
			ps.setString(7, as.getMimeType());
			ps.setString(8, as.getFilename());
			
			int count = ps.executeUpdate();
			if(count > 0) {
				b = true;
			}
			inputStream.close(); 
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		return b;
	}
	
	public ArrayList<Assignment> getAssignment (){
		ArrayList<Assignment> as = new ArrayList<Assignment>();
		try {
			PreparedStatement ps = con.prepareStatement("select * from Assignments");
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Assignment a = new Assignment();
				a.setDate(rs.getString("due_date"));
				a.setMarks(rs.getString("MaxMarks"));
				a.setPriority(rs.getString("Priority"));
				a.setSubject(rs.getString("Subject"));
				a.setTitle(rs.getString("title"));
				as.add(a);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		return as;
	}
	
	public ResultSet getA_Assignment(String sub, String tit, String dd) {
		ResultSet rs = null;
		try {
			PreparedStatement ps = con.prepareStatement("Select Subject, Title, File, due_date, filetype, filename from Assignments"
					+ " where subject = ? and title = ? and due_date = ?");
			ps.setString(1, sub);
			ps.setString(2, tit);
			ps.setString(3, dd);
			rs = ps.executeQuery();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return rs;
	}
}
