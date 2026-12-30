package objectOrientedProgrammingFundamentals.JavaConstructors.InstanceVsClass;

/*
Instance vs Class - 1. Product Inventory
Create a Product class with instance variables (productName, price) and class variable
totalProducts, plus instance and class display methods.

Hint =>
Increment totalProducts inside the constructor.

Explanation =>
Contrasts per-object instance fields with shared static class state.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class ProductInventoryDemo {
    static class Product {
        private String productName;
        private double price;
        private static int totalProducts = 0;

        public Product(String productName, double price) {
            this.productName = productName;
            this.price = Math.max(0.0, price);
            totalProducts++;
        }

        public void displayProductDetails() {
            System.out.printf("Product: %s | Price: %.2f%n", productName, price);
        }

        public static void displayTotalProducts() {
            System.out.println("Total Products: " + totalProducts);
        }
    }

    public static void main(String[] args) {
        Product p1 = new Product("Mouse", 799.0);
        Product p2 = new Product("Monitor", 14999.0);
        p1.displayProductDetails();
        p2.displayProductDetails();
        Product.displayTotalProducts();
    }
}
