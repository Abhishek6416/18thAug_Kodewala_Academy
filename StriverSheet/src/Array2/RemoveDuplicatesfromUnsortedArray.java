package Array2;
import java.util.*;

public class RemoveDuplicatesfromUnsortedArray {
	
	public static void main(String[] args) {
		
		Map<Integer,Integer>mp=new HashMap<>();
		
		int[] nums = {4, 5, 9, 4, 9, 1, 5, 2};
		
		for(int i=0;i<nums.length;i++) {
			
			if(mp.containsKey(nums[i])) {
				
				mp.put(nums[i], mp.get(nums[i])+1);
			}
			else {
				mp.put(nums[i], 1);
			}
		}
		
//		System.out.println(mp);
		System.out.println(mp.keySet());
//		System.out.println(mp.values());


        
	}

}
