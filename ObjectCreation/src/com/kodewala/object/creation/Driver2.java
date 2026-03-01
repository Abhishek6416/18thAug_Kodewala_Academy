package com.kodewala.object.creation;



class Account1{
	
	int balance;
	int accountNo;
	String address;
	String name;
	
	
	public Account1(int _balance,int _accountNo,String _address) {
		this.balance=_balance;
		this.accountNo=_accountNo;
		this.address=_address;
		
	}
	
	public Account1(String _name) {
		
		this.name=_name;
		
	}
	
	
	
}
public class Driver2 {

	public static void main(String[] args) {
		
		Account1 a1=new Account1(1200,4567,"BTMLayout");
		Account1 a3=new Account1("abk");
		System.out.println(a1.balance+" "+a1.address);
		System.out.println(a3.name);
		
		Account1 a2=new Account1(5000,7867,"WhiteField");
		System.out.println(a2.balance+" "+a2.address);

	}

}
