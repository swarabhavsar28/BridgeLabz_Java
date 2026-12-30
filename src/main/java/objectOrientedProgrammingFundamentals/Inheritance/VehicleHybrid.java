package objectOrientedProgrammingFundamentals.Inheritance;

/*
Hybrid Inheritance - Sample Problem 2: Vehicle Management System
Vehicle superclass extended by ElectricVehicle (charge()) and PetrolVehicle implementing
Refuelable (refuel()).

Hint =>
Attach Refuelable only to PetrolVehicle so ElectricVehicle isn't forced to implement refuel().

Explanation =>
Demonstrates selective capability composition via interfaces alongside class inheritance.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class VehicleHybrid {
    interface Refuelable {
        void refuel();
    }

    static class Vehicle {
        private int maxSpeed;
        private String model;

        public Vehicle(int maxSpeed, String model) {
            this.maxSpeed = Math.max(0, maxSpeed);
            this.model = model;
        }

        public int getMaxSpeed() { return maxSpeed; }
        public String getModel() { return model; }
    }

    static class ElectricVehicle extends Vehicle {
        public ElectricVehicle(int maxSpeed, String model) {
            super(maxSpeed, model);
        }

        public void charge() {
            System.out.println(getModel() + " (max " + getMaxSpeed() + " km/h) is charging battery.");
        }
    }

    static class PetrolVehicle extends Vehicle implements Refuelable {
        public PetrolVehicle(int maxSpeed, String model) {
            super(maxSpeed, model);
        }

        @Override
        public void refuel() {
            System.out.println(getModel() + " (max " + getMaxSpeed() + " km/h) is refueling with petrol.");
        }
    }

    public static void main(String[] args) {
        ElectricVehicle ev = new ElectricVehicle(200, "Tata Nexon EV");
        PetrolVehicle pv = new PetrolVehicle(180, "Honda City");

        ev.charge();
        pv.refuel();
    }
}
