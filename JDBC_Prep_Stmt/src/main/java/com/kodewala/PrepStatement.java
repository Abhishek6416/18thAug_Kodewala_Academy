package com.kodewala;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PrepStatement {
	
	
	public static void main(String[] args) {
		try {
			doPrepBatch();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	
	
	public static void doPrepBatch() throws SQLException {
		
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug", "root", "Crj@6416");
		
		
		conn.setAutoCommit(false);
		
		String insertQuery=" insert into payment (itemname,status) values(?,?);" ;
		
		PreparedStatement ps=conn.prepareStatement(insertQuery);
		
		
		
		for(int i=1;i<100;i++) {
			
			ps.setString(1, "SAMSUNG-FOLD"+i);
			ps.setString(2, "InProcess");
			ps.addBatch();
		}
		
		
		int[] res = ps.executeBatch();
		
		
		conn.commit();
		
		System.out.println(res.length);
		
		

		
		
	}
}
