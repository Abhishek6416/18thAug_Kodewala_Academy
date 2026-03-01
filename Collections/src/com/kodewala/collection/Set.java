package com.kodewala.collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class Set {
	
	
	public static void main(String[] args) {
		
//		String s1="";
		HashSet<String> set=new HashSet<>();
		
		
		set.add("Ahemdabad");
		set.add("bali");
		set.add("bhubneswar");
		
		
		Iterator<String>iterator= set.iterator();
		
		
		HashSet<String>output=new HashSet<>();
		
		while(iterator.hasNext()) {
			String city=(String)iterator.next();
			
			if(city.startsWith("B")) {
				output.add(city.toUpperCase());
			}
		}
		
		
		System.out.println("using iterator manually "+output);
		
//		System.out.println(set);
//		
//		
//		for(String s:set) {
//			if(s.startsWith("B")) {
//				 s1=s.toUpperCase();
//			}
//			
//		}
//		System.out.println(s1);
		
		
		
//		using Stream Api
//		                           converting collection to stream and then applying the operations
		List<String> streamoutput=set.stream().filter(w->w.startsWith("B")).map(w->w.toUpperCase()).collect(Collectors.toList());
		System.out.println(streamoutput);
	}

}
