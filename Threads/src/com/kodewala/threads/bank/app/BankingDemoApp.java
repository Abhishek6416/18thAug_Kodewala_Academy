package com.kodewala.threads.bank.app;




class DemoAccount {
	
	int balance=2000;
	
	public synchronized void credit(int _amount) {
		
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
	
	public synchronized void debit(int _amount) {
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
	
	
	public int displayBalance() {
		return balance;
	}
}


class ThreadCredit extends Thread{
	
	DemoAccount account;
	
	public ThreadCredit(DemoAccount _amount) {
		this.account=_amount;		
	}
	
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Account before Credit "+account.displayBalance());
			account.credit(100);
			System.out.println("Account After Credit "+account.displayBalance());
			
		}
	}
	
	
	
}




class ThreadDebit extends Thread{
	
	DemoAccount account;
	
	public ThreadDebit(DemoAccount _amount) {
		this.account=_amount;		
	}
	
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Account before Credit "+account.displayBalance());
			account.debit(100);
			System.out.println("Account After Credit "+account.displayBalance());
			
		}
	}
	
	
	
}
public class BankingDemoApp {

	public static void main(String[] args) throws InterruptedException {
		
		DemoAccount account=new DemoAccount();
		
		
		ThreadCredit t1=new ThreadCredit(account);
		t1.start();
		
		
		ThreadDebit t2=new ThreadDebit(account);
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("Final balance "+account.displayBalance());
		

	}

}
