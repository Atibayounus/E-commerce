// Student 1: Product Storefront (Binary Search Tree sorted by product ID)
public class ProductBST {
    private Product root;

    // Insert. Returns false if the ID already exists. Average O(log n), worst O(n)
    boolean insert(int id, String name, double price, int stock) {
        Product node = new Product(id, name, price, stock);
        if (root == null) {
            root = node;
            return true;
        }
        Product current = root;
        while (true) {
            if (id == current.id) return false;
            if (id < current.id) {
                if (current.left == null) { current.left = node; return true; }
                current = current.left;
            } else {
                if (current.right == null) { current.right = node; return true; }
                current = current.right;
            }
        }
    }

    // Search. Average O(log n), worst O(n)
    Product search(int id) {
        Product current = root;
        while (current != null && current.id != id) {
            current = (id < current.id) ? current.left : current.right;
        }
        return current;
    }

    boolean updateStock(int id, int newStock) {
        Product p = search(id);
        if (p == null || newStock < 0) return false;
        p.stock = newStock;
        return true;
    }

    // Delete. Average O(log n), worst O(n)
    boolean delete(int id) {
        if (search(id) == null) return false;
        root = delete(root, id);
        return true;
    }

    private Product delete(Product node, int id) {
        if (node == null) return null;
        if (id < node.id) {
            node.left = delete(node.left, id);
        } else if (id > node.id) {
            node.right = delete(node.right, id);
        } else {
            // Case 1 and 2: no child or one child
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            // Case 3: two children. Copy the inorder successor, then delete it
            Product successor = node.right;
            while (successor.left != null) successor = successor.left;
            node.id = successor.id;
            node.name = successor.name;
            node.price = successor.price;
            node.stock = successor.stock;
            node.right = delete(node.right, successor.id);
        }
        return node;
    }

    // Inorder traversal prints products sorted by ID. O(n)
    void display() {
        if (root == null) System.out.println("No products available.");
        else inorder(root);
    }

    private void inorder(Product node) {
        if (node == null) return;
        inorder(node.left);
        System.out.println(node);
        inorder(node.right);
    }
}
