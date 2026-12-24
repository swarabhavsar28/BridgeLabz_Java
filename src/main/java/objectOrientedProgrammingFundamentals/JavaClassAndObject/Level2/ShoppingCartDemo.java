package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level2;

/*
Level 2 - 5. Program to Simulate a Shopping Cart
Create a CartItem class with attributes itemName, price, and quantity. Add methods to add an
item to the cart, remove an item from the cart, and display the total cost.

Hint =>
Update quantity safely on add/remove operations and compute price * quantity for total cost.

Explanation =>
Simulates cart quantity updates on CartItem with guards against negative values and computes
the resulting total cost.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for Shopping Cart simulation
public class ShoppingCartDemo {
    // Encapsulated CartItem model
    static class CartItem {
        private String itemName; // Product name
        private double price; // Unit price
        private int quantity; // Current quantity in cart

        public CartItem(String itemName, double price, int quantity) {
            this.itemName = itemName; // Assign name
            this.price = Math.max(0.0, price); // Guard unit price
            this.quantity = Math.max(0, quantity); // Guard quantity
        }

        public void addItem(int count) {
            if (count > 0) { // Only add positive counts
                quantity += count; // Increase quantity
            }
        }

        public void removeItem(int count) {
            if (count > 0) { // Only remove positive counts
                quantity = Math.max(0, quantity - count); // Clamp at zero
            }
        }

        public double calculateTotalCost() {
            return price * quantity; // Total item cost
        }

        public void displayTotalCost() {
            System.out.printf("Item: %s | Qty: %d | Unit: %.2f | Total: %.2f%n",
                    itemName, quantity, price, calculateTotalCost()); // Print summary
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        CartItem item = new CartItem("Mechanical Keyboard", 3500.0, 1); // Create cart item
        item.addItem(2); // Quantity becomes 3
        item.removeItem(1); // Quantity becomes 2
        item.displayTotalCost(); // Print total cost
    }
}
