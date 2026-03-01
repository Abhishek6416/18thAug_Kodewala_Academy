package com.kodewala.object.creation;


class Bmw{
	
	
	public Bmw() {
		System.out.println("Super Class is printed 1st");
	}
}

class Volvo extends Bmw{
	
	public Volvo(){
		super();
		System.out.println("Volvo care is printed 2nd");
		
	}
	
}

class Audi extends Volvo{
	
	public Audi() {
		this("CAR");
		System.out.println("Audi Car is printed 4th after completing the this call");
	}
	
	public Audi(String message) {
		System.out.println("this call is there "+ message);
	}
	
}

public class Driver {

	public static void main(String[] args) {
		
	Audi a1=new Audi();	
		
	}

}
