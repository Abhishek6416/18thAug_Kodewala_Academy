package com.kodewala.threads.bank.app;



class PrintNo{
	
	public void display() {
		System.out.println(" Thread Starting");
		for(int i=0;i<10;i++) {
			System.out.println(Thread.currentThread().getName()+" "+i);
		}
	}
}


class PrintThread1 extends Thread{
	
	PrintNo printNoRef;
	
	public PrintThread1(PrintNo ptr1) {
		this.printNoRef=ptr1;
		
	}
}

public class ThreadLockConcept2 {

	public static void main(String[] args) {
		
		
		
		PrintNo printNo=new PrintNo();
		
		PrintThread1 p1=new PrintThread1(printNo);
		p1.setName("T1");
		

		PrintThread1 p2=new PrintThread1(printNo);
		p1.setName("T2");
		

		PrintThread1 p3=new PrintThread1(printNo);
		p1.setName("T3");
		

		PrintThread1 p4=new PrintThread1(printNo);
		p1.setName("T4");
		

		PrintThread1 p5=new PrintThread1(printNo);
		p1.setName("T5");
	
	}

}
