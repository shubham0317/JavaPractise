package com.kodewala.collections13Iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<>();
		list.add("Iphone18");
		list.add("Iphone17");
		list.add("Iphone16");
		list.add("Iphone15");
		list.add("Iphone14");
		list.add("Iphone13");
		
		
		//For loop
		System.out.println("For loop.......");
		for(int index = 0; index < list.size(); index++) {
			System.out.println(list.get(index));
		}
		System.out.println("-----------------");
		
		
		//For Each loop
				System.out.println("For Each loop.......");
				for(String product: list) {
					System.out.println(product);
				}
				System.out.println("-----------------");
				
	   /*
	    * Iterator ---> check if next element is there or not -> only works on the forward direction;
	    */
				
	      Iterator<String> itr 	= list.iterator();
	      
	      System.out.println("Iterator.......");
	      while(itr.hasNext()) {
	    	  String product = itr.next();
	    	  System.out.println(product);
	      }
	      
	      
	      
	}
}
