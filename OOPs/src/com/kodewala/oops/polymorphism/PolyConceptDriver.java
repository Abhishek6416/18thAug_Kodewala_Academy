package com.kodewala.oops.polymorphism;


class CoreBanking{
	
	
	public void doFundTransfer() {
		System.out.println("CoreBanking.doFundTransfer().................CORE BANKING");
	}
	
}



class UPI extends CoreBanking{
	
	@Override
	public void doFundTransfer() {
		
		System.out.println("UPI.doFundTransfer()......CC PAYMENT");
	}
	
}


class CreditCard extends CoreBanking{
	
	@Override
	public void doFundTransfer() {
		
		
		System.out.println("CreditCard.doFundTransfer()......UPI PAYMENT");
	}
	
}

public class PolyConceptDriver {

	

}
