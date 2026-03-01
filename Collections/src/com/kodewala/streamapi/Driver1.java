package com.kodewala.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		List<String>words=Arrays.asList("bangalore","mumbai","delhi","asn");
		
		List<String>output= words.stream().filter(word->word.toUpperCase().length()>=5).collect(Collectors.toList());
		
		System.out.println(output);
	}

	
	
}
