package com.kodewala.revision.oops.constructor;

public class Employee {

	String name;
	
	Employee(String name){
		this.name = name;
		System.out.println(name + " is an Employee");
	}
	
}

class Manager extends Employee {
	
	String department;
	
	Manager(String name, String department) {
		super(name);
		this.department = department;
		System.out.println(name + " is a Manager of " + department);
	}
	
	
}