package com.kodewala.collections10.comparableClass.HospitalPQM;

import java.util.Set;
import java.util.TreeSet;

public class HospitalQueueManager {

	private final Set<Patient> patients = new TreeSet<>();
	
	public void registerPatient(Patient patient) throws PatientAlreadyExists {
		if(patient ==  null) {
			throw new IllegalArgumentException("Patient is null");
		}
		
		
		for (Patient p : patients) {
            if (p.getPatientId() == patient.getPatientId()) {
                throw new PatientAlreadyExists(
                    "Patient already exists with ID: " + patient.getPatientId()
                );
            }
        }
		
		if (patients.add(patient)) {
            System.out.println("Patient registered successfully");
        }
	}
	
	public void removePatient(int patientId) throws PatientNotFoundException {
		Patient foundPatient = null;

	    for(Patient p : patients) {
	        if(p.getPatientId() == patientId) {
	            foundPatient = p;
	            break;
	        }
	    }
		
	    if(foundPatient == null) {
	        throw new PatientNotFoundException("Patient not found");
	    }

	    patients.remove(foundPatient);

	    System.out.println("Patient removed successfully");

	}
	
	public void displayAllPatients() {
		
		if(patients.isEmpty()) {
			System.out.println("No any Patient exists");
			return;
		}
		
		for(Patient p : patients) {
			System.out.println(p);
		}
	}
	
	public void getHighestPriorityPatient() {
		if(patients.isEmpty()) {
			System.out.println("No any Patient exists");
			return;
		}
		
		
		for(Patient p: patients) {
			if(p.getPriority() == 3) {
				System.out.println("Patient with higest priority: " + p);
			}
		}
		
	}
	
	public void getTotalPatients() {
		if(patients.isEmpty()) {
			System.out.println("No any Patient exists");
			return;
		}
		
		System.out.println("Total number of patients are: " + patients.size());
	}
	
	 public Patient searchPatient(int patientId) {

	        for (Patient p : patients) {
	            if (p.getPatientId() == patientId) {
	                return p;
	            }
	        }

	        return null;
	    }
}
