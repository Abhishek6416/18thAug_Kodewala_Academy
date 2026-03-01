package com.kodewala;

import com.kodewala.constructor.Address;

public class EmployeeDetails {

	
	
	String name;
	String sal;
	
	Address add ;  //eMPLOYEE DETAILS DEPENDS ON PREVIOUS eXP

//	CONSTRUCTOR ->FOR MANDATORY DI & IMMUTABLE
	public EmployeeDetails(String name, String sal, Address add) {

		this.name = name;
		this.sal = sal;
		this.add = add;
	}
	
	
//	USING SETTER INJECTION -->OPTIONAL & MUTUABLE
	
	
	
	public void setAddress(Address _add) {
		
		add=_add;
		
		
	}
	
	
}
