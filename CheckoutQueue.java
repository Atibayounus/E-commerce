// Student 3: Priority Queue (linked list). Express first, FIFO within the same type.
public class CheckoutQueue {
    private Order front;

    boolean isEmpty() {
        return front == null;
    }

    void enqueue(Order order) {         // O(n)
        // An express order goes before the first standard order
        if (front == null || (order.express && !front.express)) {
            order.next = front;
            front = order;
            return;
        }
        Order current = front;
        while (current.next != null && (current.next.express || !order.express)) {
            current = current.next;
        }
        order.next = current.next;
        current.next = order;
    }

    Order dequeue() {                   // O(1), returns null if empty
        if (front == null) return null;
        Order order = front;
        front = front.next;
        order.next = null;
        return order;
    }

    boolean cancel(int orderId) {       // O(n)
        Order previous = null;
        for (Order o = front; o != null; previous = o, o = o.next) {
            if (o.orderId == orderId) {
                if (previous == null) front = o.next;
                else previous.next = o.next;
                return true;
            }
        }
        return false;
    }

    void display() {                    // O(n)
        if (front == null) System.out.println("No pending orders.");
        for (Order o = front; o != null; o = o.next) System.out.println(o);
    }
}
