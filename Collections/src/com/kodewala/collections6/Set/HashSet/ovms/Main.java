package com.kodewala.collections6.Set.HashSet.ovms;

import java.util.HashSet;

public class Main {
 
	public static void main(String[] args) {
		HashSet<Visitor> visitors = new HashSet<>();
		
	 
		Visitor v1 = new Visitor(
			    "V101", "Rahul Sharma", "rahul@gmail.com",
			    "9876543210", "Project Discussion", "TCS"
			);

			Visitor v2 = new Visitor(
			    "V102", "Amit Verma", "amit@gmail.com",
			    "9876543211", "Interview", "Infosys"
			);

			Visitor v3 = new Visitor(
			    "V101", "Rahul Sharma", "rahul@gmail.com",
			    "9876543210", "Project Discussion", "TCS"
			);
			
			visitors.add(v1);

			visitors.add(v2);

			visitors.add(v3);
			
			
			System.out.println(visitors);
	}
}
