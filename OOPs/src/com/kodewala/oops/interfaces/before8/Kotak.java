package com.kodewala.oops.interfaces.before8;

public class Kotak implements IBanking{

	@Override
	public void doBanking() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void stopTxn() {
		System.out.println("Kotak.stopTxn()....from child class");
	}
	

}
