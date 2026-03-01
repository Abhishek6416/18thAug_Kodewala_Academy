package com.kodewala;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBCPrepStmt {
	
	
	
	
	
	
	
	public static void main(String[] args) {
		
		try {
			crudUsingPrepStmt();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void crudUsingPrepStmt() throws SQLException {
		
		
//		Create Connection(host,userid,password,database)
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug", "root", "Crj@6416");
		

		
//		String query="Select * from paymemt where status='?' and payment_id>?";
		
		String query="Select * from payment where status=? and payment_id>?";
		
		
		PreparedStatement ps=conn.prepareStatement(query);
		ps.setString(1, "PAID");
		ps.setInt(2, 6);

		
		ResultSet rs=ps.executeQuery();
		
		
		while(rs.next()) {
			
			int payment_id=rs.getInt(1);
			
		String item=rs.getString(2);
		
		String status=rs.getString(3);
//		set autocommit=false;
		
//		commit
//		CSV-->COMMMA SEPEARTED VALUE FILE
		
		
		System.out.println("Payment id is "+payment_id+" Item name is "+item+" status is "+status);
		}
		
		
	}

}
