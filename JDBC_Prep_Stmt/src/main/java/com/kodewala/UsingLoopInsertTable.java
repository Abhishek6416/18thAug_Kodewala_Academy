package com.kodewala;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsingLoopInsertTable {
	
	
	private static Object result;


	public static void main(String[] args) {
		
		
		
		try {
			doInsert();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void doInsert() throws SQLException {
		
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug", "root", "Crj@6416");
		
		
		conn.setAutoCommit(false);
		
		
		String InsertQuery=" Insert into payment(itemname,status) values(?,?)";
		PreparedStatement ps=conn.prepareStatement(InsertQuery);
		
		for(int i=1;i<50;i++) {
			ps.setString(1, "Iphone"+i);
			
			ps.setString(2, "Failed");
			
			ps.addBatch();
		}
		
		
		int[] res = ps.executeBatch();
		
		conn.commit();
		System.out.println(res.length);
		
	}

}
