package com.kodewala;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        try {
			connectJDBC();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    
    
    
    
    public static void connectJDBC() throws SQLException {
    	
    	
//    	Create Connection with database
    	
   Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug", "root", "Crj@6416");
    			
    	
//    creating statment object	
    	Statement stm=conn.createStatement();
    	
    	
    	
    	String sql="UPDATE payment SET status = 'FAILED' WHERE status = 'PAID'";

//    	ResultSet res=stm.executeQuery("select * from payment where status='PAID'");
    	
    	
//    	ResultSet res=stm.executeQuery("UPDATE payment SET status = 'FAILED' WHERE status = 'PAID'");
    	int rowsAffected = stm.executeUpdate(sql);

    	System.out.println(rowsAffected + " rows updated.");
    	
    	
    	
    	
//    	while(res.next()) {
//    		int payment_id=res.getInt(1);
//    		
//    		String itemname=res.getString(2);
//    		
//    		String status=res.getString(3);
//    		
//    		
//    		System.out.println("Payement id is "+payment_id+" Item name is "+ itemname +" status is "+status);
//    	}
    }
}
