package com.kodewala.oops.interfaces.before8;

public interface IBanking {
//bEFORE JAVA-8 new feauture need to be implemented by every other class 100% contractual
	
	public abstract void doBanking();
	
	public default void stopTxn() {   //THIS IS A OPTIONAL METHOD THAT IS INTRODUCED IN JAVA -8
		
//		default method got introduced because we dont want each and every class to implement each and every class to implement
//		certain method or functionalities so for that reason default came into picture
		
//		DEFAULT METHOD-->TO ACHIEVE BACKWARD COMPATABILITY-->NEW CODE WONT BREAK IF WE ADD ANY NEW FUNCTIONALITY
	
		
		System.out.println("IBanking.stopTxn()...........");
	}
}
