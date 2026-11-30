package com.kodewala.collections4.LinkedList.practise;

import java.util.Arrays;
import java.util.LinkedList;

public class MaxAndMin {

	public static void main(String[] args) {
		
		LinkedList<Integer> list = new LinkedList<>(
			    Arrays.asList(40, 10, 70, 20, 90, 5)
			);
		
		int max = list.getFirst();
		int min = list.getLast();
		
		for(Integer num : list) {
			
			if(num > max) {
				max = num;
			}
			
			if(num < min) {
				min =  num;
			}
		}
		
		System.out.println(max);
		System.out.println(min);
		
	}
}
