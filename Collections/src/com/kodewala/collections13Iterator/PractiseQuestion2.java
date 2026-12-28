package com.kodewala.collections13Iterator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

public class PractiseQuestion2 {

	public static void main(String[] args) {
		List<String> products = new ArrayList<>();

		products.add("Laptop");
		products.add("Mobile");
		products.add("Mouse");
		products.add("Keyboard");
		products.add("Monitor");       
		
		Iterator<String> itr = products.iterator();
		
//		while(itr.hasNext()) {
//			
//			String product = itr.next();
//			System.out.println(product);
//			if(product.equals("Mouse")) {
//				itr.remove();
//			}
//		}
		
		
		//System.out.println(products);
		
		
		List<Integer> salaries = new ArrayList<>();

		salaries.add(15000);
		salaries.add(25000);
		salaries.add(12000);
		salaries.add(40000);
		salaries.add(18000);
		salaries.add(50000);
		
		
		Iterator<Integer> itr2 = salaries.iterator();
		
		
		while(itr2.hasNext()) {
			int salary = itr2.next();
			
			if(salary < 20000) {
				itr2.remove();
			}
		}
		
		//System.out.println(salaries);
		
		
		List<Integer> productIds = new ArrayList<>();

		productIds.add(101);
		productIds.add(102);
		productIds.add(103);
		productIds.add(101);
		productIds.add(104);
		productIds.add(102);
		productIds.add(105);
		
		Set<Integer> duplicateIds = new HashSet<>();
		Set<Integer> uniqueIds = new HashSet<>();
		
		Iterator<Integer> itr3 = productIds.iterator();
		
		while(itr3.hasNext()) {
			int id = itr3.next();
		    if(!uniqueIds.add(id)) {
		    	duplicateIds.add(id);
		    }
		}
		
		//System.out.println(duplicateIds);
		
		
		List<String> employees = new ArrayList<>();

		employees.add("Rahul");
		employees.add("Amit");
		employees.add("Priya");
		employees.add("Sneha");
		employees.add("Rohit");
		
		ListIterator<String> emp = employees.listIterator();
		
		while(emp.hasNext()) {
			String name = emp.next();
			
			if(name.equals("Amit")) {
				emp.add("Vikram");
			}
			
			if(name.equals("Sneha")) {
			   emp.set("Sneha Sharma");
			}
		}
		
//		while (emp.hasNext()) {
//		    System.out.println(emp.previous());
//		}
		
		while (emp.hasPrevious()) {
		    System.out.println(emp.previous());
		}
		
		System.out.println(employees);
		
		
	}
}
