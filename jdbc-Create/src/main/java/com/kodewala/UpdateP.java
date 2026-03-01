package com.kodewala;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateP {

	public static void main(String[] args) {
		
		
		try {
			doUpdate();        
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}

	
	
	
	public static void doUpdate() throws SQLException {
		
		
	 Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug","root", "Crj@6416");
	 
	 
	 
	 
	 Statement st=conn.createStatement();
	 
	
	   String sql="UPDATE payment SET status = 'PAID' WHERE status = 'FAILED'";
	   
	   int rowsEffected=st.executeUpdate(sql);
	   
	   
	   System.out.println(rowsEffected);
	   
	    conn.close();
	 
	}
	
}
