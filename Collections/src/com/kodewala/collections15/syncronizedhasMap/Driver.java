package com.kodewala.collections15.syncronizedhasMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Driver {

	public static void main(String[] args) {
		Map<String, Integer> map = new HashMap<>();
		map.put("Iphone 18", 180000);
		map.put("LG1234", 10000);
		map.put("SonyExperia", 200000);
		map.put("SamsungS26", 180000);
		 
		
		//Things will be done one by one
		Map <String, Integer> map2 = Collections.synchronizedMap(map);
		
		map.put("Iphone 18", 160000);  //Updating the price 
		System.out.println(map.get("Iphone 18")); //holding till price is ones updated
		
		

/*
 * ConcurrentHashMap was introduced in Java 1.5.
 *
 * Before Java 8:
 *
 * Segment -> ConcurrentHashMap was divided into multiple segments.
 * Each segment had its own lock.
 *
 * Multiple threads could work on different segments simultaneously.
 * But only one thread could modify a particular segment at a time.
 *
 * From Java 8 onwards:
 *
 * The segment-based locking mechanism was removed.
 * ConcurrentHashMap introduced CAS (Compare-And-Swap)
 * along with synchronized locking.
 *
 * CAS -> Compare-And-Swap
 *
 * Suppose there are two threads:
 *
 * Initial value = 20
 *
 * Thread 1 wants to update 20 to 30.
 * Thread 2 wants to update 20 to 40.
 *
 * Both threads expect the current value to be 20.
 *
 * 1st thread:
 * Expected value = 20
 * New value = 30
 *
 * If the actual value is still 20, CAS updates it to 30.
 *
 * 2nd thread:
 * Expected value = 20
 * New value = 40
 *
 * But now the actual value is 30.
 * So CAS fails because the expected value (20)
 * does not match the actual value (30).
 *
 * The second thread can retry the operation using the updated value.
 *
 * Important:
 * CAS is an atomic operation. It does not simply provide
 * a copy of the previous value.
 */

	}
}
