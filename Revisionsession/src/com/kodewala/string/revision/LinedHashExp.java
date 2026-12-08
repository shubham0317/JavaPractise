package com.kodewala.string.revision;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinedHashExp {

	public static void main(String[] args) {
		
		Set<Student> s = new LinkedHashSet<>();
		
		s.add(new Student("Shubham", 1, "CS"));
		s.add(new Student("Vikash", 2, "CS"));
		s.add(new Student("Bharat", 3, "CS"));
		s.add(new Student("Pratik", 4, "CS"));
		s.add(new Student("Amitesh", 5, "CS"));
		s.add(new Student("Utkarsh", 6, "CS"));
		s.add(new Student("Shubham", 1, "CS"));

		
		System.out.println(s.size());
		System.out.println(s);
	}
}
