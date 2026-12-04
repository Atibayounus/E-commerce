// Shared record. Used as a node in the cart (prev/next) and in the undo stack (next).
public class CartItem {
    int productId;
    String name;
    double price;
    int quantity;
    CartItem prev, next;

    CartItem(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double subtotal() {
        return price * quantity;
    }

    public String toString() {
        return String.format("ID: %-5d %-20s %d x %.2f = Rs. %.2f", productId, name, quantity, price, subtotal());
    }
}
