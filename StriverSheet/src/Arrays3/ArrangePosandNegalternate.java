package Arrays3;
import java.util.*;

public class ArrangePosandNegalternate {

	public static void main(String[] args) {
	
		
		int []nums= {2,3,-2,-5,4,-4};
		
		ArrayList<Integer>pos=new ArrayList<>();
		ArrayList<Integer>neg=new ArrayList<>();
		
		
		for(int i=0;i<nums.length;i++) {
			
			if(nums[i]>0)pos.add(nums[i]);
			
			else neg.add(nums[i]);
			
		}
		
		
//		only nums.length/2 will fill the entire array as by multiplying every array is
//		occupied by its position
		
		for(int i=0;i<nums.length/2;i++) {
			
			nums[2*i]=pos.get(i);
			
			nums[2*i+1]=neg.get(i);
		}
		
		
		for(int i=0;i<nums.length;i++) {
			System.out.println(nums[i]);
		}
		

	}

}
