package com.kodewala.collections5.Set.HashSet.practise.ERS;

import java.util.HashSet;

public class ERS {

	public static void main(String[] args) {
		
		String[] emails = {
			    "john@gmail.com",
			    "alex@gmail.com",
			    "john@gmail.com",
			    "sam@gmail.com",
			    "alex@gmail.com",
			    "mike@gmail.com"
			};
		
		HashSet<String> empEmails =  new HashSet<>();
		
		for(String s: emails) {
			if(empEmails.add(s)) {
				System.out.println("Emaial Added Successfully: " + s);
			} else {
				System.out.println("This Email Already Exists: " + s);
			}
		}
		
		System.out.println("Total numbers of Employees:  " + empEmails.size());
		System.out.println("Total numbers of Unique Emails:  " + empEmails.size());
		
		System.out.println(empEmails);
		
	}
}
