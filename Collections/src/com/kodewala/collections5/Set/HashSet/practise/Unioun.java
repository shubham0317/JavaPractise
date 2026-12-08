package com.kodewala.collections5.Set.HashSet.practise;

import java.util.HashSet;

public class Unioun {

	public static void main(String[] args) {
		
		HashSet<Integer> set =  new HashSet<Integer>();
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
		
		HashSet<Integer> set2 =  new HashSet<Integer>();
		
		set.add(11);
		set.add(22);
		set.add(33);
		set.add(44);
		set.add(45);
		set.add(56);
		set.add(67);
		set.add(78);
		set.add(1);
		
		
		
		HashSet<Integer> set3 =  new HashSet<Integer>(set2);
		
		set3.addAll(set);
	
		System.out.println(set3);
		
		set3.retainAll(set);
		
		
		
		
	}
}
