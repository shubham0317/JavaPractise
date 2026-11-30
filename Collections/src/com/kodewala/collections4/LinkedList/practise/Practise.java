package com.kodewala.collections4.LinkedList.practise;

import java.util.ArrayList;
import java.util.LinkedList;

public class Practise {

	public static void main(String[] args) {
		
		LinkedList<Integer> numbers = new LinkedList<>();
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		numbers.add(6);
		numbers.add(7);
		numbers.add(8);
		numbers.add(9);
		numbers.add(10);
		numbers.add(11);
		System.out.println("Numbers: "  + numbers);
		
		numbers.addFirst(0);
		System.out.println("Numbers: "  + numbers);
		
		numbers.addLast(12);
		System.out.println("Numbers: "  + numbers);
		
		System.out.println("First Element: " + numbers.getFirst());
		System.out.println("Last Element: " + numbers.getLast());
		
		numbers.removeFirst();
		System.out.println("Numbers: "  + numbers);
		
		numbers.removeLast();
		System.out.println("Numbers: "  + numbers);
		
		
		System.out.println("List Contains That number: "  + numbers.contains(1));
		System.out.println("Size: " + numbers.size());
		
		
		System.out.println("Index of number is " + numbers.indexOf(3));
		
		
		ArrayList<Integer> al = new ArrayList<>();

		al.add(10);
		al.add(20);
		al.add(30);
		
		LinkedList <Integer> newal = new LinkedList<Integer>(al);
		System.out.println(newal);
		
	}
}
