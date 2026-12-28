package com.kodewala.streamApi3;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class PractiseQ2 {

	
	public static void main(String[] args) {
		
		//Question 1 -> Find the second-higest number in a list using stream
		
		List<Integer> nums = Arrays.asList(10, 20, 30, 40, 50);
		
		Optional<Integer> n = nums.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		
		System.out.println(n.get());
		
		//Question 2 -> Count the frequency of each character in string
		
		String input = "Banana";
		
		Map<Character, Long> freq = input.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		System.out.println(freq);
		
		//Question 3 -> Find all duplicate elements in a list
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 1);
		
		Set<Integer> duplicates = numbers.stream().filter(p -> Collections.frequency(numbers, n) > 1)
		.collect(Collectors.toSet());
		
		System.out.println(duplicates);
		
	}
}
