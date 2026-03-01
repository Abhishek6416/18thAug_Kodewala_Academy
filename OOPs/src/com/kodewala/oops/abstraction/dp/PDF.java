package com.kodewala.oops.abstraction.dp;

public class PDF implements IMessage,IMedia{

	@Override
	public void display() {
		
		
	}

	@Override
	public void print() {
	
		IMessage.super.print();  //HOW TO SOLVE WHICH METHOD TO CALL IF THERE ARE TWO INTERFACE IN THAT CASE WE WILL USE 
//		SUPER THAT IS NAME OF INTERFACE.SUPER AND ALL THIS THAT
	}

	
	
	
}
