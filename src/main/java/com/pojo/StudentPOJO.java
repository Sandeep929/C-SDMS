package com.pojo;

public class StudentPOJO {
	
	private String StudentID = null;
	private String StudentName = null;
	private int StudentMarks = 0;
	private String Grade = null;
	
	public StudentPOJO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StudentPOJO(String StudentID, String StudentName, int StudentMarks, String Grade) {
		super();
		// TODO Auto-generated constructor stub
		this.StudentID = StudentID;
		this.StudentName = StudentName;
		this.StudentMarks = StudentMarks;
		this.Grade = Grade;
	}
	public String getStudentID() {
		return StudentID;
	}
	public void setStudentID(String studentID) {
		StudentID = studentID;
	}
	public String getStudentName() {
		return StudentName;
	}
	public void setStudentName(String studentName) {
		StudentName = studentName;
	}
	public int getStudentMarks() {
		return StudentMarks;
	}
	public void setStudentMarks(int studentMarks) {
		StudentMarks = studentMarks;
	}
	public String getGrade() {
		return Grade;
	}
	public void setGrade(String grade) {
		Grade = grade;
	}
}
