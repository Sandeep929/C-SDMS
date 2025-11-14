package com.pojo;

import javax.servlet.http.Part;

public class Assignment {
	
	String Subject;
	String date;
	String title;
	Part filepart;
	String marks;
	String priority; 
	String MimeType;
	String filename;
	
	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getMimeType() {
		return MimeType;
	}

	public void setMimeType(String mimeType) {
		MimeType = mimeType;
	}

	public String getSubject() {
		return Subject;
	}

	public void setSubject(String subject) {
		Subject = subject;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Part getFilepart() {
		return filepart;
	}

	public void setFilepart(Part filepart) {
		this.filepart = filepart;
	}

	public String getMarks() {
		return marks;
	}

	public void setMarks(String marks) {
		this.marks = marks;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Assignment() {
		// TODO Auto-generated constructor stub
	}

}
