package com.kodewala.collections8.Set.HashSet.treeify;

import java.util.HashSet;

public class Driver {

public static void main(String[] args) {
		
		String name1 ="Vaidik";
		String name2 ="Vaidik";
	//	System.out.println(name1.equals(name2)); // true
		
		Customer c1 = new Customer("Vaidik", "Namdev", "vn@kw.com");
		Customer c2 = new Customer("Ali", "Mo", "mo@kw.com");
		Customer c3 = new Customer("Shubham", "sharma", "ss@kw.com");
		Customer c4 = new Customer("Vaidik", "Namdev", "vn@kw.com");
		
		System.out.println(c1.equals(c4) +" "+c1.hashCode() +" "+c4.hashCode());
		
		// Store customers
		HashSet<Customer> customers = new HashSet<Customer>();
		customers.add(c1);
		customers.add(c2);
		customers.add(c3);
		customers.add(c4);
		System.out.println(customers.size());

	}
}
