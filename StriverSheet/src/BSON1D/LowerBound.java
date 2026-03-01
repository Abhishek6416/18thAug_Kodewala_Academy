package BSON1D;

public class LowerBound {

	public static void main(String[] args) {
			
		
		int[]nums= {1,1,2,3};
		int target=2;
		
		
		int low=0;
		int high=nums.length-1;
		int ans=nums.length;
		int mid;
		
		
		while(low<=high) {
			mid=(low+high)/2;
			
			if(nums[mid]>=target) {
				ans=mid;
				high=mid-1;
				
			}else {
				low=mid+1;
			}
		}
		
		System.out.println(ans);
		

	}

}
