package com.kodewala.JDBC_Transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        
        try {
			doTransaction();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    
    
    
    
    
    public static void doTransaction() throws SQLException {
    	Connection conn=null;
    	
    	try {
		 conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug", "root", "Crj@6416");
			
			conn.setAutoCommit(false);
			
			String query="Update orders set orderstatus=? where order_id=?";
			
			PreparedStatement ps=conn.prepareStatement(query);
			
			ps.setString(1,"PLACED");
			ps.setInt(2, 2);
			
			
			int recordUpdate=ps.executeUpdate();
			
			
			if(recordUpdate>0) {
				System.out.println("App.doTransaction()....order placed only.SuccessFull");
				
			}
			
			
			String paymentUpdate="Update payment set status=? where payment_id=?";
			
			ps=conn.prepareStatement(paymentUpdate);
			
			ps.setString(1, "Completed");
			
			ps.setInt(2, 2);
			
			recordUpdate=ps.executeUpdate();
			
			
			
			
			if(recordUpdate>0) {
				System.out.println("App.doTransaction()......ORDER HAS BEEN UPDATED");
			}
			
			conn.commit();
		} catch (SQLException e) {
			
			 
			
			try {
				conn.rollback();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
    	
    }
    
}


