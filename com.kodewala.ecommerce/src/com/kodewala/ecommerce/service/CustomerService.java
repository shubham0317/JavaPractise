package com.kodewala.ecommerce.service;

import java.util.List;

import com.kodewala.ecommerce.exception.CustomerAlreadyExistsException;
import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerRepository;

public class CustomerService {

	private final CustomerRepository customerRepo;
	
	
	public CustomerService(CustomerRepository customerRepo) {
		this.customerRepo = customerRepo;
	}
	
	
	public Customer registerCustomer(int id, String name, String email,String mobile, String address) {
		
		if(customerRepo.existsByEmail(email)) {
			throw new CustomerAlreadyExistsException("Customer already exists with this email: " + email);
		}
		
		if(customerRepo.existsByMobile(mobile)) {
			throw new CustomerAlreadyExistsException("Customer already exists with this PhoneNo: " + mobile);
		}
		
		Customer customer = new Customer(id, name, email, mobile, address);
		
		customerRepo.addCustomer(customer);
		customerRepo.saveCustomers();
		
		return customer;
	}
	
	public Customer getCustomerById(int customerId) {
		if(customerId <= 0) {
			throw new IllegalArgumentException("Invalid customer Id: " + customerId);
		}
		
		Customer existingCustomer = customerRepo.getCustomerById(customerId);
		
		if(existingCustomer ==  null) {
			throw new CustomerNotFoundException( "Customer not found with ID: " + customerId);
		}
	    return existingCustomer;
	}
	
	public List<Customer> getAllCustomers() {
	    return customerRepo.getAllCustomers();
	}
	
	public Customer getCustomerByEmail(String email) {
		
		if(email == null || email.trim().isEmpty()) {
			throw new  IllegalArgumentException("Email cant be empty");
		}
		
		Customer customer = customerRepo.getCustomerByEmail(email);

       if(customer ==  null) {
    	   throw new CustomerNotFoundException("No customer with email : " + email);
       }
		
		return customer;
		
	}
	
	public void updateCustomerAddress(int customerId, String address) {
		
		if(customerId <= 0) {
	        throw new IllegalArgumentException("Invalid customer ID: " + customerId);
	    }
		
		if(address == null || address.trim().isEmpty()) {
			throw new IllegalArgumentException("Address can't be blank or null");
		}
		
	    Customer customer = customerRepo.getCustomerById(customerId);
	    
	    if(customer == null) {
	    	throw new CustomerNotFoundException(
	                "Customer not found with ID: " + customerId
	            );
	    }
	    
	    customer.setAddress(address);
	    customerRepo.saveCustomers();
	}
	
	
}
