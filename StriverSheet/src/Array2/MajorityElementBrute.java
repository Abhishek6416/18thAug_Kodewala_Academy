package Array2;

public class MajorityElementBrute {
	
	
	public static void main(String[] args) {
		
		int []nums= {2, 2, 1, 1, 1, 2, 1};	
//		int count=0;
		
		int ans=majority(nums);
			System.out.println(ans);
			
		}
	
	
	public static int majority(int[]nums) {
		
		for(int i=0;i<nums.length;i++) {
			int count=0;
			
			for(int j=0;j<nums.length;j++) {
				
				if(nums[i]==nums[j]) {
					count++;
				}
				
				if(count>(nums.length)/2)
					return nums[i];
			}
			
			
		}
		
		
		return -1;
		
		
	}

}
