// Shared record. One Product object is one node of the BST.
public class Product {
    int id;
    String name;
    double price;
    int stock;
    Product left, right;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String toString() {
        return String.format("ID: %-5d %-20s Rs. %10.2f   Stock: %d", id, name, price, stock);
    }
}
