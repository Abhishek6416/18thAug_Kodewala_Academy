package com.kodewala.control.flow;

public class LengthWithA {

	public static void main(String[] args) {


		
		String []arr= {"Samsung","Apple","Mac","AppleIphone","Orange"};
		
		for(int i=0;i<arr.length;i++){
			if(!arr[i].startsWith("A")) {
//				System.out.println("Letter starting with length is "+ arr[i].length());
				continue;
			}else {
				System.out.println("Letter starting with A is  "+arr[i]+ " !! Length is Electronic item is !!!"+arr[i].length());
				
			}
		
			
		}
		
		
	}

}
