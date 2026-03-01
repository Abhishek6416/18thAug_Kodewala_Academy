package com.kodewala.oops.poly.overriding;




class AadharRegistration{
	
	
	
	public String doRegister(String name) {
		
		System.out.println("AadharRegistration.doRegister(String name)");
		return "asnma";
		
	}
	
//	In method overloading we can do any return type object string whatever it is only method name should be same
//	also method overloading happens within the same class unlike overriding that takes place in child class
	
public void doRegister(int UID,int order) {
	
	System.out.println("AadharRegistration.doRegister(int UID,int order)");
		
	}

public Object doRegister(String passport,String address) {
	
	System.out.println("AadharRegistration.doRegister((String passport,String address)");
	
	return new Object();
	
}
}
public class Driver {

	public static void main(String[] args) {
		
		AadharRegistration a1=new AadharRegistration();
		
		a1.doRegister(12234, 568);
		a1.doRegister("Abk");
		

	}

}
