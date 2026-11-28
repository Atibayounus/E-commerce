// Student 2: Stack of removed cart items (linked list, LIFO)
public class UndoStack {
    private CartItem top;

    void push(CartItem item) {      // O(1)
        item.prev = null;
        item.next = top;
        top = item;
    }

    CartItem pop() {                // O(1), returns null if empty
        if (top == null) return null;
        CartItem item = top;
        top = top.next;
        item.next = null;
        return item;
    }

    boolean isEmpty() {
        return top == null;
    }

    void clear() {
        top = null;
    }
}
