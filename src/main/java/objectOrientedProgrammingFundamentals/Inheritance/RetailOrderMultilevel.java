package objectOrientedProgrammingFundamentals.Inheritance;

/*
Multilevel Inheritance - Sample Problem 1: Online Retail Order Management
Chain Order -> ShippedOrder -> DeliveredOrder, adding trackingNumber and deliveryDate, and
overriding getOrderStatus() at each level.

Hint =>
Pass constructor arguments up the chain using super(...) and override getOrderStatus().

Explanation =>
Demonstrates multilevel inheritance where each level refines order metadata and status.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class RetailOrderMultilevel {
    static class Order {
        private String orderId;
        private String orderDate;

        public Order(String orderId, String orderDate) {
            this.orderId = orderId;
            this.orderDate = orderDate;
        }

        public String getOrderId() { return orderId; }
        public String getOrderDate() { return orderDate; }

        public String getOrderStatus() {
            return "Order Placed (" + orderId + " on " + orderDate + ")";
        }
    }

    static class ShippedOrder extends Order {
        private String trackingNumber;

        public ShippedOrder(String orderId, String orderDate, String trackingNumber) {
            super(orderId, orderDate);
            this.trackingNumber = trackingNumber;
        }

        public String getTrackingNumber() { return trackingNumber; }

        @Override
        public String getOrderStatus() {
            return "Shipped (" + getOrderId() + ", Tracking: " + trackingNumber + ")";
        }
    }

    static class DeliveredOrder extends ShippedOrder {
        private String deliveryDate;

        public DeliveredOrder(String orderId, String orderDate, String trackingNumber, String deliveryDate) {
            super(orderId, orderDate, trackingNumber);
            this.deliveryDate = deliveryDate;
        }

        @Override
        public String getOrderStatus() {
            return "Delivered (" + getOrderId() + ", Tracking: " + getTrackingNumber()
                    + ", Delivered on: " + deliveryDate + ")";
        }
    }

    public static void main(String[] args) {
        Order o1 = new Order("ORD-101", "2026-12-28");
        Order o2 = new ShippedOrder("ORD-102", "2026-12-27", "TRK-9941");
        Order o3 = new DeliveredOrder("ORD-103", "2026-12-24", "TRK-8832", "2026-12-30");

        System.out.println(o1.getOrderStatus());
        System.out.println(o2.getOrderStatus());
        System.out.println(o3.getOrderStatus());
    }
}