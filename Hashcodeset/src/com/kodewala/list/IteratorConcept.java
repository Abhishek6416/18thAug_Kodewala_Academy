package com.kodewala.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorConcept {
	
	public static void main(String[] args) {
		
		
		List<String>list=new ArrayList<>();
		
		list.add("iphone 12");
		list.add("iphone 13");
		list.add("iphone 12");
		
		list.add("iphone 15");list.add("iphone 16");
		list.add("iphone 17");
		list.add("iphone 18");
		list.add("iphone 12");
		
		
		
		Iterator<String>itr=list.iterator();
		
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
	

}
