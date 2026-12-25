package com.kodewala.collections13Iterator;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapDriver {

	
	public static void main(String[] args) {
		
		
		Map<String, String> cities = new HashMap<>();
		
		cities.put("BLR", "KA");
		cities.put("HYD", "TEL");
		cities.put("CH", "TN");
		cities.put("MUMBAI", "MH");
		
		
		Set<Entry<String, String>> set = cities.entrySet();
		
		Iterator<Entry<String, String>> itr = set.iterator();
		
		while(itr.hasNext()) {
			
			Entry<String, String> entries = itr.next();
			
			System.out.println(entries.getKey() + " : " + entries.getValue());
		}
	}
}
