package com.kodewala.inti.creation;

public class Order {
	
	
	static int orderCounter=0;
	 String orderNumber;
	 String order;
	
	{
		Order.orderCounter=Order.orderCounter+1;
		orderNumber=String.format("ORD%03d", orderCounter);
	}
	
	
	public Order(String _order) {
		
		this.order=_order;
		
		System.out.println(orderNumber+" "+order);
		
	}
	public static void main(String[] args) {
		
		
		Order o1=new Order("laptop");
		Order o2=new Order("mobile");
		Order o3=new Order("android");
		Order o4=new Order("tab");
		
		
		
		
		
	}

}
