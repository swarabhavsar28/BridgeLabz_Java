package objectOrientedProgrammingFundamentals.StaticFinalKeywords;

/*
Sample Program 6: Vehicle Registration System
Demonstrate static registrationFee & updateRegistrationFee(), this in constructor, final
registrationNumber, and instanceof check before displaying details.

Hint =>
Keep registrationNumber final, update registrationFee via static method, and guard display.

Explanation =>
Demonstrates vehicle registration records with shared fee updates, immutable plate number,
and instanceof validation.

* Author: Swara Bhavsar
* Date: 29-12-2026
*/
public class VehicleRegistrationSystemDemo {
    static class Vehicle {
        private static double registrationFee = 2500.0;

        private final String registrationNumber;
        private String ownerName;
        private String vehicleType;

        public Vehicle(String ownerName, String vehicleType, String registrationNumber) {
            this.ownerName = ownerName;
            this.vehicleType = vehicleType;
            this.registrationNumber = registrationNumber;
        }

        public static void updateRegistrationFee(double newFee) {
            registrationFee = Math.max(0.0, newFee);
        }

        public static void displayIfVehicle(Object candidate) {
            if (candidate instanceof Vehicle vehicle) {
                System.out.printf("Reg#: %s | Owner: %s | Type: %s | Fee: %.2f%n",
                        vehicle.registrationNumber, vehicle.ownerName, vehicle.vehicleType, registrationFee);
            } else {
                System.out.println("Object is not a Vehicle instance.");
            }
        }
    }

    public static void main(String[] args) {
        Vehicle car = new Vehicle("Meera", "Hatchback", "TN-19-AB-4521");
        Vehicle.displayIfVehicle(car);
        Vehicle.updateRegistrationFee(3200.0);
        Vehicle.displayIfVehicle(car);
    }
}