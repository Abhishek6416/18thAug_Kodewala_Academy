package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UniqueElements {

	public static void main(String[] args) {
		
		
		List<Integer>number=Arrays.asList(4,45,65,3,3,5,5,2,2,3,4,4,5,5,6,3);
		
		System.out.println(number);
		
		List<Integer>output=number.stream().distinct().collect(Collectors.toList());
		
		System.out.println(output);
				

	}

}
