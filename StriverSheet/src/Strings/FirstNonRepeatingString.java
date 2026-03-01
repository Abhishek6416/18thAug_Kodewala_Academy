package Strings;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingString {

	
	public static void main(String[] args) {
		
		
		String str="AABBCCDDDEFFF";
//		Character ch;
		
		
		Map<Character,Integer>mp=new HashMap<>();
		
		for(int i=0;i<str.length();i++) {
		Character	ch=str.charAt(i);
			
			if(mp.containsKey(ch)) {
				mp.put(ch, mp.get(ch)+1);
			}
			
			else {
				mp.put(ch, 1);
			}
			
		}
		
		for(int i=0;i<str.length();i++) {
			Character ch=str.charAt(i);
			
			if(mp.get(ch)==1) {
				System.out.print(ch);
				break;
			}
		}
		
		
		
	}
}
