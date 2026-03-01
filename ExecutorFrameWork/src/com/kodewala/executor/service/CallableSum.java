package com.kodewala.executor.service;


import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


class Addition implements Callable<Integer>{
	int a;
	int b;
	
	
	
	public Addition(int _a,int _b) {
		this.a=_a;
		this.b=_b;
		
	}
	
	public Integer call() {
		return a+b;
	}
	 
} 
public class CallableSum {
	
	
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		
		
		
		ExecutorService service=Executors.newCachedThreadPool();
		
		
		Future<Integer>result=service.submit(new Addition(5,6));
		
		System.out.println(result.get());
		
	}

}
