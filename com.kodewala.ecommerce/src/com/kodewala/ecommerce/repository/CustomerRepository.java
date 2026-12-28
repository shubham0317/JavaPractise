package com.kodewala.ecommerce.repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.exception.CustomerAlreadyExistsException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.util.SerializationUtil;

public class CustomerRepository {
	
	 private static final String FILE_PATH = "data/customers.dat";

	private final Map<Integer,Customer> customers =  new HashMap<>();
	
	public void addCustomer(Customer customer) {
		
		if(customer ==  null) {
			throw new IllegalArgumentException("Customer can't be null");
		}
		
		if(customers.containsKey(customer.getCustomerId())) {
			throw new CustomerAlreadyExistsException("Customer already exists with id: " + customer.getCustomerId());
		}
		
		customers.put(customer.getCustomerId(), customer);
	}
	
	public Customer getCustomerById(int customerId) {
		if(customerId <= 0) {
	        throw new IllegalArgumentException("Invalid customer ID: " + customerId);
	    }
		return customers.get(customerId);
	}
	
	
	public List<Customer> getAllCustomers(){
		return new ArrayList<>(customers.values());
	}
	
	
	public Customer getCustomerByEmail(String email) {
		
		if(email == null || email.trim().isEmpty()) {
		    throw new IllegalArgumentException("Email can't be empty");
		}
		
		for(Customer customer : customers.values()) {
			if(customer.getEmail().equalsIgnoreCase(email.trim())) {
				return customer;
			}
		}
		
		return null;
		
	}
	
	public boolean existsByEmail(String email) {
		
		
		if(email ==  null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email can't be blank or null! ");
		}
		
		for(Customer customer : customers.values()) {
			if(customer.getEmail().equalsIgnoreCase(email.trim())) {
				return true;
			}
		}
		return false;
	}
	
	
    public boolean existsByMobile(String mobile) {
    	
    	if(mobile ==  null || mobile.trim().isEmpty()) {
			throw new IllegalArgumentException("Email can't be blank or null! ");
		}
		
		for(Customer customer : customers.values()) {
			if(customer.getMobile().equalsIgnoreCase(mobile.trim())) {
				return true;
			}
		}
		return false;
	}
    
    public void saveCustomers() {
        try {
            File directory = new File("data");

            if (!directory.exists()) {
                directory.mkdirs();
            }

            SerializationUtil.saveObject(customers, FILE_PATH);

        } catch (IOException e) {
            throw new RuntimeException("Unable to save customers!", e);
        }
    }
    
    @SuppressWarnings("unchecked")
    public void loadCustomers() {

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return;
        }

        try {
            Map<Integer, Customer> savedCustomers =
                    (Map<Integer, Customer>) SerializationUtil.readObject(FILE_PATH);

            if (savedCustomers == null) {
                throw new IOException("Saved customer data is empty!");
            }

            customers.clear();
            customers.putAll(savedCustomers);

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Unable to load customers!", e);
        }
    }
	
	
	
}
