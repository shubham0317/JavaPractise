package com.kodewala.streamApi2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

public class IntermediateQuestions {

	
	public static void main(String[] args) {
		
		
		//Question 8 – Find the second-highest number
		List<Integer> numbers = Arrays.asList(
			    10, 50, 30, 90, 70, 90, 40, 80
			);
		
		Optional <Integer> secondMax = numbers.stream()
				.distinct()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst();
		
		System.out.println("Second Higest: " + secondMax.orElse(0));
		
		
		//Question 9 – Find the sum of all even numbers
		List<Integer> numbers2 = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
		
		int evenSum = numbers2.stream().filter(n -> n % 2 == 0).mapToInt(n -> n).sum();
		
		System.out.println("Sum of evenNumbers: " +evenSum);
		
		//Question 10 – Find the average of numbers
		
		List<Integer> numbers3 = Arrays.asList(10, 20, 30, 40, 50);
		
		OptionalDouble av = numbers3.stream().mapToInt(n -> n).average();
		System.out.println(av.orElse(0));
	}
}
