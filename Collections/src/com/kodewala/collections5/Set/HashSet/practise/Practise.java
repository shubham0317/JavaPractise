package com.kodewala.collections5.Set.HashSet.practise;

import java.util.HashSet;

public class Practise {

	public static void main(String[] args) {
		
		HashSet<Integer> set = new HashSet<>();
		
		set.add(1);
		set.add(2);
		set.add(3);
		set.add(3);
		set.add(4);
		set.add(5);
		set.add(6);
		set.add(7);
		set.add(1);
		set.add(2);
		
		boolean isThere = set.contains(6);
		
		if(isThere) {
			System.out.println(" yes it contains");
		} else {
			System.out.println(" Does not  contains");
		}
		
		System.out.println(set.remove(9));
		
		System.out.println(set);
		
	}
}
