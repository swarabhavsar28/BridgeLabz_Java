package objectOrientedProgrammingFundamentals.JavaConstructors.InstanceVsClass;

/*
Instance vs Class - 3. Vehicle Registration
Create a Vehicle class with ownerName, vehicleType, and static registrationFee, plus
displayVehicleDetails() and updateRegistrationFee().

Hint =>
Keep registrationFee static so updates apply to all vehicles.

Explanation =>
Demonstrates shared static fee management alongside per-vehicle attributes.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class VehicleRegistrationDemo {
    static class Vehicle {
        private String ownerName;
        private String vehicleType;
        private static double registrationFee = 2500.0;

        public Vehicle(String ownerName, String vehicleType) {
            this.ownerName = ownerName;
            this.vehicleType = vehicleType;
        }

        public void displayVehicleDetails() {
            System.out.printf("Owner: %s | Type: %s | Fee: %.2f%n",
                    ownerName, vehicleType, registrationFee);
        }

        public static void updateRegistrationFee(double newFee) {
            registrationFee = Math.max(0.0, newFee);
        }
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("Siddharth", "Sedan");
        v1.displayVehicleDetails();
        Vehicle.updateRegistrationFee(3000.0);
        v1.displayVehicleDetails();
    }
}