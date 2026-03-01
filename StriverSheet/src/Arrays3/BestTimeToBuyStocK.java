package Arrays3;

public class BestTimeToBuyStocK {

	public static void main(String[] args) {
	
		
		
		int[]nums= {3,5,1,7,4,9,3};
		int value=0;
		int max=0;
		
	     for(int i=0;i<nums.length;i++) {
	    	 
	    	 for(int j=i+1;j<nums.length;j++) {
	    		 
	    		 
	    		 if(nums[j]>nums[i]) {
	    			 
	    			 
	    			value=nums[j]-nums[i];
	    			
	    			max=Math.max(max, value);
	    			 
	    		 }
	    	 }
	    	 
	    	 
	     }
	     System.out.println(max);

	}

}
