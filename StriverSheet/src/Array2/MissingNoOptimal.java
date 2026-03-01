package Array2;

public class MissingNoOptimal {

	
	
	public static void main(String[] args) {
		
//		int []arr= {0, 2, 3, 1, 4};
		
		int []arr= {1,2,4,5};
		
		int N=arr.length;
		System.out.println(N);
		
		int sum=(N*(N+1))/2;
		int S2=0;
		
		
		for(int i=0;i<N-1;i++) {
			S2=S2+arr[i];
		}
		
		int result=sum-S2;
		
		System.out.println(result);
	}
}
