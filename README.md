<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0f2027,100:2c5364&height=260&section=header&text=E-Commerce%20System&fontSize=60&fontColor=ffffff&desc=Order%20%26%20Shopping%20Cart%20Management%20in%20Java&descAlignY=75&descSize=20&animation=fadeIn" width="100%"/>

# E-Commerce Order & Shopping Cart Management System

A menu-driven Java console program that manages a product catalog, a shopping cart and checkout. All data structures are implemented from scratch.

**Data Structures project, Group 09**

</div># E-Commerce Order & Shopping Cart Management System

A menu-driven Java console program that manages a product catalog, a shopping cart and checkout. All data structures are implemented from scratch.

**Data Structures project, Group 09**

## Team and Modules

| Student | Roll No. | Module | Data Structure | Files |
|---|---|---|---|---|
| Rabia Aman | 25021519-038 | Product Storefront | Binary Search Tree | `Product.java`, `ProductBST.java` |
| Sania Meer | 25021519-078 | Interactive Cart | Doubly Linked List, Stack | `CartItem.java`, `Cart.java`, `UndoStack.java` |
| Atiba Younus (Finalist) | 25021519-095 | Checkout, Invoicing and Integration | Priority Queue | `Order.java`, `CheckoutQueue.java`, `Billing.java`, `Main.java` |

## Features

**Product Store**
- Show all products sorted by Product ID
- Search, add and delete products
- Update stock

**Shopping Cart**
- Add and remove items
- View the cart forward or in reverse
- Move to the next or previous item
- Restore removed items, most recent first

**Checkout and Orders**
- Place Express/Prime or Standard orders
- Express orders are processed before Standard orders
- Orders of the same type are processed first come, first served
- View, process and cancel pending orders
- Generate an invoice and deduct stock when an order is processed
- Reject an order if there is not enough stock
- View a summary of completed orders, rejected orders and revenue

## How It Works

Browse products → Add to cart → Place order → Process order → Stock updated and invoice printed

## Requirements

- JDK 11 or later
- A terminal that supports ANSI colors, such as the VS Code terminal

## How to Run

```bash
git clone https://github.com/Atibayounus/E-commerce.git
cd E-commerce
javac *.java
java Main
```

## Main Menu

```
  +============================================+
  |             E-COMMERCE SYSTEM              |
  +============================================+
  |    [1]  Product Store                      |
  |    [2]  Shopping Cart                      |
  |    [3]  Checkout & Orders                  |
  |    [0]  Exit                               |
  +============================================+
```

## Time Complexity

| Structure | Operation | Complexity |
|---|---|---|
| Binary Search Tree | Insert, search, delete | O(log n) average, O(n) worst |
| Binary Search Tree | Display (inorder traversal) | O(n) |
| Doubly Linked List | Add, find, remove | O(n) |
| Doubly Linked List | Next, previous | O(1) |
| Doubly Linked List | Display | O(n) |
| Stack | Push, pop | O(1) |
| Priority Queue | Enqueue, cancel, display | O(n) |
| Priority Queue | Dequeue | O(1) |

## Notes

- No built-in data structure libraries are used. `java.util.Scanner` is used only for input.
- Data is stored in memory, so it resets when the program closes.
- The program starts with five sample products.
