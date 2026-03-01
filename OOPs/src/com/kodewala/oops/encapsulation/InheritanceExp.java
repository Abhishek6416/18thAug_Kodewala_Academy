package com.kodewala.oops.encapsulation;




class Account{
	
	private String accType="Dummy";
	String custType="HNI";
	
	public int checkBalance() {
		System.out.println("Account.getBalance()");
		return 200;
	}
	
	
	
	
}


class SavingsAccount extends Account{
	
}
public class InheritanceExp {

	
	
	public static void main(String[] args) {
		
		
		SavingsAccount savingAccount=new SavingsAccount();
		
		System.out.println(savingAccount.custType);
		System.out.println(savingAccount.checkBalance());
		
	}
}
