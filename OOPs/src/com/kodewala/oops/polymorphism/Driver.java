package com.kodewala.oops.polymorphism;



class NetBanking{
	
}



class HDFCNetBanking extends NetBanking{
	
}
public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
	NetBanking nb1=new HDFCNetBanking();
	
	
	
	HDFCNetBanking nb2=(HDFCNetBanking)new NetBanking();  //here we are down casting it
		
	}

}
