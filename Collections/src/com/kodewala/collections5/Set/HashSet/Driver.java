package com.kodewala.collections5.Set.HashSet;




class Employee {
	
	
	@Override
	public int  hashCode() {
		return 1;
	}
}

public class Driver {

	public static void main(String[] args) {
		
		
		String s1 = "Kodewala";
		String s2 = "Kodewala";
		
		int hash1 = s1.hashCode();
		int hash2 = s2.hashCode();
		
		System.out.println(hash1);
		System.out.println(hash1);
		
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		
		int hash3 = e1.hashCode();
		int hash4 = e2.hashCode();
		
		System.out.println(hash3);
		System.out.println(hash4);
		
		
		
	}
}
