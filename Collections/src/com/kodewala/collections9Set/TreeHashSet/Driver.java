package com.kodewala.collections9Set.TreeHashSet;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {
		
		/*
		 * TreeSet ---> same as hashSet it have one more functionality is it maintains the sorted order
		 * and this doesn't allow null.
		 * Internally uses compareTo method from Comparable class for Comparing the content
		 * It return 3 things 
		 * 0 --> Means both are equal
		 * -1 --> Means first one is smaller
		 * +1 --> First one is bigger
		 */
		Set<String> s =  new TreeSet<>();
		s.add("Bengaluru");
		s.add("Delhi");  
		s.add("Hyd");
		s.add("Hyd");
		s.add("Kochii");
	
		System.out.println(s);
		System.out.println(s.size());
	}
}
