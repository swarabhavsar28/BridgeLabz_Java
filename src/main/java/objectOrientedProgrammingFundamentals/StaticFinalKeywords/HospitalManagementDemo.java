package objectOrientedProgrammingFundamentals.StaticFinalKeywords;

/*
Sample Program 7: Hospital Management System
Demonstrate static hospitalName & getTotalPatients(), this in constructor, final patientID,
and instanceof check before displaying details.

Hint =>
Count admitted patients in a static counter, keep patientID final, and check instanceof Patient.

Explanation =>
Models a Patient record with shared hospital metadata, immutable patientID, and safe
instanceof reporting.

* Author: Swara Bhavsar
* Date: 29-12-2026
*/
public class HospitalManagementDemo {
    static class Patient {
        private static String hospitalName = "Apollo Care Hospital";
        private static int totalPatients = 0;

        private final String patientID;
        private String name;
        private int age;
        private String ailment;

        public Patient(String name, int age, String ailment, String patientID) {
            this.name = name;
            this.age = Math.max(0, age);
            this.ailment = ailment;
            this.patientID = patientID;
            totalPatients++;
        }

        public static int getTotalPatients() {
            return totalPatients;
        }

        public static void displayIfPatient(Object candidate) {
            if (candidate instanceof Patient patient) {
                System.out.printf("[%s] ID: %s | Name: %s | Age: %d | Ailment: %s%n",
                        hospitalName, patient.patientID, patient.name, patient.age, patient.ailment);
            } else {
                System.out.println("Object is not a Patient instance.");
            }
        }
    }

    public static void main(String[] args) {
        Patient p1 = new Patient("Kabir", 34, "Seasonal Flu", "PAT-901");
        Patient.displayIfPatient(p1);
        System.out.println("Total Patients Admitted: " + Patient.getTotalPatients());
    }
}

