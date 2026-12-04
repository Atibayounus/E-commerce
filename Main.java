
import java.util.Scanner;   // input only, not a data structure

public class Main {
    static final Scanner in = new Scanner(System.in);
    static final ProductBST store = new ProductBST();
    static final Cart cart = new Cart();
    static final CheckoutQueue queue = new CheckoutQueue();
    static final Billing billing = new Billing();
    static int nextOrderId = 1;

    public static void main(String[] args) {
        store.insert(105, "Headphones", 3500, 10);
        store.insert(102, "Mouse", 1200, 25);
        store.insert(108, "Laptop", 95000, 5);
        store.insert(101, "USB Cable", 400, 50);
        store.insert(104, "Keyboard", 2500, 15);

        while (true) {
            System.out.println("\n===== E-COMMERCE SYSTEM =====");
            System.out.println("1. Product Store");
            System.out.println("2. Shopping Cart");
            System.out.println("3. Checkout & Orders");
            System.out.println("0. Exit");

            int choice = readInt("Choice: ");

            if (choice == 1)
                storeMenu();
            else if (choice == 2)
                cartMenu();
            else if (choice == 3)
                orderMenu();
            else if (choice == 0)
                break;
            else
                System.out.println("Invalid choice.");
        }

        billing.summary();
        queue.display();
    }

    static void storeMenu() {
        while (true) {
            System.out.println("\n--- Product Store ---");
            System.out.println("1. Show all");
            System.out.println("2. Search");
            System.out.println("3. Add product");
            System.out.println("4. Update stock");
            System.out.println("5. Delete");
            System.out.println("0. Back");

            switch (readInt("Choice: ")) {
                case 1:
                    store.display();
                    break;

                case 2: {
                    Product p = store.search(readInt("Product ID: "));
                    System.out.println(p == null ? "Product not found." : p.toString());
                    break;
                }

                case 3: {
                    int id = readPositive("Product ID: ");

                    if (store.search(id) != null) {
                        System.out.println("This ID already exists.");
                        break;
                    }

                    String name = readText("Name: ");
                    double price = readPrice("Price: ");

                    store.insert(id, name, price, readNonNegative("Stock: "));
                    System.out.println("Product added.");
                    break;
                }

                case 4: {
                    int id = readInt("Product ID: ");
                    boolean ok = store.updateStock(id, readNonNegative("New stock: "));

                    System.out.println(ok ? "Stock updated." : "Product not found.");
                    break;
                }

                case 5:
                    System.out.println(store.delete(readInt("Product ID: ")) ? "Deleted." : "Product not found.");
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void cartMenu() {
        while (true) {
            System.out.println("\n--- Shopping Cart ---");
            System.out.println("1. Add item");
            System.out.println("2. View");
            System.out.println("3. View reverse");
            System.out.println("4. Next");
            System.out.println("5. Previous");
            System.out.println("6. Remove item");
            System.out.println("7. Undo remove");
            System.out.println("0. Back");

            switch (readInt("Choice: ")) {
                case 1:
                    addToCart();
                    break;

                case 2:
                    cart.display();
                    break;

                case 3:
                    cart.displayReverse();
                    break;

                case 4:
                    cart.moveNext();
                    break;

                case 5:
                    cart.movePrevious();
                    break;

                case 6:
                    System.out.println(cart.remove(readInt("Product ID: ")) ? "Removed." : "Item not in cart.");
                    break;

                case 7:
                    System.out.println(cart.undoRemove() ? "Item restored." : "Nothing to restore.");
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addToCart() {
        store.display();

        Product p = store.search(readInt("Product ID: "));

        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        int qty = readPositive("Quantity: ");
        int available = p.stock - cart.quantityOf(p.id);

        if (qty > available) {
            System.out.println("Not enough stock. You can add up to " + Math.max(available, 0));
            return;
        }

        cart.add(p.id, p.name, p.price, qty);
        System.out.println("Added to cart.");
    }

    static void orderMenu() {
        while (true) {
            System.out.println("\n--- Checkout & Orders ---");
            System.out.println("1. Place order");
            System.out.println("2. Pending orders");
            System.out.println("3. Process next");
            System.out.println("4. Process all");
            System.out.println("5. Cancel order");
            System.out.println("6. Summary");
            System.out.println("0. Back");

            switch (readInt("Choice: ")) {
                case 1:
                    placeOrder();
                    break;

                case 2:
                    queue.display();
                    break;

                case 3:
                    billing.process(queue.dequeue(), store);
                    break;

                case 4:
                    if (queue.isEmpty())
                        System.out.println("No pending orders.");

                    while (!queue.isEmpty())
                        billing.process(queue.dequeue(), store);
                    break;

                case 5:
                    System.out.println(queue.cancel(readInt("Order ID: ")) ? "Cancelled." : "Order not found.");
                    break;

                case 6:
                    billing.summary();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty. Add items first.");
            return;
        }

        String name = readText("Customer name: ");
        int type = readInt("1. Express/Prime  2. Standard: ");

        while (type != 1 && type != 2)
            type = readInt("Enter 1 or 2: ");

        Order order = new Order(nextOrderId++, name, type == 1, cart.checkout());

        queue.enqueue(order);
        System.out.println("Placed: " + order);
    }

    // ---------- input helpers ----------

    static String readText(String message) {
        while (true) {
            System.out.print(message);

            if (!in.hasNextLine())
                System.exit(0);

            String text = in.nextLine().trim();

            if (!text.isEmpty())
                return text;
        }
    }

    static int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    static int readPositive(String message) {
        int n = readInt(message);

        while (n <= 0)
            n = readInt("Must be greater than 0. " + message);

        return n;
    }

    static int readNonNegative(String message) {
        int n = readInt(message);

        while (n < 0)
            n = readInt("Cannot be negative. " + message);

        return n;
    }

    static double readPrice(String message) {
        while (true) {
            try {
                double d = Double.parseDouble(readText(message));

                if (d > 0 && !Double.isInfinite(d))
                    return d;

            } catch (NumberFormatException e) {
                // ask again below
            }

            System.out.println("Enter a valid price.");
        }
    }
}
