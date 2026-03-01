package com.kodewala;

//import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import java.sql.ResultSet;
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
			doCreate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    
    
    public static void doCreate() throws SQLException {
    	
    	
    Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/zepto_18th_aug", "root", "Crj@6416");
    
    Statement stm= connection.createStatement();
    
    ResultSet res= stm.executeQuery("select * from payment");
      

    while(res.next()) {
    	int payment_id=res.getInt(1);
    	
    	String itemName=res.getString(2);
    	
    	String status=res.getString(3);
    	
    	System.out.println(payment_id+" "+itemName+ " "+" "+status);
    }
 
    }
}
