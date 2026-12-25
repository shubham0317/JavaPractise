package com.kodewala.revision.oops.constructor;

public class Singleton {

	public static Singleton instance;
	
	private Singleton() {
		System.out.println("Singleton object created..");
	}
	
	
	public static Singleton getInstance() {
		
		if(instance == null) {
			instance  = new Singleton();
		} else {
			System.out.println("Already created..");
		}
		return instance;
	}
}
