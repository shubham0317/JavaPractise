package com.kodewala.streamApi3;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {
 
	public static void main(String[] args) {
		
		
		
/*
 * The main difference between map() and flatMap() in Java Stream API is:
- map() transforms each element into another element.
- flatMap() transforms each element into a stream and then flattens all those streams into one single stream.
 */
		
		/*
		 * FlatmP ->  flatn the 2d or 3d Collection
		 * map-> work with
		 */
		
		List<List<String>> cities = Arrays.asList(
			    Arrays.asList("Bengaluru", "Mysuru", "Mangaluru"),
			    Arrays.asList("Mumbai", "Pune", "Nagpur"),
			    Arrays.asList("Raipur", "Bilaspur", "Durg"),
			    Arrays.asList("Delhi", "Noida", "Gurugram"),
			    Arrays.asList("Chennai", "Coimbatore", "Madurai")
			);
		
		
		System.out.println("Input: " + cities);
		
		
		System.out.println(cities.stream().flatMap(list -> list.stream()).collect(Collectors.toList()));
		
		
		

		List<String> input = Arrays.asList(
			    "Bengaluru", "Mysuru", "Mangaluru","Mumbai", "Pune", "Nagpur","Raipur", "Bilaspur", "Durg"   
			);
		
		//Remove the duplicate
		//input.stream().distinct().forEach(w -> System.out.println(w));
		
		
		//take only first 3 elements
		
		//input.stream().limit(3).forEach(w -> System.out.println(w));
		
		//skip the first 2 elements
		//input.stream().skip(2).forEach(w -> System.out.println(w));
		
		//sort the element
		//input.stream().sorted().forEach(w -> System.out.println(w));
		
		
		
		//sort by length -> customer ordering
		
		input.stream().sorted((a, b) -> b.length() - a.length()).forEach(w -> System.out.println(w));
		
		
	}
}
