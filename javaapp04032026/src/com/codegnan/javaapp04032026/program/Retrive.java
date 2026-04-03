package com.codegnan.javaapp04032026.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Retrive {
	public static void main(String[] args) {
		Connection dbConn = null;
		Statement dbStmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050","root","Shaik@544");
			dbStmt = dbConn.createStatement();
			
			/*String sql = "INSERT INTO students";
			sql+= " VALUES(";
			sql+="108,'mohammed',90,'mohammed@gmail.com','9485458849' ";
			sql+=")";
			
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected != 0) {
				System.out.println("Record 1 saved Sucdessfully");
			}*/
			
			/*String sql = "SELECT * FROM students WHERE student_id = 101";
			ResultSet rs = dbStmt.executeQuery(sql);
			
			if(rs.next()) {
				System.out.println("student found");
				int sId = rs.getInt("student_id");
				String name = rs.getString("student_name");
				
				System.out.println(name+"id is "+sId);
			}*/
			
			String sql = "SELECT * FROM students";
			
			ResultSet dbResultSet =	dbStmt.executeQuery(sql);
			
			while(dbResultSet.next()) {
				int sId = dbResultSet.getInt("student_Id");
				String name = dbResultSet.getString("student_name");
				int marks = dbResultSet.getInt("marks");
				String mail = dbResultSet.getString("email_address");
				String mNo = dbResultSet.getString("mobile_number");
				
			
				
				
				System.out.println("student "+ "ID : "+sId);
				System.out.println("student "+ "NAME : "+name);
				System.out.println("student "+ "MARKS : "+marks);
				System.out.println("student "+ "eMail : "+mail);
				System.out.println("student "+ "Mobile Number : "+mNo);
				System.out.println();
				
				
			}
			
			
			
			
		}catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		
		finally {
			try {
				if(dbStmt != null) {
					dbStmt.close();
				}
				if(dbConn != null) {
					dbConn.close();
				}
			}catch(SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
			
		}
	
	}
}
