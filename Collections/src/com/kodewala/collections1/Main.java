package com.kodewala.collections1;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		
		ArrayList<Integer> list =  new ArrayList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.remove(Integer.valueOf(20));
		
		list.add(1, 50);
		
		list.set(2, 100);
		
		System.out.println(list);
        System.out.println(list.size());
		
		
	}
}
