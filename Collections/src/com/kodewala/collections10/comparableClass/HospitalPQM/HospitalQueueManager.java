
package com.kodewala.collections10.comparableClass.HospitalPQM;

import java.util.Iterator;
import java.util.TreeSet;

public class HospitalQueueManager {

    private final TreeSet<Patient> patients = new TreeSet<>();

    // 1. Register Patient
    public void registerPatient(Patient patient)
            throws PatientAlreadyExists {

        if (patient == null) {
            throw new IllegalArgumentException("Patient is null");
        }

        // Reuse searchPatient()
        if (searchPatient(patient.getPatientId()) != null) {
            throw new PatientAlreadyExists(
                "Patient already exists with ID: " + patient.getPatientId()
            );
        }

        if (patients.add(patient)) {
            System.out.println("Patient registered successfully");
        }
    }

    // 2. Search Patient
    public Patient searchPatient(int patientId) {

        for (Patient p : patients) {
            if (p.getPatientId() == patientId) {
                return p;
            }
        }

        return null;
    }

    // 3. Remove Patient
    public void removePatient(int patientId)
            throws PatientNotFoundException {

        Patient foundPatient = searchPatient(patientId);

        if (foundPatient == null) {
            throw new PatientNotFoundException(
                "No patient exists with ID: " + patientId
            );
        }

        patients.remove(foundPatient);

        System.out.println("Patient removed successfully");
    }

    // 4. Display All Patients
    public void displayAllPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients exist");
            return;
        }

        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    // 5. Get Highest Priority Patient
    public Patient getHighestPriorityPatient() {

        if (patients.isEmpty()) {
            return null;
        }

        return patients.first();
    }

    // 6. Get Total Patients
    public int getTotalPatients() {
        return patients.size();
    }

    // 7. Get Patients By Priority
    public void getPatientsByPriority(int priority) {

        boolean found = false;

        for (Patient p : patients) {

            if (p.getPriority() == priority) {
                System.out.println(p);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No patients found with priority: " + priority
            );
        }
    }

    // 8. Display Patients In Reverse Order
    public void displayPatientsInReverseOrder() {

        if (patients.isEmpty()) {
            System.out.println("No patients exist");
            return;
        }

        Iterator<Patient> iterator = patients.descendingIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
