package com.kodewala.streamApi3;

import java.util.Arrays;
import java.util.List;

public class DifferentMap {

	
	public static void main(String[] args) {
		
		 //using mapToInt
		
		List<String> list = Arrays.asList("10", "20", "30");
		
		list.stream().mapToInt(s -> Integer.parseInt(s))
		.forEach(s -> System.out.println(s));
		
		
		int sum = Arrays.asList(1, 2, 3, 4).stream().reduce(0, (a, b) -> a + b);
		System.out.println(sum);
	}
}
