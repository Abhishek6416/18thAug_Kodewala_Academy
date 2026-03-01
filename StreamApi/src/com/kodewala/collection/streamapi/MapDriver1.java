package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDriver1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		List<Integer>numbers=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		
		List<Integer>output= numbers.stream().filter(n->n%2==0 && n>5).map(n->n*4).collect(Collectors.toList());
		
		
		System.out.println("Even no greater than 5 and multiply each by 4 "+output);
	}

}
