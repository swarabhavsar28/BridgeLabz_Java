package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level1;

/*
Level 1 - 5. Program to Handle Mobile Phone Details
Create a MobilePhone class with attributes brand, model, and price. Add a method to display all
the details of the phone.

Hint =>
Encapsulate brand, model, and price using private fields, constructor, getters/setters, and displayDetails().

Explanation =>
Demonstrates object modeling for a mobile phone with encapsulated attributes and formatted output.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for MobilePhone Details demonstration
public class MobilePhoneDetailsDemo {
    // Encapsulated MobilePhone model
    static class MobilePhone {
        private String brand; // Phone brand
        private String model; // Phone model
        private double price; // Retail price

        public MobilePhone(String brand, String model, double price) {
            this.brand = brand; // Assign brand
            this.model = model; // Assign model
            setPrice(price); // Validate price
        }

        public String getBrand() { return brand; } // Read brand
        public void setBrand(String brand) { this.brand = brand; } // Update brand
        public String getModel() { return model; } // Read model
        public void setModel(String model) { this.model = model; } // Update model
        public double getPrice() { return price; } // Read price

        public void setPrice(double price) {
            if (price < 0.0) { // Reject negative price
                throw new IllegalArgumentException("Price cannot be negative."); // Guard error
            }
            this.price = price; // Assign price
        }

        public void displayDetails() {
            System.out.println("Brand: " + brand); // Print brand
            System.out.println("Model: " + model); // Print model
            System.out.printf("Price: %.2f%n", price); // Print price
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        MobilePhone phone = new MobilePhone("Samsung", "Galaxy S25", 79999.0); // Create phone instance
        phone.displayDetails(); // Display details
    }
}