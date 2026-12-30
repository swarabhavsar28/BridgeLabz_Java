package objectOrientedProgrammingFundamentals.PolymorphismAndEncapsulation;

/*
3. Vehicle Rental System
Abstract class Vehicle with Car, Bike, and Truck subclasses, Insurable interface,
encapsulation of policy numbers, and polymorphic cost calculation.

Hint =>
Keep policyNumber private inside each insurable vehicle and expose only masked/summary details.

Explanation =>
Combines rental pricing polymorphism with encapsulated insurance contracts.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.List;

public class VehicleRentalSystemDemo {
    interface Insurable {
        double calculateInsurance();
        String getInsuranceDetails();
    }

    static abstract class Vehicle {
        private final String vehicleNumber;
        private String type;
        private double rentalRate;

        public Vehicle(String vehicleNumber, String type, double rentalRate) {
            this.vehicleNumber = vehicleNumber;
            this.type = type;
            setRentalRate(rentalRate);
        }

        public String getVehicleNumber() { return vehicleNumber; }
        public String getType() { return type; }
        public double getRentalRate() { return rentalRate; }
        public void setRentalRate(double rentalRate) {
            if (rentalRate < 0.0) {
                throw new IllegalArgumentException("Rental rate cannot be negative.");
            }
            this.rentalRate = rentalRate;
        }

        public abstract double calculateRentalCost(int days);
    }

    static class Car extends Vehicle implements Insurable {
        private final String policyNumber;

        public Car(String vehicleNumber, double rentalRate, String policyNumber) {
            super(vehicleNumber, "Car", rentalRate);
            this.policyNumber = policyNumber;
        }

        @Override
        public double calculateRentalCost(int days) {
            return getRentalRate() * Math.max(0, days);
        }

        @Override
        public double calculateInsurance() {
            return 500.0;
        }

        @Override
        public String getInsuranceDetails() {
            return "Car Policy ****" + policyNumber.substring(Math.max(0, policyNumber.length() - 4));
        }
    }

    static class Bike extends Vehicle implements Insurable {
        private final String policyNumber;

        public Bike(String vehicleNumber, double rentalRate, String policyNumber) {
            super(vehicleNumber, "Bike", rentalRate);
            this.policyNumber = policyNumber;
        }

        @Override
        public double calculateRentalCost(int days) {
            return getRentalRate() * Math.max(0, days) * 0.9;
        }

        @Override
        public double calculateInsurance() {
            return 150.0;
        }

        @Override
        public String getInsuranceDetails() {
            return "Bike Policy ****" + policyNumber.substring(Math.max(0, policyNumber.length() - 4));
        }
    }

    static class Truck extends Vehicle {
        public Truck(String vehicleNumber, double rentalRate) {
            super(vehicleNumber, "Truck", rentalRate);
        }

        @Override
        public double calculateRentalCost(int days) {
            return getRentalRate() * Math.max(0, days) * 1.25;
        }
    }

    public static void main(String[] args) {
        int days = 3;
        List<Vehicle> vehicles = List.of(
                new Car("TN-01-CA-1001", 2000.0, "POL-CAR-9988"),
                new Bike("TN-01-BK-2002", 600.0, "POL-BIK-1122"),
                new Truck("TN-01-TR-3003", 4000.0)
        );

        for (Vehicle v : vehicles) {
            double rental = v.calculateRentalCost(days);
            double insurance = (v instanceof Insurable ins) ? ins.calculateInsurance() : 0.0;
            String insInfo = (v instanceof Insurable ins) ? ins.getInsuranceDetails() : "No Policy";
            System.out.printf("%s (%s): Rental=%.2f | Insurance=%.2f (%s)%n",
                    v.getType(), v.getVehicleNumber(), rental, insurance, insInfo);
        }
    }
}
