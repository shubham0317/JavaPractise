package com.kodewala.streamApi1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Driver {

	public static void main(String[] args) {
		
		List<String> cities = Arrays.asList("Bangaluru","Mumbai", "hyderabad","coorg", "Mysore", "cheenai");
		
		List<String> output = cities.stream().filter(city -> city.length() > 7).collect(Collectors.toList());
		
		
		System.out.println(output);
 	}
}
