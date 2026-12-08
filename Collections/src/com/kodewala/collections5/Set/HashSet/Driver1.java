package com.kodewala.collections5.Set.HashSet;

import java.util.HashSet;

public class Driver1 {

	public static void main(String[] args) {
		
		
		String element = "CH";
		int hash = element.hashCode();
		System.out.println(hash);
		
		
		int spreadHash = hash^(hash >>> 16);
		
		int index =  spreadHash & 15;
		System.out.println(index);
		
		
		
         /*
          * Calculation behind that is spreadHash & capacity --> gives the 
          * index for particular element 
          */
		//Default capacity: 16(index = 0 to 15)
		HashSet<String> set =  new HashSet<String>(16);
		set.add("BLR");
		set.add("CH");
		set.add("DL");
		set.add("AHM");
		set.add("CG");
		set.add(null);
		

	}

}
