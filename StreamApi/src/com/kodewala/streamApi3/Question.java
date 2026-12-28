package com.kodewala.streamApi3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Question {

	
	public static void main(String[] args) {
		
		List<Integer> salaries = Arrays.asList(
			    25000, 30000, 35000, 40000, 45000,

			    28000, 32000, 38000, 42000, 48000,

			    22000, 27000, 33000, 39000, 50000,

			    26000, 31000, 36000, 44000, 55000,

			    25000, 28000, 22000, 44000, 55000
			);
		
		
		Optional<Integer> secondHigest = salaries.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		System.out.println("Second Highest Salary: " +secondHigest.orElse(0));
		
		
	}
}
