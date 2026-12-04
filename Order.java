// Shared record. One Order object is one node of the priority queue.
public class Order {
    int orderId;
    String customerName;
    boolean express;
    CartItem items;     // head of this order's item list
    Order next;

    Order(int orderId, String customerName, boolean express, CartItem items) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.express = express;
        this.items = items;
    }

    public String toString() {
        return "Order #" + orderId + " | " + customerName + " | " + (express ? "Express/Prime" : "Standard");
    }
}
