package com.kodewala.oops.abstraction.dp;

public interface IMedia {
	
	void display();
	
	default void print() {
		
		System.out.println("IMedia.print()");
		
	}

}
