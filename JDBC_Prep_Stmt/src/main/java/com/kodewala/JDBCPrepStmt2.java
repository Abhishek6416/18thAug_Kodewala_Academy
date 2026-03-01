package com.kodewala;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCPrepStmt2 {

	public static void main(String[] args) {
		

		
		
		
		try {
			doCreateJDBCPrepStmt();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	public static void doCreateJDBCPrepStmt() throws SQLException {
		
		
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug", "root", "Crj@6416");
		
		String query="Select * from payment where status=?";
		
		
		PreparedStatement ps=conn.prepareStatement(query);
		
	     ps.setString(1, "InProcess");
		
		ResultSet res=ps.executeQuery();
		
		
	while(res.next()) {
		
		int payment_id=res.getInt(1);
		
		String itemName=res.getString(2);
		
		String status=res.getString(3);
		
		
		System.out.println(payment_id+" "+itemName+" "+status);
	}
		
		
		
	}
	
	
	
	
	

}
