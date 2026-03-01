package com.kodewala;

import com.kodewala.constructor.Address;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
      
    	
//    	THIS ONE IS FOR CONSTRUCTORE INJECTION
    	EmployeeDetails empDetails=new EmployeeDetails("Yamaha", "2019", new Address());
    	
//    	empDetails.setAddress(new Address());
    }
}
