package com.kodewala.revision.oops.constructor;

public class Driver {

	public static void main(String[] args) {
		//Manager m =  new Manager("Shubham", "IT");
		
		Singleton obj1 = Singleton.getInstance();
		Singleton obj2 = Singleton.getInstance();
		Singleton obj3 = Singleton.getInstance();
		
		System.out.println(obj1 == obj2);
        System.out.println(obj2 == obj3);
		
	}
}
