package BSON1D;

import java.util.ArrayList;

public class FirstandLastOccurenceOfTarge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer>arr=new ArrayList<>();
		int[]nums = {5, 7, 7, 8, 8, 10};
		int target=8;
				
		
		for(int i=0;i<nums.length;i++ ) {
			
			if(nums[i]==target) {
				arr.add(i);
			
			}
		}
		
		System.out.println(arr);
		
			}

}
