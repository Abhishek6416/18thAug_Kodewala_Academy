package com.kodewala.poly.override;




class Employee extends Object{
private String firstName;

private String lastName;
	


public Employee(String _firstName,String _lastName) {
	this.firstName=_firstName;
	
	this.lastName=_lastName;
	
}

public boolean equals(Object obj){

Employee e2=(Employee)obj;

return this.firstName.equals(e2.firstName) && this.lastName.equals(e2.lastName);
}


}

//static method overriding-->method hiding
public class Driver {

	public static void main(String[] args) {
		Employee E1=new Employee("Kodewala","Academmy");

		Employee E2=new Employee("Kodewala","Academmy");

	}

}
