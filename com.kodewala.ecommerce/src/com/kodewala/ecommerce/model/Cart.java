package com.kodewala.ecommerce.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.exception.CartItemNotFoundException;

public class Cart implements Serializable{

	private static final long serialVersionUID = 1L;
	private final Map<Integer, CartItem> cartItems = new LinkedHashMap<>();
	
	public void addItem(CartItem cartItem) {
		
		if(cartItem == null) {
			throw new IllegalArgumentException("CartItem can't be null!");
		}
		
		int productId = cartItem.getProductId();
		
		if(cartItems.containsKey(productId)) {
			 CartItem existingItem = cartItems.get(productId);

	            existingItem.setQuantity(
	                existingItem.getQuantity() + cartItem.getQuantity()
	            );
			
		} else {
			cartItems.put(cartItem.getProductId(), cartItem);
		}
		
	}
	
	public void removeItem(int productId) {
		if(productId <= 0) {
			throw new IllegalArgumentException("ProductId can;t be negative or zero");
		}
		
		CartItem removedItem = cartItems.remove(productId);

	    if (removedItem == null) {
	        throw new CartItemNotFoundException(
	            "Cart item not found with product ID: " + productId
	        );
	    }
		
	}
	
	
	public List<CartItem> getItems(){
		return new ArrayList<>(cartItems.values());
	}
	
	public double calculateTotalPrice() {
		
		double totalPrice = 0;
		
		for(CartItem cartItem: cartItems.values()) {
			totalPrice += cartItem.getTotalPrice();
		}
		
		return totalPrice;
	}
	
	public void clearCart() {
		cartItems.clear();
	}
	
}
