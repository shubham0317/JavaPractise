package com.kodewala.collections10.comparableClass.HospitalPQM;

public class Patient implements Comparable<Patient> {

	private int patientId;
	private String patientName;
	private int priority;
	private int age;
	
	
	
	public Patient(int patientId, String patientName, int priority, int age) {
		super();
		setPatientId(patientId);
		setPatientName(patientName);
		setPriority(priority); 
		setAge(age);
	}
	
	
	public int getPatientId() {
		return patientId;
	}
	public void setPatientId(int patientId) {
		if(priority < 1 || priority > 3) {
		    throw new IllegalArgumentException("Priority must be between 1 and 3");
		}
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		if(patientName == null || patientName.isBlank()) {
	        throw new IllegalArgumentException("Invalid patient name");
	    }
		
		this.patientName = patientName;
	}
	public int getPriority() {
		return priority;
	}
	public void setPriority(int priority) {
		if(priority <= 0) {
			throw new IllegalArgumentException("Priortiy Can't be Zero or Negative...");
		}
		this.priority = priority;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if(age <= 0) {
			throw new IllegalArgumentException("Invalid Age..");
		}
		this.age = age;
	}
	
	@Override
	public int compareTo(Patient p) {
		int priorityResult = Integer.compare(this.priority, p.priority);
		
		if(priorityResult != 0) {
			return priorityResult;
		}
		
		int ageResult = Integer.compare(p.age, this.age);
		
		if(ageResult != 0) {
			return ageResult;
		}
		
		return Integer.compare(this.patientId, p.patientId);
		
	}
	
	@Override
	public int hashCode() {
		return Integer.hashCode(patientId);
	}
	
	@Override
	public boolean equals(Object o) {
		
		if(this == o) {
	        return true;
	    }

	    if(o == null || getClass() != o.getClass()) {
	        return false;
	    }

		Patient p = (Patient)o;
		return this.patientId == p.patientId;
	}


	@Override
	public String toString() {
		return "Patient [patientId=" + patientId + ", patientName=" + patientName + ", priority=" + priority + ", age="
				+ age + "]";
	}
	
	
	
}
