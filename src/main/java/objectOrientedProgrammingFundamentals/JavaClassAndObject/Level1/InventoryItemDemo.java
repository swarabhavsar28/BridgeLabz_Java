package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level1;

/*
Level 1 - 4. Program to Track Inventory of Items
Create an Item class with attributes itemCode, itemName, and price. Add a method to display
item details and calculate the total cost for a given quantity.

Hint =>
Encapsulate itemCode, itemName, and price; add calculateTotalCost(int quantity) and displayDetails().

Explanation =>
Represents an inventory item with guarded pricing and computes total cost for requested quantities.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for Inventory Item tracking
public class InventoryItemDemo {
    // Encapsulated Item model
    static class Item {
        private String itemCode; // Unique item SKU/code
        private String itemName; // Item display name
        private double price; // Unit price

        public Item(String itemCode, String itemName, double price) {
            this.itemCode = itemCode; // Assign code
            this.itemName = itemName; // Assign name
            setPrice(price); // Validate price
        }

        public String getItemCode() { return itemCode; } // Read itemCode
        public void setItemCode(String itemCode) { this.itemCode = itemCode; } // Update itemCode
        public String getItemName() { return itemName; } // Read itemName
        public void setItemName(String itemName) { this.itemName = itemName; } // Update itemName
        public double getPrice() { return price; } // Read price

        public void setPrice(double price) {
            if (price < 0.0) { // Reject negative unit price
                throw new IllegalArgumentException("Price cannot be negative."); // Guard error
            }
            this.price = price; // Assign price
        }

        public double calculateTotalCost(int quantity) {
            if (quantity < 0) { // Reject negative quantity
                throw new IllegalArgumentException("Quantity cannot be negative."); // Guard error
            }
            return price * quantity; // Compute total cost
        }

        public void displayDetails() {
            System.out.println("Item Code: " + itemCode); // Print code
            System.out.println("Item Name: " + itemName); // Print name
            System.out.printf("Price    : %.2f%n", price); // Print unit price
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Item item = new Item("ITM-01", "USB-C Hub", 1499.0); // Create Item instance
        item.displayDetails(); // Display details
        System.out.printf("Total Cost (qty 3): %.2f%n", item.calculateTotalCost(3)); // Display total cost
    }
}
