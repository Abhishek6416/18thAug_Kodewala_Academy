package Arrays3;

import java.util.ArrayList;

public class ArrangedPositionUnevenNo {

	public static void main(String[] args) {
		
		
		
		
		int[]nums= {1,5,-2,6,9,-3};
		
		ArrayList<Integer>pos=new ArrayList<>();
		
		ArrayList<Integer>neg=new ArrayList<>();
		
		for(int i=0;i<nums.length;i++) {
			
			if(nums[i]>0)pos.add(nums[i]);
			else neg.add(nums[i]);
		}
		
//		loop will run till becaues it will cover the entire positive and negative values
		for(int i=0;i<2;i++) {
			nums[i*2]=pos.get(i);
			nums[i*2+1]=neg.get(i);
		}
		
//		 loop will start from 2nd position of positive arraylist
//		index=4 beacuse of in nums array position will start from index-4
		
		int index=4;
		for(int i=2;i<pos.size();i++ ) {
			
			nums[index]=pos.get(i);
			index++;
		}
		
		
		for(int i=0;i<nums.length;i++) {
			System.out.println(nums[i]);
		}

	}

}
