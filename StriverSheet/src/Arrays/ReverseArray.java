package Arrays;

import java.lang.reflect.Array;

public class ReverseArray {
	
	public static void main(String[] args) {
		
		int []arr= {1,2,4,5,6,7};
		
	    int i=0;
	    int j=arr.length-1;
	    int temp;
	    
	    while(i<j) {
	    	
	    	temp=arr[i];
	    	arr[i]=arr[j];
	    	arr[j]=temp;
	    	
	    	i++;
	    	j--;
	    }
	    for(int k=0;k<arr.length;k++) {
	    	System.out.println(arr[k]);
	    }
	    
	   		
	}

}
