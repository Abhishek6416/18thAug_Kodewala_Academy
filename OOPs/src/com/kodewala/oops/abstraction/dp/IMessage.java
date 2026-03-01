package com.kodewala.oops.abstraction.dp;

public interface IMessage {
	
	
	void display();
	
	default void print() {
		
		System.out.println("IMessage.print()");
		
	}

}

