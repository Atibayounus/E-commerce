// Student 3: stock deduction, invoice and final summary
public class Billing {
    private int completed, rejected;
    private double revenue;

    void process(Order order, ProductBST store) {
        if (order == null) {
            System.out.println("No pending orders.");
            return;
        }
        // First check every item, so stock is never half deducted
        for (CartItem i = order.items; i != null; i = i.next) {
            Product p = store.search(i.productId);
            if (p == null || p.stock < i.quantity) {
                System.out.println("Order #" + order.orderId + " rejected: not enough stock for " + i.name);
                rejected++;
                return;
            }
        }
        System.out.println("\n=============== INVOICE ===============");
        System.out.println(order);
        System.out.println("---------------------------------------");
        double total = 0;
        for (CartItem i = order.items; i != null; i = i.next) {
            Product p = store.search(i.productId);
            store.updateStock(p.id, p.stock - i.quantity);
            System.out.println(i);
            total += i.subtotal();
        }
        System.out.println("---------------------------------------");
        System.out.printf("TOTAL: Rs. %.2f%n", total);
        System.out.println("=======================================");
        completed++;
        revenue += total;
    }

    void summary() {
        System.out.println("\n----- Final Summary -----");
        System.out.println("Completed orders: " + completed);
        System.out.println("Rejected orders : " + rejected);
        System.out.printf("Total revenue   : Rs. %.2f%n", revenue);
    }
}
