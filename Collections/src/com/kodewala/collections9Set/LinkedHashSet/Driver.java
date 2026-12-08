package com.kodewala.collections9Set.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		
		
		/*
		 * LinkedHashSet ---> same as hashSet it have one more functionality is it maintains the order
		 */
		Set<String> linkedHashSet =  new LinkedHashSet<String>();
		linkedHashSet.add("BLR");
		linkedHashSet.add("Delhi");
		linkedHashSet.add("Hyderabad");
		linkedHashSet.add("Noida");
		linkedHashSet.add("Kochi");
		linkedHashSet.add("Chennai");
		linkedHashSet.add("Mumbai");
		
		System.out.println(linkedHashSet.size());

	}
}
