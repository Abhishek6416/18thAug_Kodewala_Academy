package com.kodewala.collection.streamapi;

import java.util.Arrays;

import java.util.List;
import java.util.stream.Collectors;

public class Driver {
	
	public static void main(String[] args) {
		
		
		
		List<Integer>inty=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		System.out.println(inty);
		

//		List<String>output= words.stream().filter(word->word.toUpperCase().length()>=5).collect(Collectors.toList());
		
		
		List<Integer>output= inty.stream().map(e->(e*10)).filter(e->e>50).collect(Collectors.toList());
		
		System.out.println("Number greater than 50 "+output);
		
	}

}
