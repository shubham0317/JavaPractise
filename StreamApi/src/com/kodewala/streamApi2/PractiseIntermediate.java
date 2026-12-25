package com.kodewala.streamApi2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PractiseIntermediate {

	public static void main(String[] args) {
		
		//Question 5 – Sort numbers in descending order
		
		
		List<Integer> numbers = Arrays.asList(
			    45, 12, 89, 34, 67, 23, 90, 5
			);
		
		List<Integer> sortedNums = numbers.stream()
		.sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		
		System.out.println(sortedNums);
		
		
		//Question 6 – Find maximum and minimum numbers
		List<Integer> numbers2 = Arrays.asList(
			    45, 12, 89, 34, 67, 23, 90, 5
			);
		//Max Number
		 Optional<Integer> maxNums = numbers2.stream().max(Comparator.naturalOrder());
		 System.out.println(maxNums);
		 
		 System.out.println("Max Number: " + maxNums.get());
		 
		 
		//Min Number
		Optional<Integer> minNumbers =   numbers2.stream().min(Comparator.naturalOrder());
		
		System.out.println("Min Number: " + minNumbers.orElse(0));
		
		
		//Question 7 – Remove duplicate elements
		List<Integer> numbers3 = Arrays.asList(
			    10, 20, 30, 20, 40, 10, 50, 30, 60
			);
		
		List<Integer> uniqueEle = numbers3.stream().distinct().collect(Collectors.toList());
		
		System.out.println(uniqueEle);
		
	}
}
