package com.kodewala.collections14.failSafe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver {

	public static void main(String[] args) {
		
		
		//This one of Fail safe collection
		//java 1.5 feature 
		CopyOnWriteArrayList<String> cl = new CopyOnWriteArrayList<String>();
		cl.add("Delhi");
		cl.add("Bengaluru");
		cl.add("Chennai"); 
		cl.add("Hyderbad");
		
		Iterator<String> it = cl.iterator();
		while(it.hasNext()) {
			String element = it.next();
			cl.add("Mumbai");
		}
		
		System.out.println(cl);
	}
}
