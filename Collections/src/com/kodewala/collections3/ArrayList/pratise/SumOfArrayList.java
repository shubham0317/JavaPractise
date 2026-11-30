package com.kodewala.collections3.ArrayList.pratise;

import java.util.ArrayList;
import java.util.Arrays;

public class SumOfArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> al =  new ArrayList<>(
				Arrays.asList(10, 20, 30, 40, 50)
				);
		
		
		
		//Sum of Elements
		int sum = 0;
		for (Integer i: al) {
			sum += i;
		}
		System.out.println(sum);
		
		//Maximum Element
		
		int max = Integer.MIN_VALUE;
		
		for(Integer i: al) {
			if(i > max) {
				max = i;
			}
		}
		
		System.out.println(max);
		
		if(al.contains(40)) {
			System.out.println("Output: Found");
		} else {
			System.out.println("Output: NotFound");
		}
		
	}
}
