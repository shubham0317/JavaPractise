package com.kodewala.collections10.comparableClass;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {
		
		Product p1 =  new Product("Iphone18", "Electronic");
		Product p2 =  new Product("Iphone18", "Electronic");
		Product p3 =  new Product("Iphone18", "Electronic");
		Product p4 =  new Product("LGTV", "Electronic");
		Product p5 =  new Product("SamsungS24", "Electronic");
		Product p6 =  new Product("SonyTV", "Electronic");
		
		
		/*
		 * Without implementing the comparable class on Custom class and adding that class
		 * into TreeSet will give error of classCastException because tree uses compareTo method to compare
		 * the objects and on the basis of that it does sorting.
		 */
		Set<Product> prd = new TreeSet<>();
		prd.add(p1);
		prd.add(p2);
		prd.add(p3);
		prd.add(p4);
		prd.add(p5);
		prd.add(p6);
		
		System.out.println(prd);
		
		for (Product p: prd) {
			System.out.println("Product Namw: " + p.productName+ " , " + " Product Type " + p.productType);
		}

		
	}
}
