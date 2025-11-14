package com.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Blob;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.DBService.AssignmentDB;

/**
 * Servlet implementation class DAssignment
 */
@WebServlet("/DAssignment")
public class DAssignment extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		AssignmentDB adb = new AssignmentDB();
		String subject = (String) request.getParameter("sub");
		String tit = request.getParameter("title");
		String date = request.getParameter("date");
		
		ResultSet rs = adb.getA_Assignment(subject, tit, date);
		
		try {
            if (rs != null && rs.next()) {
                // Get file info
                String title = rs.getString("Title"); // or store actual filename in DB
                Blob blob = rs.getBlob("File");
                String mimeType = rs.getString("filetype");
                String fileName = rs.getString("filename"); // or store actual filename in DB
                
                // Set response headers
                response.setContentType(mimeType); // generic binary type
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
                
                // Stream file to client
                InputStream is = blob.getBinaryStream();
                OutputStream os = response.getOutputStream();
                
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = is.read(buffer)) != -1) {
                    os.write(buffer, 0, bytesRead);
                }
                
                is.close();
                os.close();
            } else {
                response.getWriter().write("File not found for the given parameters.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("Error while downloading file: " + e.getMessage());
        }
		
	}
}
