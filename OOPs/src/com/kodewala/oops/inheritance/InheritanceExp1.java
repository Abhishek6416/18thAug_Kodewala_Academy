package com.kodewala.oops.inheritance;




class Account{
	
	public void getInterestRate() {
		
		System.out.println("this is parent obj");
	}
	
}


class CurrentAccount extends Account{
	
	
	public void getInterestRate() {
		System.out.println("this is student obj");
	}
	
}
public class InheritanceExp1 {
	
	public static void main(String[] args) {
		
		CurrentAccount currentAccount=new CurrentAccount();
		currentAccount.getInterestRate();
	}

}
