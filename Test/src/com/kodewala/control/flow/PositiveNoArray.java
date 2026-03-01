package com.kodewala.control.flow;

public class PositiveNoArray {
	
	public static void main(String[] args) {
		
		
		String [] products= {"apple","lg","x","d"};
		for(int i=0;i<products.length;i++) {
			
			if(products[i].length()<=1) {
				
				System.out.println("Junk Product !!!!!!!");
				break;
			}
			else {
				System.out.println("Product is "+ products[i]);
			}
			
			
			
			
		}
	}

}
