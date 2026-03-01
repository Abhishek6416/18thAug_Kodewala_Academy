package Arrays3;

import java.util.ArrayList;

public class LeadersInAnArray {
	
	
	public static void main(String[] args) {
		
		int[]nums= {1,2,5,3,1,2};
		
	   ArrayList<Integer>ans=new ArrayList<>();
	   
	   int max=nums[nums.length-1];
	   ans.add(nums[nums.length-1]);

	   
	   for(int i=nums.length-2;i>=0;i--) {
		   
		   if(nums[i]>max) {
			   
			   ans.add(nums[i]);
			   max=nums[i];
		   }
	   }
	   
	   System.out.println(ans);
	   
	   System.out.println(ans.reversed());
	   
	  	}

}
