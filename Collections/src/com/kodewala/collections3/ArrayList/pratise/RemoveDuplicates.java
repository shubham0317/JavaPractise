package com.kodewala.collections3.ArrayList.pratise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class RemoveDuplicates {

	
	public static void main(String[] args) {
		
		
			ArrayList<Integer> al =  new ArrayList<>(
					Arrays.asList(10, 20, 30, 40, 50, 50)
					);
			
			
			ArrayList<Integer>unique =  new ArrayList<>();
			
			
			
			Iterator <Integer>it =  al.iterator();
			
			while(it.hasNext()) {
				Integer num = it.next();
				
				if(!unique.contains(num) ) {
					unique.add(num);
				}
			}
			
			System.out.println(unique);
		
	}
}
