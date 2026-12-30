package objectOrientedProgrammingFundamentals.JavaConstructors.Level1;

/*
Level 1 - 6. Car Rental System
Create a CarRental class with attributes customerName, carModel, and rentalDays. Add
constructors to initialize rental details and calculate total cost.

Hint =>
Encapsulate daily rate calculation in a private helper method.

Explanation =>
Demonstrates constructor initialization and total rental cost calculation.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class CarRentalSystemDemo {
    static class CarRental {
        private static final double DAILY_RATE = 1800.0;
        private String customerName;
        private String carModel;
        private int rentalDays;

        public CarRental(String customerName, String carModel, int rentalDays) {
            this.customerName = customerName;
            this.carModel = carModel;
            this.rentalDays = Math.max(1, rentalDays);
        }

        private double calculateTotalCost() {
            return rentalDays * DAILY_RATE;
        }

        public void displayRentalSummary() {
            System.out.printf("Customer: %s | Car: %s | Days: %d | Total: %.2f%n",
                    customerName, carModel, rentalDays, calculateTotalCost());
        }
    }

    public static void main(String[] args) {
        CarRental rental = new CarRental("Neha", "Honda City", 4);
        rental.displayRentalSummary();
    }
}