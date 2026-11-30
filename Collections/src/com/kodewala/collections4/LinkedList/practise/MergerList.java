package com.kodewala.collections4.LinkedList.practise;

import java.util.Arrays;
import java.util.LinkedList;

public class MergerList {

	public static void main(String[] args) {
		
		LinkedList<Integer> list1 = new LinkedList<>(
			    Arrays.asList(10, 20, 30)
			);

			LinkedList<Integer> list2 = new LinkedList<>(
			    Arrays.asList(40, 50, 60)
			);
			
		
			LinkedList<Integer> merged = new LinkedList<>(list1);
			
			merged.addAll(list2);
			
			System.out.println(merged);
			
	}
}
