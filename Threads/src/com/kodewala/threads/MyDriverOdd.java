package com.kodewala.threads;

public class MyDriverOdd implements Runnable {

	@Override
	public void run() {

for(int i=0;i<20;i++) {
	if(i%2!=0) {
		System.out.println("Number is odd "+i+"Executed by "+Thread.currentThread().getName());
	}
}
		
	}

}
