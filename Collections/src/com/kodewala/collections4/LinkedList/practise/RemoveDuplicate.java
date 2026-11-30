package com.kodewala.collections4.LinkedList.practise;

import java.util.Arrays;
import java.util.LinkedList;

public class RemoveDuplicate {

	public static void main(String[] args) {
		
		LinkedList<Integer> list = new LinkedList<>(
				Arrays.asList(10, 20, 10, 30, 20, 40, 30)
				);
		
		LinkedList<Integer> unique = new LinkedList<>();
		
		for (Integer num : list) {
			if(!unique.contains(num)) {
				unique.add(num);
			}
		}
		System.out.println(unique);
	}
}
