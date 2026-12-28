package com.kodewala.ecommerce.model;

import java.io.Serializable;

public class Customer implements Serializable{

	
	
	private static final long serialVersionUID = 1L;
	private final int customerId;
	private String name;
	private String email;
	private String mobile;
	private String address;
	private final Cart cart;
	
	
	
	public Customer(int customerId, String name, String email, String mobile, String address) {
		
		if (customerId <= 0) {
		    throw new IllegalArgumentException("Invalid customer ID");
		}
		this.customerId = customerId;
		setName(name);
		setEmail(email);
		setMobile(mobile);
		setAddress(address);
		this.cart = new Cart();
	}
	
	
	public String getName() {
		return name;
	}
	
	
	public void setName(String name) {
		if(name == null || name.trim().isEmpty())  {
			throw new IllegalArgumentException("Enter a valid Customer Name");
		}
		this.name = name.trim();
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		 if (email == null || email.trim().isEmpty()) {
		        throw new IllegalArgumentException("Email cannot be empty!");
		    }

		    if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
		        throw new IllegalArgumentException("Invalid email format!");
		    }

		    this.email = email.trim();
	}
	
	
	public String getMobile() {
		return mobile;
	}
	
	
	public void setMobile(String mobile) {
		if (mobile == null || !mobile.matches("[0-9]{10}")) {
	        throw new IllegalArgumentException("Mobile number must contain exactly 10 digits!");
	    }

	    this.mobile = mobile;
	}
	
	
	public String getAddress() {
		return address;
	}
	
	
	public void setAddress(String address) {
	    if (address == null || address.trim().isEmpty()) {
	        throw new IllegalArgumentException("Address cannot be empty!");
	    }

	    this.address = address.trim();

	}
	
	
	public int getCustomerId() {
		return customerId;
	}
	
	public Cart getCart() {
		return cart;
	}


	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", name=" + name + ", email=" + email + ", mobile=" + mobile
				+ ", address=" + address + "]";
	}

	 
	@Override
	public boolean equals(Object obj) {
		
		if(this == obj) {
			return true;
		}
		
		if(obj == null || getClass() != obj.getClass()) {
			return false;
		}
		
		Customer customer = (Customer)obj;
		return this.customerId == customer.getCustomerId();
	}
	
	@Override
	public int hashCode() {
		return Integer.hashCode(customerId);
	}
}
