package com.kodewala.collections10.comparableClass;

import java.util.Set;
import java.util.TreeSet;

public class Driver2 {

	public static void main(String[] args) {
		
		Employee e1 = new Employee("E101","Shubham", "Chandrakar");
		Employee e2 = new Employee("E102","Vikas", "Pandey");
		Employee e3 = new Employee("E103","Pratik", "Sahu");
		Employee e4 = new Employee("E104","Amitesh", "Pandey");
		Employee e5 = new Employee("E105","Utkarsh", "Dubey");
		Employee e6 = new Employee("E106","Shubham", "Sahu");
		
		
		Set<Employee> emp = new TreeSet<Employee>();
		emp.add(e1);
		emp.add(e2);
		emp.add(e3);
		emp.add(e4);
		emp.add(e5);
		emp.add(e6);
		emp.remove(e1);
		System.out.println(emp.isEmpty());
		System.out.println(emp.contains(e2));
		//System.out.println(emp);
		
		for(Employee e: emp) {
			System.out.println(e);
		}
		
	}
}
