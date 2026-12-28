package com.kodewala.ecommerce.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.kodewala.ecommerce.enums.OrderStatus;

public class Order implements Serializable{

	private static final long serialVersionUID = 1L;
	private final int orderId;
	private final int customerId;
	private final List<CartItem> items;
	private final double totalAmount;
	private OrderStatus orderStatus;
	private final LocalDateTime orderDate;

	public Order(int orderId, int customerId, List<CartItem> items, double totalAmount, OrderStatus orderStatus,
			LocalDateTime orderDate) {

		
		if(orderId <= 0) {
			throw new IllegalArgumentException("Order Id can't be negative or zero");
		}
		this.orderId = orderId;
		
		if(customerId <= 0) {
			throw new IllegalArgumentException("Customer Id can't be negative or zero");
		}
		this.customerId = customerId;
		
		if (totalAmount < 0 || Double.isNaN(totalAmount) || Double.isInfinite(totalAmount)) {
		    throw new IllegalArgumentException("Invalid order amount!");
		}
		this.totalAmount = totalAmount;
		
		
		if (items == null || items.isEmpty()) {
		    throw new IllegalArgumentException("Order items cannot be null or empty!");
		}
		
		List<CartItem> copiedItems = new ArrayList<>();
		
		for(CartItem item: items) {
			
			if (item == null) {
	            throw new IllegalArgumentException("Cart item cannot be null!");
	        }
			copiedItems.add(
					new CartItem(
							item.getProductId(),
					        item.getProductName(),
					        item.getPrice(),
					        item.getQuantity()
							)
					);
		}
		
		this.items = Collections.unmodifiableList(copiedItems);
		
		
		if (orderStatus == null) {
		    throw new IllegalArgumentException("Order status cannot be null!");
		}
		this.orderStatus = orderStatus;
		
		if (orderDate == null) {
		    throw new IllegalArgumentException("Order date cannot be null!");
		}
		this.orderDate = orderDate;
		
		
	}

	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		if(orderStatus == null) {
			throw new IllegalArgumentException("Order status cannot be null!");
		}
		this.orderStatus = orderStatus;
	}

	public int getOrderId() {
		return orderId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public List<CartItem> getItems() {
		 List<CartItem> copiedItems = new ArrayList<>();

		    for (CartItem item : items) {
		    	if (item == null) {
		            throw new IllegalArgumentException("Cart item cannot be null!");
		        }
		        copiedItems.add(new CartItem(
		            item.getProductId(),
		            item.getProductName(),
		            item.getPrice(),
		            item.getQuantity()
		        ));
		    }

		    return Collections.unmodifiableList(copiedItems);
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}
	
	
	public int hashCode() {
		return Integer.hashCode(orderId);
	}
	
	public boolean equals(Object obj) {
		
		if(obj == null) {
			return false;
		}
		
		if(obj == null || getClass() != obj.getClass()) {
			return false;
		}
		
		Order order = (Order) obj;
		return this.orderId == order.orderId;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", customerId=" + customerId + ", items=" + items + ", totalAmount="
				+ totalAmount + ", orderStatus=" + orderStatus + ", orderDate=" + orderDate + "]";
	}
	
	
	

}
