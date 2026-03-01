package com.kodewala.oops.polymorphism;





class Banking{
	
	public void fundTransfer() {
		System.out.println("FUND IS GETTING TRANSFERED IN FUNDTRANSFER");
	}
	
}




class HDFC extends Banking{
	
	
	@Override
	public void fundTransfer() {
		System.out.println("CHILD CLASS FUND IS GETTING TRANSFERED");
		
	}
	
	
}


class SBI extends Banking{
	
	
	@Override
	public void fundTransfer() {
		
		
		System.out.println("SBI CLASS IS BEING USED");
	}
	
}

public class DriverPoly {

	
	
	
	public static void main(String[] args) {
		
		
		
		
//		Banking b=new Banking();
//		b.fundTransfer();
//		
		
//		COMPILE TIME->FUND TRANSFER(METHOD SHOULD BE AVAILLABLE IN bANKING)
		
//		runTime-->call the method banking class
		
		
		
		
		
		
//		Banking b1=new new HDFC();
		
//		b1.fundTransfer();
		
		
//		CompileTime--> fundTransfer(method should be available in Banling)
//		RUN TIME:---> CALL THE METHOD OF HDFC CLASS
		
//		IN RUN TIME IT WILL CALL ACTUAL OBJECT TYPE -->THAT IS THE OBJECT THAT IS CREATED 
		
		
		
//		bANKING B2=NEW SBI()
		
//		B2.FUNDtRANSFER();
	}
}
