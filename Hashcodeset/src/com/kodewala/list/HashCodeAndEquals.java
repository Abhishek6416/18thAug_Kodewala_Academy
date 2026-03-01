package com.kodewala.list;


class Employee{
	
	String name;
	
	
	public Employee(String _name) {
		this.name=_name;
	}
	
	
	@Override
	public boolean equals(Object obj) {
		
		Employee e=(Employee) obj;
		
		
		return this.name.equals(e.name);
	}
	
	@Override
	public int hashCode() {
		return this.name.hashCode();
	}
	
}




public class HashCodeAndEquals {

	public static void main(String[] args) {
		
		
		
		Employee emp1=new Employee("Academy");
		Employee emp2=new Employee("Academy");
		
		
		System.out.println(emp1.equals(emp2));
		
		System.out.println(emp1.hashCode()+" "+emp2.hashCode());
	
		
//		String s1="Kodewala";
//		String s2="Kodewala";
//		
//		System.out.println(s1.equals(s2));
//		System.out.println(s1.hashCode()+" "+s2.hashCode());

	}

}
