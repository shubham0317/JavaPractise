package com.kodewala.collections10.comparableClass;

public class Product implements Comparable<Product> {

	public String productName;
	public  String productType;
	
	public Product(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}
	
	

	@Override
	public int compareTo(Product p) {
		
		//System.out.println("Comparing (new) : " + this.prod);
		
		int result = this.productName.compareTo(p.productName);
		
		if(result == 0) {
			return this.productType.compareTo(p.productType);
		}
		
		return this.productName.compareTo(p.productName);
	}
	
}
