package com.kodewala.string.revision;

public class Practise1 {

	public static void main(String[] args) {
		
		String s1 =  "Java";
		String s2 =  "Programming";
		
		String s3 = s1 + s2;
		
		String s4 =  s3.intern();
		
		System.out.println(s3 == s4);
		
	}
}
