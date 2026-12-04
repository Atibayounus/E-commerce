<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:7b1e3a,100:0d0d0d&height=260&section=header&text=E-Commerce&fontSize=70&fontColor=ffffff&desc=Java%20Order%20and%20Cart%20Management%20System&descAlignY=75&descSize=20&animation=fadeIn" width="100%"/>

### 🛒 E-Commerce Order & Shopping Cart Management System

A menu-driven Java console program that manages a product catalog, a shopping cart and checkout.<br>
All data structures are implemented **from scratch**.

![Java](https://img.shields.io/badge/Java-JDK%2011%2B-7b1e3a?style=for-the-badge&logo=openjdk&logoColor=white)
![Data Structures](https://img.shields.io/badge/Data%20Structures-Group%2009-1a1a1a?style=for-the-badge)
![Console App](https://img.shields.io/badge/App-Console%20Based-a52a4d?style=for-the-badge)
![No Libraries](https://img.shields.io/badge/Built--in%20DS-None%20Used-333333?style=for-the-badge)

[Team](#-team-and-modules) • [Features](#-features) • [How to Run](#-how-to-run) • [Screenshots](#-screenshots) • [Complexity](#-time-complexity)

</div>

---

## 👥 Team and Modules

| Student | Roll No. | Module | Data Structure | Files |
|---|---|---|---|---|
| Rabia Aman | 25021519-038 | 🏬 Product Storefront | Binary Search Tree | `Product.java`, `ProductBST.java` |
| Sania Meer | 25021519-078 | 🛍️ Interactive Cart | Doubly Linked List, Stack | `CartItem.java`, `Cart.java`, `UndoStack.java` |
| Atiba Younus (Finalist) | 25021519-095 | 💳 Checkout, Invoicing and Integration | Priority Queue | `Order.java`, `CheckoutQueue.java`, `Billing.java`, `Main.java` |

## ✨ Features

**🏬 Product Store**
- Show all products sorted by Product ID
- Search, add and delete products
- Update stock

**🛍️ Shopping Cart**
- Add and remove items
- View the cart forward or in reverse
- Move to the next or previous item
- Restore removed items, most recent first

**💳 Checkout and Orders**
- Place Express/Prime or Standard orders
- Express orders are processed before Standard orders
- Orders of the same type are processed first come, first served
- View, process and cancel pending orders
- Generate an invoice and deduct stock when an order is processed
- Reject an order if there is not enough stock
- View a summary of completed orders, rejected orders and revenue

## 🔄 How It Works

`Browse products` → `Add to cart` → `Place order` → `Process order` → `Stock updated and invoice printed`

## 📋 Requirements

- JDK 11 or later
- A terminal that supports ANSI colors, such as the VS Code terminal

## 🚀 How to Run

```bash
git clone https://github.com/Atibayounus/E-commerce.git
cd E-commerce
javac *.java
java Main
```

## 📟 Main Menu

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

## 📸 Screenshots

<div align="center">

| Screenshot 1 | Screenshot 2 |
|:---:|:---:|
| <img src="screenshots/1.png" width="100%"/> | <img src="screenshots/2.png" width="100%"/> |

| Screenshot 3 | Screenshot 4 |
|:---:|:---:|
| <img src="screenshots/3.png" width="100%"/> | <img src="screenshots/4.png" width="100%"/> |

</div>

## ⏱️ Time Complexity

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

## 📝 Notes

- No built-in data structure libraries are used. `java.util.Scanner` is used only for input.
- Data is stored in memory, so it resets when the program closes.
- The program starts with five sample products.

<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0d0d0d,100:7b1e3a&height=120&section=footer" width="100%"/>

</div>
