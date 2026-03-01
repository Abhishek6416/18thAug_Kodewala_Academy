package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MergeTwoList {

	public static void main(String[] args) {
		
		
List<String>inputList1=Arrays.asList("Hello","I","am");


List<String>inputList2=Arrays.asList("from","Kolkata");


List<String>mergedList=Stream.concat(inputList1.stream(), inputList2.stream()).collect(Collectors.toList());


//List<String>mergedList= Stream.concat(inputList1.stream(), inputList2.stream()).forEach(w ->System.out.println(w));
System.out.println(mergedList);
	}

}
