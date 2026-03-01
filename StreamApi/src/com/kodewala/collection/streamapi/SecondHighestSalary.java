package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SecondHighestSalary {

	public static void main(String[] args) {
		
		
		
		List<Integer>list=Arrays.asList(2345,45679,37859,56729,89203,563729,7638,87290,53638);
		
		Optional<Integer>output=list.stream().distinct().sorted((a,b)->b.compareTo(a)).skip(1).findFirst();
		
		System.out.println(output.get());

	}

}
