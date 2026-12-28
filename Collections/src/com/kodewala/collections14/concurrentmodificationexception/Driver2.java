package com.kodewala.collections14.concurrentmodificationexception;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map.Entry;

public class Driver2 {

	public static void main(String[] args) {
		
		Map<Integer, String> employees = new HashMap<>();

        employees.put(1, "Rahul");
        employees.put(2, "Amit");
        employees.put(3, "Shubham");
        employees.put(4, "Vikram");
        
        Set<Entry<Integer, String>> set = employees.entrySet();
        
        for(Entry<Integer, String> e: set) {
        	System.out.println("Key: " + e.getKey() + ", Value: " + e.getValue());
        	
//        	 if (e.getKey() == 2) {
//                employees.put(5, "uk");
//             }
        }
        
        
        //Using concurrent HashMap
        
        Map<Integer, String> employees2 = new ConcurrentHashMap<>();

        employees2.put(1, "Rahul");
        employees2.put(2, "Amit");
        employees2.put(3, "Shubham");
        employees2.put(4, "Vikram");
        
        for(Map.Entry<Integer, String> e : employees2.entrySet()) {
        	
        	System.out.println(
                    "Key: " + e.getKey() + ", Value: " + e.getValue()
                );
        	
        	if (e.getKey() == 2) {
                employees2.put(5, "Rohit");
            }

        }

        System.out.println("Final Map: " + employees2);
	}
}
