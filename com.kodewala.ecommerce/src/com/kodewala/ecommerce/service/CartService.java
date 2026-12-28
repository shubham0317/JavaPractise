package com.kodewala.ecommerce.service;

import java.util.List;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidQuantityException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Cart;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CustomerRepository;
import com.kodewala.ecommerce.repository.ProductRepository;

public class CartService {

	private final CustomerRepository customerRepo;
	private final ProductRepository productRepo;

	public CartService(CustomerRepository customerRepo, ProductRepository productRepo) {
		this.customerRepo = customerRepo;
		this.productRepo = productRepo;
	}
	
	
	public void addItemToCart(int customerId, int productId, int quantity) {

		

		if (productId <= 0) {
		    throw new IllegalArgumentException("Invalid product ID!");
		}

		if (quantity <= 0) {
		    throw new InvalidQuantityException(
		        "Quantity must be greater than zero!"
		    );
		}
	
		    
	   Customer customer = getCustomerOrThrow(customerId);
	   
	   
	   
	   Product product = productRepo.getProductById(productId);
	   
	   
	   if(product ==  null) {
		   throw new ProductNotFoundException("Product not found with Id: " + productId);
	   }
	   
	   
	   Cart cart = customer.getCart();
	   
	   List<CartItem> cartItems = cart.getItems();
	   
	   
	   int existingQuantity = 0;

	   for (CartItem existingItem : cartItems) {
	       if (existingItem.getProductId() == product.getProductId()) {
	           existingQuantity = existingItem.getQuantity();
	           break;
	       }
	   }
	   
	   if((long)existingQuantity + quantity > product.getQuantity()) {
		   throw new InsufficientStockException( "Insufficient stock for product: " + product.getProductName());
	   }
	   
	   CartItem cartItem = new CartItem(
			    product.getProductId(),
			    product.getProductName(),
			    product.getPrice(),
			    quantity
			);
	   
	   cart.addItem(cartItem);
	   customerRepo.saveCustomers();
	}
	
	
	public void removeItemFromCart(int customerId, int productId) {
 

		if (productId <= 0) {
		    throw new IllegalArgumentException("Invalid product ID!");
		}
		
		Customer customer = getCustomerOrThrow(customerId);
		
		
		  Cart cart = customer.getCart();
		  
		  cart.removeItem(productId);
		  customerRepo.saveCustomers();
		
	}
	
	public List<CartItem> viewCart(int customerId) {

		Customer customer = getCustomerOrThrow(customerId);
		
		Cart cart = customer.getCart();
		
		return cart.getItems();
	}
	
	public double calculateCartTotal(int customerId) {

		
		Customer customer = getCustomerOrThrow(customerId);
		
		Cart cart = customer.getCart();
		
		return cart.calculateTotalPrice();
		
	}
	
	public void clearCart(int customerId) {

		Customer customer = getCustomerOrThrow(customerId);
		
		Cart cart = customer.getCart();
		
		cart.clearCart();
		customerRepo.saveCustomers();
	}
	
	
	private Customer getCustomerOrThrow(int customerId) {

	    if (customerId <= 0) {
	        throw new IllegalArgumentException("Invalid customer ID!");
	    }

	    Customer customer = customerRepo.getCustomerById(customerId);

	    if (customer == null) {
	        throw new CustomerNotFoundException(
	            "Customer not found with Id: " + customerId
	        );
	    }

	    return customer;
	}
	
	
}
