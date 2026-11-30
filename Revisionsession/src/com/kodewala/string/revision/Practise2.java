package com.kodewala.string.revision;

public class Practise2 {

	public static void main(String[] args) {
		
//		String s1 = new String("Java");
//		String s2 = s1.intern();
//
//		System.out.println(s1 == s2);
//		System.out.println(s1.equals(s2));
		
		
		//Question 2
		
//		String s1 = "Java";
//		String s2 = new String("Java").intern();
//
//		System.out.println(s1 == s2);
		
		//Question 3
		
		String s1 = new String("Python");
		String s2 = new String("Python");

		String s3 = s1.intern();
		String s4 = s2.intern();

		System.out.println(s1 == s2);
		System.out.println(s3 == s4);
		System.out.println(s1.equals(s2));

	}

}
