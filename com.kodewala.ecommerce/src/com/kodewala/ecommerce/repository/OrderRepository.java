package com.kodewala.ecommerce.repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kodewala.ecommerce.exception.OrderAlreadyExistsException;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.util.SerializationUtil;

public class OrderRepository {

	private static final String FILE_PATH = "data/orders.dat";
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
	
	
	public void saveOrders() {
	    try {
	        File directory = new File("data");

	        if (!directory.exists()) {
	            directory.mkdirs();
	        }

	        SerializationUtil.saveObject(orders, FILE_PATH);

	    } catch (IOException e) {
	        throw new RuntimeException("Unable to save orders!", e);
	    }
	}
	
	
	@SuppressWarnings("unchecked")
	public void loadOrders() {

	    File file = new File(FILE_PATH);

	    if (!file.exists()) {
	        return;
	    }

	    try {
	        Map<Integer, Order> savedOrders =
	                (Map<Integer, Order>) SerializationUtil.readObject(FILE_PATH);

	        if (savedOrders == null) {
	            throw new IOException("Saved order data is empty!");
	        }

	        orders.clear();
	        orders.putAll(savedOrders);

	    } catch (IOException | ClassNotFoundException e) {
	        throw new RuntimeException("Unable to load orders!", e);
	    }
	}
	
	public int getNextOrderId() {

	    int maxOrderId = 1000;

	    for (Order order : orders.values()) {
	        if (order.getOrderId() > maxOrderId) {
	            maxOrderId = order.getOrderId();
	        }
	    }

	    return maxOrderId + 1;
	}
	
	
	
	
	
}
