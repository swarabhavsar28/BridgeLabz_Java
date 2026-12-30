package objectOrientedProgrammingFundamentals.PolymorphismAndEncapsulation;

/*
7. Hospital Patient Management
Abstract class Patient with InPatient and OutPatient subclasses, MedicalRecord interface,
encapsulated records, and polymorphic billing.

Hint =>
Keep diagnosis and medical history private and expose access through MedicalRecord methods.

Explanation =>
Demonstrates healthcare billing polymorphism and encapsulated medical record handling.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HospitalPatientManagementDemo {
    interface MedicalRecord {
        void addRecord(String entry);
        List<String> viewRecords();
    }

    static abstract class Patient implements MedicalRecord {
        private final String patientId;
        private String name;
        private int age;
        private final List<String> records = new ArrayList<>();

        public Patient(String patientId, String name, int age) {
            this.patientId = patientId;
            this.name = name;
            this.age = Math.max(0, age);
        }

        public String getPatientId() { return patientId; }
        public String getName() { return name; }
        public int getAge() { return age; }

        @Override
        public void addRecord(String entry) {
            if (entry != null && !entry.isBlank()) {
                records.add(entry);
            }
        }

        @Override
        public List<String> viewRecords() {
            return Collections.unmodifiableList(records);
        }

        public abstract double calculateBill();

        public void getPatientDetails() {
            System.out.printf("[%s] %s (%d yrs) | Bill: %.2f | Records: %d%n",
                    patientId, name, age, calculateBill(), records.size());
        }
    }

    static class InPatient extends Patient {
        private int daysAdmitted;
        private double dailyRoomRate;

        public InPatient(String patientId, String name, int age, int daysAdmitted, double dailyRoomRate) {
            super(patientId, name, age);
            this.daysAdmitted = Math.max(1, daysAdmitted);
            this.dailyRoomRate = Math.max(0.0, dailyRoomRate);
        }

        @Override
        public double calculateBill() {
            return daysAdmitted * dailyRoomRate + 1500.0;
        }
    }

    static class OutPatient extends Patient {
        private double consultationFee;

        public OutPatient(String patientId, String name, int age, double consultationFee) {
            super(patientId, name, age);
            this.consultationFee = Math.max(0.0, consultationFee);
        }

        @Override
        public double calculateBill() {
            return consultationFee;
        }
    }

    public static void main(String[] args) {
        InPatient p1 = new InPatient("PT-1", "Meera", 29, 3, 3500.0);
        p1.addRecord("Admitted for observation");

        OutPatient p2 = new OutPatient("PT-2", "Kabir", 41, 800.0);
        p2.addRecord("Annual checkup");

        for (Patient p : List.of(p1, p2)) {
            p.getPatientDetails();
        }
    }
}
