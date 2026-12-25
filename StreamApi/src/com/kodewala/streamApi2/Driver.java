package com.kodewala.streamApi2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Driver {

	public static void main(String[] args) {
		
		
		/*
		 * Collect is terminal operation after that  we can't call the intermediate operation.
		 */
		
		//Task1 -> find out even numbers from given list of integers and then multiply by 5.
		//Also find the count of number as well(Total)/ print
		
		List<Integer> input =  Arrays.asList(2, 3, 4, 6, 8, 4, 1, 6, 4, 3);
		
		
		
		
		List<Integer> outputCal= input.stream().filter(n -> n % 2 == 0).map(n -> n * 5).collect(Collectors.toList());
		
		input.stream().filter(n -> n % 2 == 0).map(n ->  n * 5).forEach(n -> System.out.println(n));
		
		
		 long count = input.stream().filter(n -> n % 2 == 0).map(n -> n * 5).count();
		
		System.out.println(outputCal);
		
		System.out.println(count);
		
		
   /*
    * Trying to call terminal operation again after terminal operation
    *
    */
		
		
		List<Integer> numbers = Arrays.asList(5, 6, 7, 8, 9, 10);
		
		Stream<Integer> stream = numbers.stream();
		
		List<Integer> op1 = stream.filter(n -> n%3 == 0).collect(Collectors.toList());
		
		System.out.println(op1);
		
		
		/*
		 * Stream is already closed , it will cause error
		 *  -Exception in thread "main" java.lang.IllegalStateException: stream has already
		 *   been operated upon or closed
		 */
		List<Integer> op2 = stream.map(n -> n * 5).collect(Collectors.toList());
		
		
	}
}
