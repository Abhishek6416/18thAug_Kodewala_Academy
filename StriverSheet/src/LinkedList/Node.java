package LinkedList;


public class Node {
	
	

	int data;
	Node next;
	
	
	Node(int data1,Node next1){
		this.data=data1;
		this.next=next1;
		
	}
	
	Node(int data1){
		this.data=data1;
		
	}
	 
	private static Node Convert2Sll(int []arr) {
		
		
		Node head=new Node(arr[0]);
		
		Node mover=head;
		
		for(int i=1;i<arr.length;i++) {
			Node temp=new Node(arr[i]);
			
			mover.next=temp;
			mover=temp;
		}
		
		
		return head;
	}
	
	
	private static int Lengthofll(Node head) {
		
		
		Node temp=head;
		int count=0;
		while(temp!=null) {
			temp=temp.next;
			count++;
			
		}
		
		
     return count;		
	}
	
	
	private static int Searchofval(Node head,int val) {
		Node temp=head;
		
		while(temp!=null) {
			if(temp.data==val) {
				return 1;
			}
			temp=temp.next;
		}
		
		return 0;
	}
	

	public static void main(String[] args) {
		
		int[]arr= {2,4,1,8,5,9};
		
//		Node y=new Node(arr[3]);
//		System.out.println(y.data);
		
		Node head=Convert2Sll(arr);
//		
//		System.out.println(head.data);
		
//		Traversing in a linkedlist
		
//		Node temp=head;
//		
//		while(temp!=null) {
//			
//			System.out.println(temp.data);
//			temp= temp.next;
//		}
		
//		System.out.println("Size of Linkedlist"+Lengthofll(head));
		int value=Searchofval(head,9);
//		System.out.println("Vlue of"+Searchofval(head,9));
		
		System.out.println(value);
	}

}
