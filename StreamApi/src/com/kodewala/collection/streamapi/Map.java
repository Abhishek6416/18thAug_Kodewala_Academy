package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Map {
	
	
	public static void main(String[] args) {
		
		
		
		List<Integer>number=Arrays.asList(2,4,6,8,3,5,9);
		
		
		List<Integer>output= number.stream().map(n->n*4).collect(Collectors.toList());
		
		System.out.println(output);
	}

}
