package com.kodewala.threads.bank.app;


class Account{
	
	int balance=1000;   //initial Amount
	
	
//	Synchronized-->it allows only one thread will execute at a time and resources wouldn't be share further until work is done
	public synchronized void creditAmount(int _amount) {
		int temp=balance;
		temp=temp+_amount;
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		balance=temp;
	}
	
	
	
	public synchronized void debitAmount(int _amount) {
		int temp=balance;
		temp=temp-_amount;
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		balance=temp;
	}
	
	
	public int getBalance() {
		return balance;
	}
}



class Credit extends Thread{
	Account account;
	
	public Credit(Account _account) {
		this.account=_account;
		
	}
	
	 public void run() {
		 
		 
		 for(int i=0;i<5;i++) {
			 System.out.println("Before credit "+account.getBalance());
			 account.creditAmount(100);
			 
			 System.out.println("After credit "+account.getBalance());
		 }
	 }
}



class Debit extends Thread{
	Account account;
	
	public Debit(Account _account) {
		this.account=_account;
		
	}
	
	 public void run() {
		 
		 
		 for(int i=0;i<5;i++) {
			 System.out.println("Before credit "+account.getBalance());
			 account.debitAmount(100);
			 
			 System.out.println("After credit "+account.getBalance());
		 }
	 }
}


public class BankingApp {

	public static void main(String[] args) throws InterruptedException {
		
		Account acc=new Account();
		
		Credit c1=new Credit(acc);
		c1.start();
		
		
		Debit d2=new Debit(acc);
		d2.start();
		
		c1.join();
		d2.join();
		
		
		System.out.println("Final Balance after doing entire operations "+acc.getBalance());
		

	}

}
