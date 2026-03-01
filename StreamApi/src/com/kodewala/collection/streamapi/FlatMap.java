package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {

	public static void main(String[] args) {
		
		
		List<List<Integer>>input=Arrays.asList(Arrays.asList(2,3,4,5,6,7),Arrays.asList(23,34,12,45,89,23),Arrays.asList(12,81,90,88,36));

		
		
		System.out.println(input);
		
//		flattening the map
//		
//		List<Integer>output= input.stream().flatMap(list->list.stream()).collect(Collectors.toList());
//		System.out.println(output);
		
		List<Integer>output=input.stream().flatMap(list->list.stream()).filter(n->n%2==0).map(n->n*10).collect(Collectors.toList());
		
		
		System.out.println(output);
		
		
	}

}
