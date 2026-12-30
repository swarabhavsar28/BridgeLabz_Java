package objectOrientedProgrammingFundamentals.ObjectModeling;

/*
Self Problem 4: E-commerce Platform with Orders, Customers, and Products
Model Customer placing Orders where each Order aggregates multiple Products.

Hint =>
Compute order totals from aggregated Product items and link orders to the Customer.

Explanation =>
Demonstrates customer-order association and order-product aggregation.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.List;

public class EcommerceOrder {
    static class Product {
        private final String name;
        private final double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = Math.max(0.0, price);
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
    }

    static class Order {
        private final String orderId;
        private final Customer customer;
        private final List<Product> products = new ArrayList<>();

        public Order(String orderId, Customer customer) {
            this.orderId = orderId;
            this.customer = customer;
        }

        public void addProduct(Product product) {
            if (product != null) {
                products.add(product);
            }
        }

        public double calculateTotal() {
            double total = 0.0;
            for (Product p : products) {
                total += p.getPrice();
            }
            return total;
        }

        public void displaySummary() {
            System.out.printf("Order %s for %s: %d item(s), Total = %.2f%n",
                    orderId, customer.getName(), products.size(), calculateTotal());
        }
    }

    static class Customer {
        private final String name;
        private final List<Order> orders = new ArrayList<>();

        public Customer(String name) {
            this.name = name;
        }

        public String getName() { return name; }

        public Order placeOrder(String orderId, List<Product> items) {
            Order order = new Order(orderId, this);
            for (Product item : items) {
                order.addProduct(item);
            }
            orders.add(order);
            return order;
        }
    }

    public static void main(String[] args) {
        Customer customer = new Customer("Ananya");
        List<Product> cart = List.of(
                new Product("USB-C Cable", 499.0),
                new Product("Desk Lamp", 1899.0)
        );
        Order order = customer.placeOrder("ORD-501", cart);
        order.displaySummary();
    }
}
