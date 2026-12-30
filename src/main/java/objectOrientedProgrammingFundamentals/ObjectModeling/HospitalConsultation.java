package objectOrientedProgrammingFundamentals.ObjectModeling;

/*
Self Problem 3: Hospital, Doctors, and Patients (Association and Communication)
Model many-to-many consultation associations between Doctor and Patient with consult().

Hint =>
Record consultations in both objects during consult() so history stays consistent.

Explanation =>
Demonstrates object communication and multi-party association in a hospital domain.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.List;

public class HospitalConsultation {
    static class Patient {
        private final String name;
        private final List<Doctor> doctors = new ArrayList<>();

        public Patient(String name) {
            this.name = name;
        }

        public String getName() { return name; }

        void recordDoctor(Doctor doctor) {
            if (!doctors.contains(doctor)) {
                doctors.add(doctor);
            }
        }
    }

    static class Doctor {
        private final String name;
        private final String specialty;
        private final List<Patient> patients = new ArrayList<>();

        public Doctor(String name, String specialty) {
            this.name = name;
            this.specialty = specialty;
        }

        public String getName() { return name; }

        public void consult(Patient patient, String notes) {
            if (!patients.contains(patient)) {
                patients.add(patient);
            }
            patient.recordDoctor(this);
            System.out.println("Consultation: Dr. " + name + " (" + specialty + ") -> "
                    + patient.getName() + " | Notes: " + notes);
        }
    }

    static class Hospital {
        private final String name;
        private final List<Doctor> doctors = new ArrayList<>();
        private final List<Patient> patients = new ArrayList<>();

        public Hospital(String name) {
            this.name = name;
        }

        public void registerDoctor(Doctor d) { doctors.add(d); }
        public void registerPatient(Patient p) { patients.add(p); }
    }

    public static void main(String[] args) {
        Hospital hospital = new Hospital("Metro Care");
        Doctor d1 = new Doctor("Nair", "Cardiology");
        Doctor d2 = new Doctor("Sen", "General Medicine");
        Patient p1 = new Patient("Kabir");

        hospital.registerDoctor(d1);
        hospital.registerDoctor(d2);
        hospital.registerPatient(p1);

        d1.consult(p1, "Routine ECG normal");
        d2.consult(p1, "Vitamin D supplement");
    }
}
