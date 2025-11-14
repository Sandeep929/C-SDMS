package com.DBService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class AttendanceDB {

	Connection con = null;
	public AttendanceDB() {
		// TODO Auto-generated constructor stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/WebDB","Enter YOUR USERNAME","Enter YOUR PASSWORD");
		}
		catch(Exception e) {
			System.out.println("Error Occured: "+e.getMessage());
		}
	}
	
	public boolean MarkAttendance(String Subject, String[] list) {
		boolean b = false;
		PreparedStatement ps = null;
		for(int i = 0; i<list.length; i++) {
			try {
				ps = con.prepareStatement("insert into Attendance values (?,?,?) on duplicate key "
						+ "update attendance_cnt = attendance_cnt + 1");
				ps.setString(1, list[i]);
				ps.setString(2, Subject);
				ps.setInt(3, 1);
				int count = ps.executeUpdate();
				if(count > 0) {
					b = true;
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return b;
	}
	
	public boolean IncrementClasses(String Subject) {
		boolean b = false;
		try {
			PreparedStatement ps = con.prepareStatement("insert into Subjects values(?,?)"
					+ "on duplicate key update total_class_cnt = total_class_cnt + 1");
			ps.setString(1, Subject);
			ps.setInt(2, 1);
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
	
	public int cfAttendance(String id) {
		int cfa = 0;
		try {
			PreparedStatement ps = con.prepareStatement(
				    "SELECT " +
				    "    SUM(COALESCE(a.attendance_cnt, 0)) AS total_attended, " +
				    "    SUM(s.total_class_cnt) AS total_classes, " +
				    "    ROUND((SUM(COALESCE(a.attendance_cnt, 0)) * 100.0 / SUM(s.total_class_cnt)), 2) AS cumulative_percentage " +
				    "FROM subjects s " +
				    "LEFT JOIN attendance a " +
				    "    ON s.subject = a.subject AND a.roll_nu = ?"
				);

			ps.setString(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				cfa = rs.getInt("cumulative_percentage");
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		return cfa;
	}
	
	public Map<String, Integer> SAttendance(String id) {
		Map<String, Integer> am = new HashMap<String, Integer>();
		try {
			PreparedStatement ps = con.prepareStatement(
				    "SELECT " +
				    "    s.subject, " +
				    "    COALESCE(a.attendance_cnt, 0) AS attendance_count, " +
				    "    s.total_class_cnt, " +
				    "    ROUND((COALESCE(a.attendance_cnt, 0) * 100.0 / s.total_class_cnt), 2) AS subject_percentage " +
				    "FROM subjects s " +
				    "LEFT JOIN attendance a " +
				    "    ON s.subject = a.subject AND a.roll_nu = ?"
				);

			ps.setString(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				am.put(rs.getString("subject"), rs.getInt("subject_percentage"));
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		return am;
	}

}
