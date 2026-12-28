
package com.kodewala.ecommerce.model;

import java.io.Serializable;

import com.kodewala.ecommerce.exception.InvalidQuantityException;

public class CartItem implements Serializable {

    private static final long serialVersionUID = 1L;
	private final int productId;
    private final String productName;
    private final double price;
    private int quantity;

    public CartItem(int productId, String productName, double price, int quantity) {

        if (productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID!");
        }

        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be null or blank!");
        }

        if (price < 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Invalid product price!");
        }

        this.productId = productId;
        this.productName = productName.trim();
        this.price = price;

        setQuantity(quantity);
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new InvalidQuantityException(
                "Cart quantity must be greater than zero!"
            );
        }

        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", totalPrice=" + getTotalPrice() +
                '}';
    }
    
    @Override
    public int hashCode() {
    	return Integer.hashCode(productId);
    }
    
    @Override
    public boolean equals(Object obj) {
    	
    	if(this == obj) {
    		return true;
    	}
    	
    	if (obj == null || getClass() != obj.getClass()) {
	        return false;
	    }
    	
    	CartItem cartItem = (CartItem)obj;
    	return this.productId == cartItem.productId;
    	
    }
}
