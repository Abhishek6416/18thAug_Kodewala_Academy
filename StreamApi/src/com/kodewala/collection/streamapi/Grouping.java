package com.kodewala.collection.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Grouping {

	public static void main(String[] args) {
		
		
		
		
List<String>inputList=Arrays.asList("i","am","going","to","blr","Mumbai","delhi","asn","to","go","forth");
		
//	 here we have used map because we are storing the value in key value pair so map is used to store in  Map<k,v>

              Map<Object, List<String>> output = inputList.stream().collect(Collectors.groupingBy(w->w.length()));


                  
                  System.out.println(output);

	}

}
