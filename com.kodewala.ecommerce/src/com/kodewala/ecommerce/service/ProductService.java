package com.kodewala.ecommerce.service;

import java.util.List;

import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductRepository;

public class ProductService {

	private final ProductRepository productRepository;
	
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	
	public void addProduct(Product product) {
		if(product == null) {
			throw new IllegalArgumentException("Product can't be null");
		}
		 productRepository.addProduct(product);
		 productRepository.saveProducts();
	}
	
	public List<Product> getAllProducts() {
		
		List<Product> existingProducts = productRepository.getAllProducts();
		
		if(existingProducts.isEmpty()) {
			throw new ProductNotFoundException("Product repository is empty! ");
		}
		
		return existingProducts;
	}
	
	
	public Product getProductById(int productId) {
		
		if(productId <= 0) {
			throw new IllegalArgumentException("Prouct id can't be negative or zero");
		}
		
		Product product = productRepository.getProductById(productId);
		
		if(product != null) {
			return product;
		}
       
		throw new ProductNotFoundException("Product not found with id: " + productId);
	}
	
	
	
	public List<Product> getProductByName(String productName) {
		
		if (productName == null || productName.trim().isEmpty()) {
		    throw new IllegalArgumentException("Product name cannot be empty!");
		}
		
		List<Product> existingProducts = productRepository.getProductsByName(productName);
		
		if(existingProducts.isEmpty()) {
			throw new ProductNotFoundException("Product not found with ProductName " + productName);
		} 
		return existingProducts;
	}
	
	public List<Product> getProductByCategory(String productCategory) {
		if (productCategory == null || productCategory.trim().isEmpty()) {
		    throw new IllegalArgumentException("Product category cannot be empty!");
		}
		
		List<Product> existingProducts = productRepository.getProductsByCategory(productCategory);
		
		
		if(existingProducts.isEmpty()) {
			throw new ProductNotFoundException("Products not found with ProductCategory " + productCategory);
		} 
		return existingProducts;
	}
	
	public void updateProductPrice(int id,double price) {
		 
	    Product product = productRepository.getProductById(id);
	    
	    if(product == null) {
	    	throw new ProductNotFoundException("Product not found with id: " + id);
		}
       
	    product.setPrice(price);
	    productRepository.saveProducts();
	}
	
	public void updateProductQuantity(int id,int quantity) {
		 Product product = productRepository.getProductById(id);
		 
		 if(product == null) {
		    	throw new ProductNotFoundException("Product not found with id: " + id);
		 }
		 product.setQuantity(quantity);
		 productRepository.saveProducts();
	}
	
	
	
}
