package com.kodewala.streamApi3;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PractiseQ {

	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Banglore", "Chennai", "Delhi");
		
		
		Stream<String> namesS =  names.stream();
		
		List<String> na = namesS.filter(n -> n.startsWith("B"))
				.map(n -> n.toUpperCase())
				.collect(Collectors.toList());
		
		System.out.println(na);
		
		List<String> words = Arrays.asList("Hi", "Java", "Go", "Kodewala", "AI");
		
		List<String>filterdWords = words.stream()
				.filter(w -> w.length() >= 3)
				.collect(Collectors.toList());
		
		System.out.println(filterdWords);
		
		
		//flatanMap
		List<String> stringList = Arrays.asList("This is from Kodewala", "We are in bengaluru","Gone with the wind");
		
		
		stringList.stream().flatMap(sentence -> Arrays.stream(sentence.split(" ")))
		 .forEach(s -> System.out.println(s));
		
		
		List<String> list = Arrays.asList("abc", "def");
		
		Stream<String> peeaked = list.stream().peek(value -> System.out.println("Peeking: " + value));
		
		peeaked.forEach(value -> System.out.println("Final: " + value));
		
		
		
		
	}
}
