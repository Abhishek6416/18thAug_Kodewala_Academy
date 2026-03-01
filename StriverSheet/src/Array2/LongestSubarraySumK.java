package Array2;

public class LongestSubarraySumK {
	
	public static void main(String[] args) {
		
		
		int []nums= {1,2,3,1,1,1,1,3,3};
		
		int k=6;
		int length=0;
		int left=0;
		int right=0;
		
		int sum=nums[0];
		
		while(right<nums.length) {
			
			while(left<=right && sum>k) {
				
				sum-=nums[left];
				left++;
			}
			
			if(sum==k) {
				length=Math.max(length, right-left+1);
			}
			right++;
			
			if(right<nums.length) {
				sum+=nums[right];
			}
			
			
		}
		System.out.println(length);
	}

}
