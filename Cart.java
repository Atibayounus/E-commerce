// Student 2: Interactive Cart (Doubly Linked List)
public class Cart {
    private CartItem head, tail, current;
    private final UndoStack removed = new UndoStack();

    boolean isEmpty() {
        return head == null;
    }

    CartItem find(int productId) {              // O(n)
        CartItem node = head;
        while (node != null && node.productId != productId) node = node.next;
        return node;
    }

    int quantityOf(int productId) {
        CartItem item = find(productId);
        return item == null ? 0 : item.quantity;
    }

    // Same product again only increases its quantity
    void add(int productId, String name, double price, int quantity) {
        CartItem existing = find(productId);
        if (existing != null) existing.quantity += quantity;
        else append(new CartItem(productId, name, price, quantity));
    }

    private void append(CartItem item) {        // insert at tail, O(1)
        item.prev = tail;
        item.next = null;
        if (head == null) {
            head = item;
            current = item;
        } else {
            tail.next = item;
        }
        tail = item;
    }

    boolean remove(int productId) {             // O(n)
        CartItem node = find(productId);
        if (node == null) return false;

        if (node == current) current = (node.next != null) ? node.next : node.prev;

        if (node.prev != null) node.prev.next = node.next;
        else head = node.next;

        if (node.next != null) node.next.prev = node.prev;
        else tail = node.prev;

        removed.push(node);
        return true;
    }

    boolean undoRemove() {
        CartItem item = removed.pop();
        if (item == null) return false;
        CartItem existing = find(item.productId);
        if (existing != null) existing.quantity += item.quantity;
        else append(item);
        return true;
    }

    void showCurrent() {
        if (current == null) System.out.println("Cart is empty.");
        else System.out.println("Current item -> " + current);
    }

    void moveNext() {
        if (current != null && current.next != null) current = current.next;
        else System.out.println("No next item.");
        showCurrent();
    }

    void movePrevious() {
        if (current != null && current.prev != null) current = current.prev;
        else System.out.println("No previous item.");
        showCurrent();
    }

    void display() {                            // forward traversal, O(n)
        if (head == null) {
            System.out.println("Cart is empty.");
            return;
        }
        double total = 0;
        for (CartItem n = head; n != null; n = n.next) {
            System.out.println(n);
            total += n.subtotal();
        }
        System.out.printf("Cart total: Rs. %.2f%n", total);
    }

    void displayReverse() {                     // backward traversal, O(n)
        if (tail == null) System.out.println("Cart is empty.");
        for (CartItem n = tail; n != null; n = n.prev) System.out.println(n);
    }

    // Hands the whole list to an order and empties the cart. O(1)
    CartItem checkout() {
        CartItem items = head;
        head = tail = current = null;
        removed.clear();
        return items;
    }
}
