package com.kodewala.collections2;

import java.util.ArrayList;

public class ArrayListExm {

	public static void main(String[] args) {
		
		ArrayList<String> list =  new ArrayList<String>(100);
		
		list.add("Mumbai");
		list.add("Bengalur");
		list.add("Chennai");
		list.add("Noida");
		list.add("Hyderabad");
		list.add("Delhi");
		list.add("Haryana");
		list.add("TamilNadu");
		list.add("Bhopal");
		list.add("Alwar");
		list.add(null);
		
		System.out.println(list.get(11));
		
		
	}
}
