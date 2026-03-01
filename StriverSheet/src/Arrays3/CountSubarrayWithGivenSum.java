package Arrays3;

public class CountSubarrayWithGivenSum {
	
	public static void main(String[] args) {
		
		int []nums= {1,1,1};
		
		int k=2;
		
		
		int count1=0;
		
		for(int i=0;i<nums.length;i++) {
			int sum1=0;
			for(int j=i;j<nums.length;j++) {
				
				sum1=sum1+nums[j];
				
				if(sum1==k)count1++;
				}
			
			}
		System.out.println(count1);
		
		
		}
	
		
	}


