package objectOrientedProgrammingFundamentals.PolymorphismAndEncapsulation;

/*
2. E-Commerce Platform
Abstract class Product with Electronics, Clothing, and Groceries subclasses,
Taxable interface, encapsulation, and polymorphic final-price calculation.

Hint =>
Compute final price as price + tax - discount using Product and Taxable references.

Explanation =>
Demonstrates category-specific discounting and tax contracts across polymorphic products.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.List;

public class EcommercePlatformDemo {
    interface Taxable {
        double calculateTax();
        String getTaxDetails();
    }

    static abstract class Product {
        private final String productId;
        private String name;
        private double price;

        public Product(String productId, String name, double price) {
            this.productId = productId;
            this.name = name;
            setPrice(price);
        }

        public String getProductId() { return productId; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public double getPrice() { return price; }
        public void setPrice(double price) {
            if (price < 0.0) {
                throw new IllegalArgumentException("Price cannot be negative.");
            }
            this.price = price;
        }

        public abstract double calculateDiscount();
    }

    static class Electronics extends Product implements Taxable {
        public Electronics(String productId, String name, double price) {
            super(productId, name, price);
        }

        @Override
        public double calculateDiscount() {
            return getPrice() * 0.10;
        }

        @Override
        public double calculateTax() {
            return getPrice() * 0.18;
        }

        @Override
        public String getTaxDetails() {
            return "GST 18%";
        }
    }

    static class Clothing extends Product implements Taxable {
        public Clothing(String productId, String name, double price) {
            super(productId, name, price);
        }

        @Override
        public double calculateDiscount() {
            return getPrice() * 0.20;
        }

        @Override
        public double calculateTax() {
            return getPrice() * 0.12;
        }

        @Override
        public String getTaxDetails() {
            return "GST 12%";
        }
    }

    static class Groceries extends Product {
        public Groceries(String productId, String name, double price) {
            super(productId, name, price);
        }

        @Override
        public double calculateDiscount() {
            return getPrice() * 0.05;
        }
    }

    public static void printFinalPrices(List<Product> products) {
        for (Product p : products) {
            double discount = p.calculateDiscount();
            double tax = (p instanceof Taxable taxable) ? taxable.calculateTax() : 0.0;
            String taxInfo = (p instanceof Taxable taxable) ? taxable.getTaxDetails() : "Tax-Exempt";
            double finalPrice = p.getPrice() + tax - discount;
            System.out.printf("%s (%s): Base=%.2f | Tax=%.2f (%s) | Disc=%.2f | Final=%.2f%n",
                    p.getName(), p.getProductId(), p.getPrice(), tax, taxInfo, discount, finalPrice);
        }
    }

    public static void main(String[] args) {
        List<Product> cart = List.of(
                new Electronics("P1", "Laptop", 75000.0),
                new Clothing("P2", "Jacket", 3000.0),
                new Groceries("P3", "Organic Oats", 400.0)
        );
        printFinalPrices(cart);
    }
}