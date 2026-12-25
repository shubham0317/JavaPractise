package com.kodewala.streamApi2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PractiseEasy {

	public static void main(String[] args) {
		
		
		
		//1 --> Filter even numbers from a list using Stream API.
		
		List<Integer> numbers = Arrays.asList(
			    10, 15, 20, 25, 30, 35, 40, 45, 50
			);
		
		
		List<Integer> filterdNums = numbers.stream().filter(n -> n%2 == 0).collect(Collectors.toList());
		System.out.println(filterdNums);
		
		//Question 2 – Convert names to Uppercase
		
		List<String> names = Arrays.asList(
			    "shubham", "rahul", "amit", "deepti", "rohit"
			);
		
		List<String> upperCaseNames = names.stream()
		.map(n -> n.toUpperCase())
		.collect(Collectors.toList());
		
		System.out.println(upperCaseNames);
		
		
		//Question 3 – Find numbers greater than 50
		
		List<Integer> numbers2 = Arrays.asList(
			    10, 55, 30, 75, 90, 45, 60, 20, 100
			);
		
		List<Integer> filterdNumsfity = numbers2.stream()
				.filter(n -> n > 50)
				.collect(Collectors.toList());
		
		System.out.println(filterdNumsfity);
		
		//Question 4 – Count names starting with 'A'
		
		List<String> persons = Arrays.asList(
			    "Amit", "Rahul", "Ankit", "Priya",
			    "Akash", "Rohit", "Ananya", "Deepak"
			);
		
		 long personCount =  persons.stream()
		.filter(n -> n.startsWith("A")).count();
		 
		 System.out.println("Person Count is: " + personCount);
		
	}
}
