package com.kodewala.collections6.Set.HashSet.ovms;

import java.util.HashSet;
import java.util.Iterator;

public class VisitorManager {

	private HashSet<Visitor> visitors = new HashSet<>();
	
	
	public void registerVisitor(Visitor visitor) throws VisitorAlreadyExistsException {
		
		if(visitor == null) {
			throw new  IllegalArgumentException("Need to pass Visitor Object only..!");
		}
		
		if(visitors.add(visitor)) {
			System.out.println("User Registered Successfully! ");
		} else {
			throw new VisitorAlreadyExistsException("Visitor is Already Present! ");
		}
	}
	
	public Visitor searchVisitor(String visitorId) {
		
		if(visitorId == null || visitorId.isBlank()) {
			throw new IllegalArgumentException("It cannot be null or blank");
		}
		
		
		for(Visitor v: visitors) {
			if(v.getVisitorId().equals(visitorId)) {
				return v;
			}
		} 
		
		return null;
		
	}
}
