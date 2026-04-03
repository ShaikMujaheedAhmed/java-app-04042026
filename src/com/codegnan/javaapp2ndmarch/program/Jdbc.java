package com.codegnan.javaapp2ndmarch.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Jdbc {

	public static void main(String[] args) {
		Connection dbConn = null;
		Statement dbStmt = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050","root","Shaik@544");
			dbStmt = dbConn.createStatement();
			
			String sql = "INSERT INTO students";
			sql+= " VALUES(";
			sql+="108,'mohammed',90,'mohammed@gmail.com','9485458849' ";
			sql+=")";
			
			int noOfRowsAffected = dbStmt.executeUpdate(sql);
			if(noOfRowsAffected != 0) {
				System.out.println("Record 1 saved Sucdessfully");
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
