package com.kodewala.string.revision;

public class Main {

	public static void main(String[] args) {
//		String s1 = "Java";
//		String s2 = new String("Java");
//		String s3 = "Python";
//		String s4 = new String("Python");
//
//		s2 = s2.intern();
//		s4 = s4.intern();
//		
//		System.out.println(s1 == s2);
//		System.out.println(s3 == s4);
		
		
		Student s1 = new Student("Shubham", 1, "CS");
		Student s2 = new Student("Vikash", 1, "CS");
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		System.out.println(s1.equals(s2));
		
		System.out.println(s1.getClass());
		
		
		
		
		
	}
}
