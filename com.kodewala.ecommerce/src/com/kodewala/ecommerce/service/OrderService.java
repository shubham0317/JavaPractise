package com.kodewala.ecommerce.service;

import java.time.LocalDateTime;
import java.util.List;

import com.kodewala.ecommerce.enums.OrderStatus;
import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidOrderException;
import com.kodewala.ecommerce.exception.OrderNotFoundException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Cart;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.CustomerRepository;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.repository.ProductRepository;

public class OrderService {

	private final CustomerRepository customerRepo;
	private final ProductRepository productRepo;
	private final OrderRepository orderRepo;
	private int nextOrderId;

	public OrderService(CustomerRepository customerRepo, ProductRepository productRepo, OrderRepository orderRepo) {
		this.customerRepo = customerRepo;
		this.productRepo = productRepo;
		this.orderRepo = orderRepo;
		this.nextOrderId = orderRepo.getNextOrderId();
	}

	
	/*
	 * Place order logic before placing and order need to check many things
	 */
	public Order placeOrder(int customerId) {

		//Need to do some validations
		
		if (customerId <= 0) {
			throw new IllegalArgumentException("Invalid Customer Id: " + customerId);
		}

		Customer customer = customerRepo.getCustomerById(customerId);

		//Check for the customer existence
		if (customer == null) {
			throw new CustomerNotFoundException("Customer doesn't Exist with id: " + customerId);
		}

		
		//Check for the cart existence
		Cart cart = customer.getCart();

		List<CartItem> items = cart.getItems();

		if (items == null || items.isEmpty()) {
			throw new InvalidOrderException("Add items to cart to place Order");
		}

		/*
		 * Do all the checks before placing any order for check
		 * the quantity in first loop and check that product exists or not
		 */
		for (CartItem item : items) {
			int productId = item.getProductId();

			Product product = productRepo.getProductById(productId);

			if (product == null) {
				throw new ProductNotFoundException("Product Not Found with ID: " + productId);
			}

			if (product.getQuantity() < item.getQuantity()) {
				throw new InsufficientStockException("Only " + product.getQuantity() + " no of stock availaible! ");
			}
		}

		
		/*
		 * If exists extract the amount give the total amount
		 */
		double totalAmount = 0;

		for (CartItem item : items) {
			totalAmount += item.getTotalPrice();
		}

		int orderId = nextOrderId;
		nextOrderId++;
		
		/*
		 * After collecting every things which things needed for order object 
		 * create a order object
		 */
		
		Order order = new Order(
				orderId,
				customerId,
				items,
				totalAmount,
			    OrderStatus.PLACED,
			    LocalDateTime.now()
				);
		
		/*
		 * Place the order -> add the order in repo
		 */
		
		orderRepo.addOrder(order);
		

		
		/*
		 * Reduce the product quantity from the product
		 */
		for (CartItem item : items) {
			int productId = item.getProductId();

			Product product = productRepo.getProductById(productId);

			int remainingStock = product.getQuantity() - item.getQuantity();

			product.setQuantity(remainingStock);
		}
		
		//At last clear the cart and return the order object
        
		cart.clearCart();
		productRepo.saveProducts();
		customerRepo.saveCustomers();
		orderRepo.saveOrders();
		
		return order;
	}
	
	
	
	/*
	 * Returns order object using orderId if not exists 
	 * returns null
	 */
	public Order getOrderById(int orderId) {
		
		if(orderId <= 0) {
			throw new IllegalArgumentException("Invalid OrderId! " + orderId);
		}
		
		Order orderPlaced = orderRepo.getOrderById(orderId);
		
		if(orderPlaced == null) {
			throw new OrderNotFoundException("No such order exists with Id: " +orderId);
		}
		
		return orderPlaced;
	}
	
	/*
	 * Returns the List of orders of customers using customerId
	 */
	
	public List<Order> getOrdersByCustomerId(int customerId){
		
		if (customerId <= 0) {
			throw new IllegalArgumentException("Invalid Customer Id: " + customerId);
		}
		
		Customer customer = customerRepo.getCustomerById(customerId);
		
		if(customer == null) {
			throw new CustomerNotFoundException("Customer Does not exists with Customer Id: "+ customerId);
		}
		
		List<Order> ordersPlaced = orderRepo.getOrdersByCustomerId(customerId);
		
		
		
		return ordersPlaced;
	}
	
	/*
	 * Takes orderId to cancel the order it returns nothing
	 */
	
	public void cancelOrder(int orderId) {
		
		
		//Checking the basic validations
		if(orderId <= 0) {
			throw new IllegalArgumentException("Invalid OrderId! " + orderId);
		}
		
		Order orderPlaced = orderRepo.getOrderById(orderId);
		
		
		
		
		if(orderPlaced == null) {
			throw new OrderNotFoundException("No such order exists with order id: " + orderId);
		}
		
		/*
		 * If order exists check for its status and performed some business logics
		 */
		
		if(orderPlaced.getOrderStatus() == OrderStatus.CANCELLED) {
			throw new InvalidOrderException("Order is already canceled! ");
		}
		
		if(orderPlaced.getOrderStatus() == OrderStatus.SHIPPED) {
			throw new InvalidOrderException("Order is Shipped it can't be canceled! ");
		}
		
		if(orderPlaced.getOrderStatus() == OrderStatus.DELIVERED) {
			throw new InvalidOrderException("Order is already deliverd it can't be canceled! ");
		}
		
		
		
		List <CartItem>items = orderPlaced.getItems();
		
		/*
		 * Before canceling the order checking the products  exists or not
		 * performing validations it should not overflow integer values
		 * in this loop just check before canceling the order
		 */
		
		for (CartItem cartItem : items) {
		    int productId = cartItem.getProductId();

		    Product product = productRepo.getProductById(productId);

		    if (product == null) {
		        throw new ProductNotFoundException(
		            "Product not found with ID: " + productId
		        );
		    }

		    long updatedStock = (long) product.getQuantity() + cartItem.getQuantity();

		    if (updatedStock > Integer.MAX_VALUE) {
		        throw new IllegalArgumentException(
		            "Stock quantity exceeds maximum allowed limit for product ID: " + productId
		        );
		    }
		}
		
		/*
		 * get the product and update the quantity
		 */
		
		for(CartItem cartItem: items) {
			int productId = cartItem.getProductId();
			
			Product product = productRepo.getProductById(productId);
			
			long updatedStock = (long) product.getQuantity() + cartItem.getQuantity();

			product.setQuantity((int) updatedStock);
		}
		
		orderPlaced.setOrderStatus(OrderStatus.CANCELLED);
		productRepo.saveProducts();
		orderRepo.saveOrders();
		
	}
	
	/*
	 * This method check the present order status and update the newOrderstatus 
	 * if it is valid transition
	 */
	
	public void updateOrderStatus(int orderId, OrderStatus newStatus) {
		
		if(orderId <= 0) {
			throw new IllegalArgumentException("Invalid OrderId! " + orderId);
		}
		
		if(newStatus == null) {
		    throw new IllegalArgumentException("New order status cannot be null!");
		}
		
		Order orderPlaced = orderRepo.getOrderById(orderId);
		
		
		
		if(orderPlaced == null) {
			throw new OrderNotFoundException("No such order exists with order id: " + orderId);
		}
		
		 OrderStatus currentStatus = orderPlaced.getOrderStatus();
		
		if (currentStatus == OrderStatus.PLACED
		        && newStatus == OrderStatus.CONFIRMED) {
		    orderPlaced.setOrderStatus(newStatus);
		} else if (currentStatus == OrderStatus.CONFIRMED
		        && newStatus == OrderStatus.SHIPPED) {
		    orderPlaced.setOrderStatus(newStatus);
		} else if (currentStatus == OrderStatus.SHIPPED
		        && newStatus == OrderStatus.DELIVERED) {
		    orderPlaced.setOrderStatus(newStatus);
		}else {
		    throw new InvalidOrderException(
		            "Invalid order status transition from "
		            + currentStatus + " to " + newStatus
		        );
		 }
		
		orderRepo.saveOrders();
	}
	
	/*
	 * Returns all orders for for Admin work purpose
	 */
	
	public List<Order> getAllOrders() {
		
		 return orderRepo.getAllOrders();
	}

}
