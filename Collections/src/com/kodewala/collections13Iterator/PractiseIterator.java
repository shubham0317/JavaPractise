package com.kodewala.collections13Iterator;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class PractiseIterator {

	public static void main(String[] args) {
		
		Map<String, String> map = new HashMap<>();
		map.put("101", "Shubham");
		map.put("102", "Vikas");
		map.put("103", "Amitesh");
		map.put("104", "Ankan");
		map.put("105", "Deepti");
		
	
		Set<Entry<String, String>> set = map.entrySet();
		
	}
}
