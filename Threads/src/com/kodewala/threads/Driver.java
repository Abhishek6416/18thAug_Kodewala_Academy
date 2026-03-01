package com.kodewala.threads;

public class Driver {
	
	public static void havingFun() {
		System.out.println("having fun is displayed");
		
		String threadName=Thread.currentThread().getName();
		System.out.println("This again havingfun is calling "+threadName+" again");
	}

}
