package com.kodewala.collections11MAP.HASHmap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Driver
{
	
	public static void main(String[] args) {
		
		Set<String> set =  new HashSet<>();
		
		/*
		 * Internally Uses map.put(key, value)
		 * ("XYZ", dummyObject)  to be specific dummyObject is PRESENT 
		 */
		set.add("xyz");  
		
		HashMap<String, String>  map =  new HashMap<>();
		map.put("KA", "BLR");
		map.put("TN", "CH");
		map.put("TEL", "HYD");
		map.put("AP", "VPT");
		map.put("GJ", "GandhiNagar1");
		map.put("GJ", "GandhiNagar2");
		map.put("PB", "CG");
		map.put("HR", "CG");
		
		System.out.println(map);
		
	}

	
	
	
}
