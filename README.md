# 🧩 Delete Node in Linked List (Java)

This project demonstrates how to delete a given node (not the last one) from a **singly linked list** in Java — without having access to the head node.

---

## 🧠 Problem Description

Given a singly linked list and a **node** within it, delete that node from the list.

**Note:**  
You are **not given the head** of the list, and it is **guaranteed** that the given node is **not the last** one.

---

## 💡 Approach

Since we don’t have access to the previous node, we can’t simply update the previous node’s `next` pointer.  
Instead, we use this trick:

1. Copy the **next node’s value** into the current node.
2. Skip the next node using `node.next = node.next.next;`.

This effectively removes the current node from the list.

---

## 🧮 Example

**Input:**
5
1 2 3 4 5
3

**Output:**
1 2 4 5

🧑‍💻 How to Run

Clone the repository:

git clone https://github.com/<your-username>/Delete-Node-in-Linked-List.git


Open the folder in IntelliJ IDEA or any Java IDE.

Run the program and provide input as shown in the example.

🏷️ Topics Covered

- Linked List

- Node Manipulation

- Java Basics

- In-Place Deletion Trick
