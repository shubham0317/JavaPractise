package com.kodewala.ecommerce.repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.kodewala.ecommerce.exception.ProductAlreadyExistsException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.util.SerializationUtil;

public class ProductRepository {

	private static final String FILE_PATH = "data/products.dat";
	private final List<Product>  products = new ArrayList<>();
	
	public void addProduct(Product product) {
		
		if (product == null) {
		    throw new IllegalArgumentException("Product can't be null");
		}

		for(Product existingProduct: products) {
			if(existingProduct.getProductId() == product.getProductId()) {
				throw new ProductAlreadyExistsException("Product already exists with ID: " + product.getProductId());
			}
		}
		
		products.add(product);	
	}
	
	public Product getProductById(int id)  {
		
		for(Product existingProduct: products) {
			if(existingProduct.getProductId() == id) {
				return existingProduct;
			}
		} 
		return null;
	}
	
	
	public List<Product> getAllProducts() {
		return Collections.unmodifiableList(products);
	}
	
	
	
	public List<Product> getProductsByName(String productName) {
		
		
		List<Product> existingProducts =  new ArrayList<>();
		
		for(Product p: products) {
			if(p.getProductName().equalsIgnoreCase(productName.trim())) {
				existingProducts.add(p);
			}
		}
		
		
		return Collections.unmodifiableList(existingProducts);
	}
	
	
	public List<Product> getProductsByCategory(String productCategory) {
		
		
       List<Product> existingProducts =  new ArrayList<>();
		
		for(Product p: products) {
			if(p.getCategory().equalsIgnoreCase(productCategory.trim())) {
				existingProducts.add(p);
			}
		}
		
		return Collections.unmodifiableList(existingProducts);
	}
	
	public void saveProducts() {
	    try {
	        File directory = new File("data");
	        if (!directory.exists()) {
	            directory.mkdirs();
	        }

	        SerializationUtil.saveObject(products, FILE_PATH);

	    } catch (IOException e) {
	        throw new RuntimeException("Unable to save products!", e);
	    }
	}
	
	
	@SuppressWarnings("unchecked")
	public void loadProducts() {

	    File file = new File(FILE_PATH);

	    if (!file.exists()) {
	        return;
	    }

	    try {
	        List<Product> savedProducts =
	                (List<Product>) SerializationUtil.readObject(FILE_PATH);
	        
	        if (savedProducts == null) {
	            throw new IOException("Saved product data is empty!");
	        }

	        products.clear();
	        products.addAll(savedProducts);

	    } catch (IOException | ClassNotFoundException e) {
	        throw new RuntimeException("Unable to load products!", e);
	    }
	}

}