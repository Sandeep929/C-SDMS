package com.beans;

import java.util.Properties;
import java.util.Random;

import javax.mail.*;
import javax.mail.PasswordAuthentication;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class GenOTP {

	public GenOTP() {
		// TODO Auto-generated constructor stub
	}
	
	public int getOTP(String mail) {
		
		Random rand = new Random();
		int otp = rand.nextInt(10000);
		
		final String myID = "ENTER YOUR EMAIL ID";
		final String myPass = "ENTER YOUR EMAIL PASSWORD";
		
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.starttls.required", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
		props.put("mail.smtp.ssl.protocols", "TLSv1.2"); // ✅ ADD THIS LINE
		props.put("mail.debug", "true");
		
		Session session = Session.getInstance(props, 
				new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication(){
				return new PasswordAuthentication(myID,myPass);
			}
		}
				);
		
		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(myID));
			message.setRecipients(
					Message.RecipientType.TO, 
					InternetAddress.parse(mail));
			message.setSubject("Your OTP Code");
			message.setText("Your OTP is: "+otp);
			
			Transport.send(message);
			System.out.println("OTP sent Succesfully");
		}
		catch(MessagingException e) {
			System.out.println("Error in sending otp: "+e.getMessage());
			return 0;
		}
		return otp;
	}
	public boolean sendMail(String name, String mail, String feedback) {
		
		boolean b = false;
		final String myID = "roasttv150823@gmail.com";
		final String myPass = "pxrrmegibwtnqkud";
		final String FeedbackID = "siharesandeep25@gmail.com";
		
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.starttls.required", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
		props.put("mail.smtp.ssl.protocols", "TLSv1.2"); // ✅ ADD THIS LINE
		props.put("mail.debug", "true");
		
		Session session = Session.getInstance(props, 
				new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication(){
				return new PasswordAuthentication(myID,myPass);
			}
		}
				);
		
		try {
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(myID));
			message.setRecipients(
					Message.RecipientType.TO, 
					InternetAddress.parse(FeedbackID));
			message.setSubject("Feedback");
			message.setText("From:	"+name+"\nMail ID: "+mail+"\nFeedback:\n"+feedback);
			
			Transport.send(message);
			System.out.println("Email sent Succesfully");
			b = true;
		}
		catch(MessagingException e) {
			System.out.println("Error in sending Feedback: "+e.getMessage());
		}
		return b;
	}
}
