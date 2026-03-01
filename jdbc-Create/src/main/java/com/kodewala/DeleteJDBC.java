package com.kodewala;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteJDBC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		try {
			doDelete();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	
	public static void doDelete() throws SQLException {
		
		
//		Connection established
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug", "root", "Crj@6416");
		
		
//		Executing statement
		
		Statement stm=conn.createStatement();
		
		
		  String deleteQuery = "DELETE FROM payment WHERE status = 'PAID'";
		  
		  int deleted=stm.executeUpdate(deleteQuery);
		  
		  System.out.println(deleted);

	}
}
