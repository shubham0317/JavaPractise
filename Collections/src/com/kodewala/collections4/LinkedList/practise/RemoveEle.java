package com.kodewala.collections4.LinkedList.practise;

import java.util.Arrays;
import java.util.LinkedList;

public class RemoveEle {

	public static void main(String[] args) {
		
		LinkedList<Integer> list = new LinkedList<>(
			    Arrays.asList(10, 20, 30, 20, 40, 20, 50)
			);
		
		int target = 20;
		
		list.removeIf(num -> num == target);
		
		System.out.println(list);
		
	}
}
