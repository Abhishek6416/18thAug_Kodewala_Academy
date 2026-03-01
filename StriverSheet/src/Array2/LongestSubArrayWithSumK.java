package Array2;

public class LongestSubArrayWithSumK {
	
	public static void main(String[] args) {
		
		int[] nums= {1,3,4,1,1,1,1,4,5,2,1,3};
		
		int sum=3;
		
		int length=0;
		for(int i=0;i<nums.length;i++) {
			
			int s=0;
			
			
			for(int j=i;j<nums.length;j++) {
				
				s=s+nums[j];
				
				
				if(s==sum) {
					length=Math.max(length, j-i+1);
				}
				
				
			}
			
			
		}
		
		System.out.println(length);
	}

}
