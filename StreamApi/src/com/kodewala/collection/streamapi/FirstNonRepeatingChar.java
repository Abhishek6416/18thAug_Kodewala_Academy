package com.kodewala.collection.streamapi;

import java.util.Optional;

public class FirstNonRepeatingChar {

	public static void main(String[] args) {
//		IMP FOR INTERVIEW IT WILL DEFINITELY COME
		
		
		String input="Hello";
		
	Optional<Character> output=	input.chars().mapToObj(c->(char)c).filter(ch->input.indexOf(ch)==input.lastIndexOf(ch)).findFirst();

	
	
	System.out.println(output.get());
	}

}
