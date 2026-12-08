package com.kodewala.collections8.Set.HashSet.treeify.day1;

import java.util.HashSet;

public class Driver {


	
	   public static void main(String[] args) {
			
			
			
			Customer c1 = new Customer("Vaidik", "Namdev", "vn@kw.com");
			Customer c2 = new Customer("Ali", "Mo", "mo@kw.com");
			Customer c3 = new Customer("Shubham", "sharma", "ss@kw.com");
			Customer c4 = new Customer("Vaidik", "Namdev", "vn@kw.com");
			Customer c5 = new Customer("Vaidik", "Namdev", "vn@kw.com");
			Customer c6 = new Customer("Ali", "Mo", "mo@kw.com");
			Customer c7 = new Customer("Shubham", "sharma", "ss@kw.com");
			Customer c8 = new Customer("Vaidik", "Namdev", "vn@kw.com");
			Customer c9 = new Customer("Vaidik", "Namdev", "vn@kw.com");
			
			// Store customers
			HashSet<Customer> customers = new HashSet<Customer>(64);
			customers.add(c1);
			customers.add(c2);
			customers.add(c3);
			customers.add(c4);
			customers.add(c5);
			customers.add(c6);
			customers.add(c7);
			customers.add(c8);
			customers.add(c9);
			System.out.println(customers.size());

	   }
}
