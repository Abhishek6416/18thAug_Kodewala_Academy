package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Student {

	
	public void createDatabase() {
		
try {
			
			String url="jdbc:mysql://localhost:3306/";
			String userName="root";
			String password="Crj@6416";
			
			Connection conn=DriverManager.getConnection(url,userName,password);
			
			Statement stm=conn.createStatement();
			
			String query="create database SmiritiPandaaa";
			stm.execute(query);
			System.out.println("Connected Succesfully");
			conn.close();
		}
		
		catch(Exception e) {
			e.printStackTrace();
			
		}
	}
}
