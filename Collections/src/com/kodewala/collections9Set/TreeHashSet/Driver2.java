package com.kodewala.collections9Set.TreeHashSet;

import java.util.Set;
import java.util.TreeSet;

class Employee implements Comparable<Employee> {
	
	public int compareTo(Employee e) {
		return 1;
	}
}

public class Driver2 {

	public static void main(String[] args) {
		
		Set<Employee> set = new TreeSet<>();
		
		set.add(new Employee());
		set.add(new Employee());
		set.add(new Employee());
		
		System.out.println(set.size());
	}
}
