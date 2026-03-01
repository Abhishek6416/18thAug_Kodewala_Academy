package Arrays3;

public class SubArrayWithLargestSumBrute {
	
	
	public static void main(String[] args) {
		
		int []nums= {-1,-2,-3,4,-1,-2,1,5,-3};
		
//		TIME COMPLEXITY=O(N^2)
		
		int max=Integer.MIN_VALUE;
		for(int i=0;i<nums.length;i++) {
			
			int sum=0;
			for(int j=i;j<nums.length;j++) {
				
				sum+=nums[j];
				max=Math.max(max, sum);
			}
			
		}
		
		System.out.println(max);
	}

}
