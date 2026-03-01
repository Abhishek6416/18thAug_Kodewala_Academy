package com.kodewala.threads.bank.app;




class CommonAccount{
	int balance=1000;
	
	
	
	
	public synchronized void creditAmount(int _amount) throws InterruptedException {
		
		int temp=balance;
		temp=temp+_amount;
		Thread.sleep(3000);
		
		
		balance=temp;
		
		
		
		
	}
	
	public synchronized void debitAmount(int _amount) throws InterruptedException {
		
		
		int temp=balance;
		temp=temp-_amount;
		Thread.sleep(3000);
		
		balance=temp;
		
	}
	
	public int getBalances() {
		return balance;
	}
	
}


class ThreadCredit3 extends Thread{
	
	CommonAccount commonaccount;
	
	public ThreadCredit3(CommonAccount _commonaccount) {
		this.commonaccount=_commonaccount;
	}
	
	@Override
	public void run() {
		
	try {
		
		for(int i=0;i<5;i++) {
			System.out.println("Before Credit "+commonaccount.getBalances());
			
			commonaccount.creditAmount(100);
			System.out.println("Balance after credit "+commonaccount.getBalances());
		}
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
	}
	
}


class ThreadDebit3 extends Thread{
	CommonAccount commonaccount;
	
	public ThreadDebit3(CommonAccount _commonaccount) {
		
		this.commonaccount=_commonaccount;
		
	}
	
	@Override
	public void run() {
		
		try {
			
			for(int i=0;i<5;i++) {
				
				System.out.println("Before Debit "+commonaccount.getBalances());
				commonaccount.debitAmount(100);
				System.out.println("AFter Debit "+commonaccount.getBalances());
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
public class BankingApps {

	public static void main(String[] args) throws InterruptedException {
		
		CommonAccount c1=new CommonAccount();
		
		ThreadCredit3 t1=new ThreadCredit3(c1);
		
		
		ThreadDebit3 t2=new ThreadDebit3(c1);
		
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("Final Balance "+c1.getBalances());
		
	}

}
