package com.kodewala.collections4.LinkedList.practise;

import java.util.LinkedList;

public class LinkedExmp {

	public static void main(String[] args) {
		
		LinkedList<String> list  =  new LinkedList<>();
		list.add("Laptop");
		list.add("Smartphone");
		list.add("Tablet");
		list.add("SmartWatch");
		
		System.out.println("Electronicd Products: " + list);
		
		list.addFirst("TV");
		list.addLast("Camera");
		
		System.out.println("Electronicd Products: " + list);
		
		list.remove("Tablet");
		System.out.println("Electronicd Products: " + list);
		
		list.remove();
		
		System.out.println("Electronicd Products: " + list);
		
		list.remove(1);
		System.out.println("Electronicd Products: " + list);
		
	}
}
