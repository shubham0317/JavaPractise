package com.kodewala.collections4.LinkedList;

import java.util.LinkedList;

public class LinkedListExmp {

	public static void main(String[] args) {
		
		
		LinkedList<String> list = new LinkedList<>();
		
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("MYSORE");
		list.add("DL");
		list.add("CG");
		list.add("AHM");
		list.add("MUMBAI");
		
		list.add(2, "Mahasamund");
		list.remove(1);
		
		System.out.println(list);
		
	}
}
