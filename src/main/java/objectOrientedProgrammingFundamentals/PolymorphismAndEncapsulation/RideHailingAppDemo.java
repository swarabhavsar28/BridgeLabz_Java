package objectOrientedProgrammingFundamentals.PolymorphismAndEncapsulation;

/*
8. Ride-Hailing Application
Abstract class Vehicle with Car, Bike, and Auto subclasses, GPS interface, encapsulated
driver/location data, and polymorphic fare calculation.

Hint =>
Compute fares dynamically via calculateFare(distance) and track location through GPS.

Explanation =>
Demonstrates ride-hailing fare polymorphism paired with GPS location tracking.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.List;

public class RideHailingAppDemo {
    interface GPS {
        String getCurrentLocation();
        void updateLocation(String newLocation);
    }

    static abstract class Vehicle implements GPS {
        private final String vehicleId;
        private String driverName;
        private double ratePerKm;
        private String currentLocation = "Potheri";

        public Vehicle(String vehicleId, String driverName, double ratePerKm) {
            this.vehicleId = vehicleId;
            this.driverName = driverName;
            this.ratePerKm = Math.max(0.0, ratePerKm);
        }

        public String getVehicleId() { return vehicleId; }
        public String getDriverName() { return driverName; }
        public double getRatePerKm() { return ratePerKm; }

        @Override
        public String getCurrentLocation() { return currentLocation; }

        @Override
        public void updateLocation(String newLocation) {
            if (newLocation != null && !newLocation.isBlank()) {
                this.currentLocation = newLocation;
            }
        }

        public abstract double calculateFare(double distanceKm);

        public void getVehicleDetails(double distanceKm) {
            System.out.printf("[%s] Driver: %s | Loc: %s | Fare (%.1f km): %.2f%n",
                    vehicleId, driverName, currentLocation, distanceKm, calculateFare(distanceKm));
        }
    }

    static class Car extends Vehicle {
        public Car(String vehicleId, String driverName, double ratePerKm) { super(vehicleId, driverName, ratePerKm); }
        @Override public double calculateFare(double distanceKm) { return 50.0 + distanceKm * getRatePerKm(); }
    }

    static class Bike extends Vehicle {
        public Bike(String vehicleId, String driverName, double ratePerKm) { super(vehicleId, driverName, ratePerKm); }
        @Override public double calculateFare(double distanceKm) { return 15.0 + distanceKm * getRatePerKm(); }
    }

    static class Auto extends Vehicle {
        public Auto(String vehicleId, String driverName, double ratePerKm) { super(vehicleId, driverName, ratePerKm); }
        @Override public double calculateFare(double distanceKm) { return 30.0 + distanceKm * getRatePerKm(); }
    }

    public static void main(String[] args) {
        Car car = new Car("CAB-1", "Suresh", 18.0);
        Bike bike = new Bike("BIK-2", "Arjun", 8.0);
        Auto auto = new Auto("AUT-3", "Mani", 12.0);

        car.updateLocation("Guindy");
        for (Vehicle v : List.of(car, bike, auto)) {
            v.getVehicleDetails(12.5);
        }
    }
}
