package Strings;

import java.util.HashMap;
import java.util.Map;

public class IsomorphicString {
	
	
	public static void main(String[] args) {
		
		String s="egg";
		
		String t="add";

		
		if(s.length()!=t.length()) {
			System.out.print("False");
		}
		
		
		Map<Character,Character>mp=new HashMap<>();
		
		for(int i=0;i<s.length();i++) {
			
			char original=s.charAt(i);
			char replacement=t.charAt(i);
			
			
			if(!mp.containsKey(original)) {
				if(!mp.containsValue(replacement)) {
					mp.put(original, replacement);
				}else {
					System.out.println("Not Isomorphic");
				}
				
			}else {
				
				char mapCharacter=mp.get(original);
				
				if(mapCharacter!=replacement) {
					System.out.println("False");
				}
			}
			
		}
		System.out.print("Isomorphic true");
		
		
	}
	
		
	

}
