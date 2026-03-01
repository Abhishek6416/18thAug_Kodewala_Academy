package com.kodewala.oops.polymorphism;



class Bill{
	
	
	public Banking generateBill() {   //HERE WE ARE RETURNONG BANKING
		System.out.println("Bill.generateBill()");
		return new Banking();
	}
	
}


class Invoice extends Bill{
	//HERE WE ARE RETURNING SBI AS SBI IS CHILD OF BANKING SO CONCEPT OF CO VARIANT SAYS AS IT SBI IS CHILD
//	OF BANKING WE CAN RETURN OR OVERRIDE IN OVERRIDING METHOD
	
	@Override
	public SBI generateBill() {           //THIS IS COVARIANT CONCEPT
		System.out.println("Invoice.generateBill()");
		return new SBI();
	}
}

public class CovariantConcept {
	
	
	public static void main(String[] args) {
		
		Bill bill =new Invoice();
		bill.generateBill();
	}

}
