package com.kodewala.collections10.comparableClass.HospitalPQM;

public class HoapitalMain {

	public static void main(String[] args){
		
		HospitalQueueManager manager = new HospitalQueueManager();
		
		try {
			manager.registerPatient(new Patient(101, "Shubham", 1, 23));
			manager.registerPatient(new Patient(106, "Shubham", 1, 23));
			manager.registerPatient(new Patient(102, "Amit", 1, 45));
		    manager.registerPatient(new Patient(103, "Priya", 1, 60));
		    manager.registerPatient(new Patient(104, "Raj", 3, 30));
		    manager.registerPatient(new Patient(105, "Neha", 2, 40));
		    //manager.registerPatient(null);
			
		} catch (PatientAlreadyExists e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
			e.printStackTrace();
			
		}
		
	
		manager.displayAllPatients();
		
		System.out.println("-----------------------------");
		
		System.out.println(manager.searchPatient(105));
		
       System.out.println("-----------------------------");
		
       try {
		manager.removePatient(101);
	} catch (PatientNotFoundException e) {
		System.out.println(e.getMessage());
		
		e.printStackTrace();
	}
       System.out.println("-----------------------------");
		
	}
}
