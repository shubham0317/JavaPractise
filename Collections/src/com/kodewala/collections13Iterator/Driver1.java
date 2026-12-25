package com.kodewala.collections13Iterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Driver1 {

	public static void main(String[] args) {
		
		Set<String> set =  new HashSet<>();
		
		set.add("Iphone10");
		set.add("Iphone11");
		set.add("Iphone12");
		
		
		Iterator <String> itr =  set.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
