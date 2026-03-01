package com.kodewala.list;

import java.util.HashSet;
import java.util.Iterator;

public class HashingCodeConcept {
	
	
	public static void main(String[] args) {
		
		HashSet<String>h1=new HashSet<>();
		
		
		h1.add("Laptop");
		h1.add("Mobile");
		h1.add("Mac");
		h1.add("Laptop");
		h1.add("Iphone");
		h1.add(null);
		h1.add(null);
		
		System.out.println("Laptop".hashCode());
		System.out.println("Laptop".hashCode());
		
//		int hash=hash("Laptop".hashCode());
		
		Iterator<String>itr=h1.iterator();
		
//		Has Next act on true and false
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
	}

}
