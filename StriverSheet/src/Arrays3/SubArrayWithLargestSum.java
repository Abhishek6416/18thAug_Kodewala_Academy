package Arrays3;

public class SubArrayWithLargestSum {
	
	public static void main(String[] args) {
		
		
		int []nums= {-1,-2,-3,4,-1,-2,1,5,-3};
		
		int max=Integer.MIN_VALUE;
		int sum=0;
		
		for(int i=0;i<nums.length;i++) {
			
			sum=sum+nums[i];
			
			
			if(sum>max)
				max=sum;
			
			if(sum<0)
				sum=0;
			
			
//			max=Math.max(max, sum);
		}
		
		System.out.println(max);
		
		
		
	}

}
