package objectOrientedProgrammingFundamentals.Inheritance;

/*
Assisted Problem 3: Vehicle and Transport System
Design a Vehicle superclass with Car, Truck, and Motorcycle subclasses, storing them in a
Vehicle[] array to demonstrate polymorphism.

Hint =>
Define maxSpeed and fuelType in Vehicle, add unique fields in each subclass, and override
displayInfo() with @Override.

Explanation =>
Demonstrates runtime polymorphism by iterating over a Vehicle[] array and invoking each
subclass's specialized displayInfo().

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class VehicleTransportDemo {
    static class Vehicle {
        private int maxSpeed;
        private String fuelType;

        public Vehicle(int maxSpeed, String fuelType) {
            this.maxSpeed = Math.max(0, maxSpeed);
            this.fuelType = fuelType;
        }

        public void displayInfo() {
            System.out.printf("Max Speed: %d km/h | Fuel: %s", maxSpeed, fuelType);
        }
    }

    static class Car extends Vehicle {
        private int seatCapacity;

        public Car(int maxSpeed, String fuelType, int seatCapacity) {
            super(maxSpeed, fuelType);
            this.seatCapacity = Math.max(1, seatCapacity);
        }

        @Override
        public void displayInfo() {
            System.out.print("[Car] ");
            super.displayInfo();
            System.out.println(" | Seats: " + seatCapacity);
        }
    }

    static class Truck extends Vehicle {
        private double payloadTons;

        public Truck(int maxSpeed, String fuelType, double payloadTons) {
            super(maxSpeed, fuelType);
            this.payloadTons = Math.max(0.0, payloadTons);
        }

        @Override
        public void displayInfo() {
            System.out.print("[Truck] ");
            super.displayInfo();
            System.out.printf(" | Payload: %.1f tons%n", payloadTons);
        }
    }

    static class Motorcycle extends Vehicle {
        private boolean hasSidecar;

        public Motorcycle(int maxSpeed, String fuelType, boolean hasSidecar) {
            super(maxSpeed, fuelType);
            this.hasSidecar = hasSidecar;
        }

        @Override
        public void displayInfo() {
            System.out.print("[Motorcycle] ");
            super.displayInfo();
            System.out.println(" | Has Sidecar: " + hasSidecar);
        }
    }

    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Car(180, "Petrol", 5),
                new Truck(110, "Diesel", 12.5),
                new Motorcycle(160, "Petrol", false)
        };

        for (Vehicle v : fleet) {
            v.displayInfo();
        }
    }
}
