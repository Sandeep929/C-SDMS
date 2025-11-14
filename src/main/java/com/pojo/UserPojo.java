package com.pojo;

public class UserPojo {
	
	String user = null;
	String uid = null;

	String email = null;
	String pass = null;
	String user_type = null;

	public UserPojo() {
		// TODO Auto-generated constructor stub
	}
	
	public String getUser_type() {
		return user_type;
	}

	public void setUser_type(String user_type) {
		this.user_type = user_type;
	}

	public String getUid() {
		return uid;
	}
	
	public void setUid(String uid) {
		this.uid = uid;
	}

	public UserPojo(String user, String email, String pass) {
		super();
		this.user = user;
		this.email = email;
		this.pass = pass;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}
}
