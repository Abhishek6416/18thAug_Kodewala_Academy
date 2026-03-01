package com.kodewala.oops.inheritance;


class Payment{
	
	int paymentid;
	
    String accountNo;
    
    String destinyAccNo;
    
	
	public Payment(int paymentid,String accountNo,String destinyAccNo) {
		
		this.paymentid=paymentid;
		this.accountNo=accountNo;
		this.destinyAccNo=destinyAccNo;
		
		System.out.println(">> Initiating Base Payment Logic...");
	}
	

	public void transaction() {
		System.out.println("Payment started------------------");
		System.out.println("Payment id is "+this.paymentid);
		System.out.println("Account no is "+this.accountNo);
		System.out.println("Destiny Acc nO is "+this.accountNo);
	}
	
}



class CreditCard extends Payment{
	
	
	public CreditCard(int paymentid,String accountNo,String destinyAccNo)
	{
		super(paymentid,accountNo,destinyAccNo);
		System.out.println("CreditCard mode started");


		
	}
}



public class BankModel {
	
	public static void main(String[] args) {
		
		
		CreditCard c1=new CreditCard(10001, "12b78", "1278");
		c1.transaction();
		
		
	}

}
