package com.kodewala.collections3.ArrayList;

import java.util.ArrayList;

public class ArrayListExmp {

	public static void main(String[] args) {
		
		int amount = 200;
		
		ArrayList<String> list = new ArrayList<String>();
		list.add("Bengaluru");
		list.add("Mumbai");
		list.add("Chennai");
		list.add("Chandigarh");
		list.add("Hyderabad");
		
		list.add(3, "Noida");
		System.out.println(list);
		
		
		
		/*
		 * Good -> When to use ArrayList -> When you have requirement of random read of data or adding the element at last of list --> it will take O(1) TC
		 * Worst -> When not to use -> When you need to insert element in the middle of element
		 */
		ArrayList<Integer> list2 = new ArrayList<Integer>();
		list2.add(20);
		list2.add(30);
		list2.add(40);
		list2.add(50);
		list2.add(60);
		
		list2.get(2);
		list2.add(3, 75);
		System.out.println(list2);
		System.out.println(amount);
		
	}
}
