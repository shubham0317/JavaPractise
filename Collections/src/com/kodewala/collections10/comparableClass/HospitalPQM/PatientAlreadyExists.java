package com.kodewala.collections10.comparableClass.HospitalPQM;

public class PatientAlreadyExists extends Exception{

	private static final long serialVersionUID = 1L;
	
	public PatientAlreadyExists(String msg) {
		super(msg);
	}

}
