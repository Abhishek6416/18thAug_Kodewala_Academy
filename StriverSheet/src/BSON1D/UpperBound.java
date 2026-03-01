package BSON1D;

public class UpperBound {

	public static void main(String[] args) {
		
		
		
		
		int []nums= {2,2,3,7,8,9};
		int  target=6;
		
		int low=0;
		int high=nums.length-1;
		int mid;
		int ans=nums.length;
		
		while(low<=high) {
			mid=(low+high)/2;
			
			
			if(nums[mid]>target) {
				ans=mid;
				high=mid-1;
				
			}else {
				low=mid+1;
			}
		}
		
		System.out.println(ans);

	}

}
