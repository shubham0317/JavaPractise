package com.kodewala.string.revision;

public class Main {

	public static void main(String[] args) {
		String s1 = "Java";
		String s2 = new String("Java");
		String s3 = "Python";
		String s4 = new String("Python");

		s2 = s2.intern();
		s4 = s4.intern();
		
		System.out.println(s1 == s2);
		System.out.println(s3 == s4);
		
		
		
		
		
	}
}
