package objectOrientedProgrammingFundamentals.StaticFinalKeywords;

/*
Sample Program 4: Shopping Cart System
Demonstrate static discount & updateDiscount(), this in constructor, final productID,
and instanceof validation before processing details.

Hint =>
Apply static discount percentage when computing final price and verify instanceof Product.

Explanation =>
Encapsulates a Product with shared promotional discount, immutable productID, and safe
instanceof processing.

* Author: Swara Bhavsar
* Date: 29-12-2026
*/
public class ShoppingCartSystemDemo {
    static class Product {
        private static double discount = 10.0;

        private final String productID;
        private String productName;
        private double price;
        private int quantity;

        public Product(String productID, String productName, double price, int quantity) {
            this.productID = productID;
            this.productName = productName;
            this.price = Math.max(0.0, price);
            this.quantity = Math.max(0, quantity);
        }

        public static void updateDiscount(double newDiscountPercent) {
            discount = Math.max(0.0, Math.min(100.0, newDiscountPercent));
        }

        public static void processIfProduct(Object candidate) {
            if (candidate instanceof Product item) {
                double subtotal = item.price * item.quantity;
                double payable = subtotal * (1.0 - discount / 100.0);
                System.out.printf("ID: %s | %s x%d | Discount: %.1f%% | Payable: %.2f%n",
                        item.productID, item.productName, item.quantity, discount, payable);
            } else {
                System.out.println("Object is not a Product instance.");
            }
        }
    }

    public static void main(String[] args) {
        Product item = new Product("PRD-77", "Wireless Mouse", 1200.0, 2);
        Product.processIfProduct(item);
        Product.updateDiscount(15.0);
        Product.processIfProduct(item);
    }
}