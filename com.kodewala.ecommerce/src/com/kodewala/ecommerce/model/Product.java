package com.kodewala.ecommerce.model;

import java.io.Serializable;

import com.kodewala.ecommerce.exception.InvalidQuantityException;

public class Product implements Serializable{

	private static final long serialVersionUID = 1L;
	private final int productId;
	private String productName;
	private String category;
	private double price;
	private int quantity;
	private String brand;
	
	
	
	
	public Product(int productId, String productName, String category, double price, int quantity, String brand) {
		
		if(productId <= 0) {
			throw new IllegalArgumentException("Product Id is invalid!");
		}
		this.productId = productId;
		setProductName(productName);
		setCategory(category);
		setPrice(price);
		setQuantity(quantity);
		setBrand(brand);
	}
	
	
	public int getProductId() {
		return productId;
	}
	
	

	public String getProductName() {
		
		return productName;
	}
	
	
	public void setProductName(String productName) {
		
		if(productName == null || productName.trim().isEmpty())  {
			throw new IllegalArgumentException("Product name cannot be empty!");
		}
		this.productName = productName.trim();
	}
	
	
	public String getCategory() {
		return category;
	}
	
	
	public void setCategory(String category) {
		
		if(category == null || category.trim().isEmpty())  {
			throw new IllegalArgumentException("Please enter the product category!");
		}
		this.category = category.trim();
	}
	
	
	public double getPrice() {
		return price;
	}
	
	
	public void setPrice(double price) {
		if (price < 0 || Double.isNaN(price) || Double.isInfinite(price)) {
		    throw new IllegalArgumentException("Invalid product price!");
		}
		this.price = price;
	}
	
	
	public int getQuantity() {
		return quantity;
	}
	
	
	public void setQuantity(int quantity) {
		if(quantity < 0) {
			throw new InvalidQuantityException("Product Quantity Can't be negative!");
		}
		this.quantity = quantity;
	}
	
	public String getBrand() {
		return brand;
	}
	
	
	public void setBrand(String brand) {
		if(brand == null || brand.trim().isEmpty())  {
			throw new IllegalArgumentException("Please Mention the brand Name!");
		}

		this.brand = brand.trim();
	}
	
	@Override
	public String toString() {
	    return "Product{" +
	            "productId=" + productId +
	            ", productName='" + productName + '\'' +
	            ", category='" + category + '\'' +
	            ", price=" + price +
	            ", quantity=" + quantity +
	            ", brand='" + brand + '\'' +
	            '}';
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(this == obj) {
			return true;
		}
		
		if (obj == null || getClass() != obj.getClass()) {
	        return false;
	    }
		
		Product product = (Product)obj;
		return productId == product.productId;
	}
	
	@Override
	public int hashCode() {
		return Integer.hashCode(productId);
	}
	
	
}
