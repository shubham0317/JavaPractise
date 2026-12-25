package com.kodewala.collections14.concurrentmodificationexception;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Driver {

	public static void main(String[] args) {
		
		/*
		 * FailFast --> If you are trying to remove/add the element while collection is being
		 * iterated(Structural changes) --> it will throw ConcurrentModificationException that is called fail fast exception
		 * 
		 * 
		 */
		
		
		List<String> list = new ArrayList<String>();
		list.add("Delhi");
		list.add("Bengaluru");
		list.add("Gurugram");
		list.add("Ahemadabad");  //Internaly it will chech like that modCount  and expectedModcount
		
		
		/*
		 * Modcount - give how many modification
		 * ExpectedmodCount 
		 * In our case -> after adding ahmeadabad modcount is 4 and expectedmodcount = 4
		 * later we tried to change to modify using iterator so modcount increased to 5 and 
		 * expected was 4 so that's how it works
		 * 
		 */
		
		Iterator <String> itr = list.iterator();
	    
		while(itr.hasNext()) {
			
			String element = itr.next();
			list.remove(2);
			System.out.println(element);
		}
		
	}
}
