package objectOrientedProgrammingFundamentals.PolymorphismAndEncapsulation;

/*
6. Online Food Delivery System
Abstract class FoodItem with VegItem and NonVegItem subclasses, Discountable interface,
encapsulation, and polymorphic order pricing.

Hint =>
Add surcharge handling for NonVegItem and apply Discountable discounts in a single loop.

Explanation =>
Shows polymorphic pricing and discount application across food item variants.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.List;

public class OnlineFoodDeliveryDemo {
    interface Discountable {
        double applyDiscount(double subtotal);
        String getDiscountDetails();
    }

    static abstract class FoodItem implements Discountable {
        private final String itemName;
        private final double price;
        private final int quantity;

        public FoodItem(String itemName, double price, int quantity) {
            this.itemName = itemName;
            this.price = Math.max(0.0, price);
            this.quantity = Math.max(1, quantity);
        }

        public String getItemName() { return itemName; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }

        public abstract double calculateTotalPrice();

        public void getItemDetails() {
            double total = calculateTotalPrice();
            double discounted = total - applyDiscount(total);
            System.out.printf("%s x%d | Subtotal: %.2f | After Discount: %.2f (%s)%n",
                    itemName, quantity, total, discounted, getDiscountDetails());
        }
    }

    static class VegItem extends FoodItem {
        public VegItem(String itemName, double price, int quantity) { super(itemName, price, quantity); }

        @Override
        public double calculateTotalPrice() {
            return getPrice() * getQuantity();
        }

        @Override
        public double applyDiscount(double subtotal) {
            return subtotal * 0.10;
        }

        @Override
        public String getDiscountDetails() {
            return "10% Veg Promo";
        }
    }

    static class NonVegItem extends FoodItem {
        private static final double SURCHARGE_PER_ITEM = 25.0;

        public NonVegItem(String itemName, double price, int quantity) { super(itemName, price, quantity); }

        @Override
        public double calculateTotalPrice() {
            return (getPrice() + SURCHARGE_PER_ITEM) * getQuantity();
        }

        @Override
        public double applyDiscount(double subtotal) {
            return subtotal * 0.05;
        }

        @Override
        public String getDiscountDetails() {
            return "5% Non-Veg Promo";
        }
    }

    public static void main(String[] args) {
        List<FoodItem> order = List.of(
                new VegItem("Paneer Tikka", 260.0, 2),
                new NonVegItem("Chicken Biryani", 320.0, 1)
        );
        for (FoodItem item : order) {
            item.getItemDetails();
        }
    }
}