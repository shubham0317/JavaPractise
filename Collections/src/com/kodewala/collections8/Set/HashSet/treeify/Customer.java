package com.kodewala.collections8.Set.HashSet.treeify;

public class Customer {

	String name;
	String lastName;
	String email;
	
	public Customer(String name, String lastName, String email) {
		super();
		this.name = name;
		this.lastName = lastName;
		this.email = email;
	}
	
	@Override
	public int hashCode() {
		return this.name.hashCode();
	}
	
	@Override
	public boolean equals(Object obj) {
		Customer c = (Customer) obj;
		return c.name.equals(this.name) && c.lastName.equals(this.lastName);
	}
	
	
	
	
}
