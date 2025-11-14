package com.DBService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.pojo.StudentPOJO;



public class StudentDB {
	
	Connection con = null;
	public StudentDB() {
		// TODO Auto-generated constructor stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/WebDB","Enter YOUR USERNAME","Enter YOUR PASSWORD");
		}
		catch(Exception e) {
			System.out.println("Error Occured: "+e.getMessage());
		}
	}
	
	public boolean addStudent(StudentPOJO s) {
		boolean b = false;
		try {
		PreparedStatement ps = con.prepareStatement("insert into StudentData values(?,?,?,?)");
		ps.setString(1, s.getStudentID());
		ps.setString(2, s.getStudentName());
		ps.setInt(3, s.getStudentMarks());
		ps.setString(4, s.getGrade());
		int count = ps.executeUpdate();
		if(count>0) {
			b = true;
		}
		}
		catch(SQLException e) {
			System.out.println("Error Occured: "+e.getMessage());
		}
		return b;
	}
	public boolean deleteStudent(StudentPOJO s) {
		boolean b = false;
		try {
			PreparedStatement ps = con.prepareStatement("delete from StudentData where roll_num = ?");
			ps.setString(1, s.getStudentID());
			int count = ps.executeUpdate();
			if(count>0) {
				b = true;
			}
		}
		catch(SQLException e) {
			System.out.println("Error Occured: "+e.getMessage());
		}
		return b;
	}
	public boolean updateStudent(StudentPOJO s) {
		boolean b = false;
		try {
			PreparedStatement ps = con.prepareStatement("update StudentData set name = ?, marks = ?, grade = ? where roll_num = ?");
			ps.setString(1, s.getStudentName());
			ps.setInt(2, s.getStudentMarks());
			ps.setString(3, s.getGrade());
			ps.setString(4, s.getStudentID());
			int count = ps.executeUpdate();
			if(count>0) {
				b = true;
			}
		}
		catch(SQLException e) {
			System.out.println("Error Occured: "+e.getMessage());
		}
		return b;
	}
	
	public ArrayList<StudentPOJO> searchStudent(StudentPOJO s) {
		ArrayList<StudentPOJO> al = new ArrayList<StudentPOJO>();
		try {
			PreparedStatement ps = con.prepareStatement("Select * from StudentData where roll_num = ?");
			ps.setString(1, s.getStudentID());
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				StudentPOJO stu = new StudentPOJO(
						rs.getString("roll_num"),
						rs.getString("name"),
						rs.getInt("CGPA"),
						rs.getString("grade")
						);
				al.add(stu);
			}
		}
		catch(SQLException e){
			System.out.println("Error Occured: "+e.getMessage());
		}
		return al;
	}
	
	public StudentPOJO getStudent(StudentPOJO s) {
		StudentPOJO student = null;
		try {
			PreparedStatement ps = con.prepareStatement("Select * from StudentData where name = ?");
			ps.setString(1, s.getStudentName());
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				StudentPOJO stu = new StudentPOJO(
						rs.getString("roll_num"),
						rs.getString("name"),
						rs.getInt("CGPA"),
						rs.getString("grade")
						);
				student = stu;
			}
		}
		catch(SQLException e){
			System.out.println("Error Occured: "+e.getMessage());
		}
		return student;
	}
	public ArrayList<StudentPOJO> getStudent() {
		ArrayList<StudentPOJO> al = new ArrayList<StudentPOJO>();
		try {
			PreparedStatement ps = con.prepareStatement("Select * from StudentData");
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				StudentPOJO stu = new StudentPOJO(
						rs.getString("roll_num"),
						rs.getString("name"),
						rs.getInt("CGPA"),
						rs.getString("grade")
						);
				al.add(stu);
			}
		}
		catch(SQLException e){
			System.out.println("Error Occured: "+e.getMessage());
		}
		return al;
	}
		
}