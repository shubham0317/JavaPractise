package com.kodewala.ecommerce.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.exception.OrderAlreadyExistsException;
import com.kodewala.ecommerce.model.Order;

public class OrderRepository {

	
	private final Map<Integer, Order> orders = new HashMap<>();
	
	public void addOrder(Order order) {
		
		if(order == null) {
			throw new IllegalArgumentException("Order cannot be null! ");
		}
		
		if(orders.containsKey(order.getOrderId())){
			throw new  OrderAlreadyExistsException("Order already exists");
		}
		
		orders.put(order.getOrderId(), order);
	}
	
	public Order getOrderById(int orderId) {
		
		if(orderId <= 0) {
			throw new IllegalArgumentException("Invalid order ID!");
		}
		
		return orders.get(orderId);
		
	}
	
	public List<Order> getOrdersByCustomerId(int customerId) {
		
		
		if(customerId <= 0) {
			throw new IllegalArgumentException("Invalid Customer Id");
		}
		
		
		List<Order> ordersPlaced = new ArrayList<>();
		
		for(Order existingOrder: orders.values()) {
			if(existingOrder.getCustomerId() == customerId) {
				ordersPlaced.add(existingOrder);
			}
		}
		return Collections.unmodifiableList(ordersPlaced);
	}
	
	public List<Order> getAllOrders() {
		return Collections.unmodifiableList(new ArrayList<>(orders.values()));
	}
	
	
	
	
	
	
	
	
}
