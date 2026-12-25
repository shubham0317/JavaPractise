package com.kodewala.collections15.streamApi;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver {

	public static void main(String[] args) {
		
		//Collection used for storage and process the data
		List<String> cities =  new ArrayList<>();
		   
		cities.add("Ch");
		cities.add("BLR");
		cities.add("Hyderabad");
		cities.add("Mumbai");
		cities.add("Ahemdabad");
		cities.add("Mysore");
		cities.add("Mahasamund");
		   
		
		//processing ->   logic
		   for(String city: cities) {
			   if(city.startsWith("M")) {
				   System.out.println(city);
			   }
		   }
		   
		   Stream<String> stream = cities.stream();//Converting collection to stream
		   
		   
		   //Transformed all the element to lower case
		   Stream<String> transformedStream = stream.map(city -> city.toLowerCase());
		   
		   
		   //find the city start with 'm'
		   
		   Stream<String> filterdStream = transformedStream.filter(c -> c.startsWith("m"));
		   
		   List<String> result = filterdStream.collect(Collectors.toList());
		   
		   System.out.println(result);
		   
	}
	
   
}
