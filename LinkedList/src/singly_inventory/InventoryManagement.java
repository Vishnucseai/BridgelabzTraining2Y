package singly_inventory;

import java.util.Comparator;

/** Q4. Singly Linked List: Inventory Management System */
public class InventoryManagement {

    static class Node {
        String name; int id; int quantity; double price;
        Node next;
        Node(String name, int id, int quantity, double price) {
            this.name = name; this.id = id; this.quantity = quantity; this.price = price;
        }
        @Override public String toString() {
            return "ID: " + id + " | " + name + " | Qty: " + quantity + " | Price: " + price;
        }
    }

    static class Inventory {
        private Node head;

        void addAtBeginning(String name, int id, int qty, double price) {
            Node n = new Node(name, id, qty, price);
            n.next = head;
            head = n;
        }

        void addAtEnd(String name, int id, int qty, double price) {
            Node n = new Node(name, id, qty, price);
            if (head == null) { head = n; return; }
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }

        /** position is 1-based. */
        boolean addAtPosition(int pos, String name, int id, int qty, double price) {
            if (pos < 1) return false;
            if (pos == 1) { addAtBeginning(name, id, qty, price); return true; }
            Node cur = head;
            for (int i = 1; i < pos - 1 && cur != null; i++) cur = cur.next;
            if (cur == null) return false;
            Node n = new Node(name, id, qty, price);
            n.next = cur.next;
            cur.next = n;
            return true;
        }

        boolean removeById(int id) {
            if (head == null) return false;
            if (head.id == id) { head = head.next; return true; }
            Node cur = head;
            while (cur.next != null && cur.next.id != id) cur = cur.next;
            if (cur.next == null) return false;
            cur.next = cur.next.next;
            return true;
        }

        boolean updateQuantity(int id, int newQty) {
            Node n = searchById(id);
            if (n == null) return false;
            n.quantity = newQty;
            return true;
        }

        Node searchById(int id) {
            for (Node cur = head; cur != null; cur = cur.next) if (cur.id == id) return cur;
            return null;
        }

        Node searchByName(String name) {
            for (Node cur = head; cur != null; cur = cur.next)
                if (cur.name.equalsIgnoreCase(name)) return cur;
            return null;
        }

        double totalValue() {
            double total = 0;
            for (Node cur = head; cur != null; cur = cur.next) total += cur.price * cur.quantity;
            return total;
        }

        /** Sort by "name" or "price", ascending or descending (merge sort). */
        void sort(String field, boolean ascending) {
            Comparator<Node> cmp = field.equalsIgnoreCase("price")
                    ? Comparator.comparingDouble((Node n) -> n.price)
                    : Comparator.comparing((Node n) -> n.name.toLowerCase());
            if (!ascending) cmp = cmp.reversed();
            head = mergeSort(head, cmp);
        }

        private Node mergeSort(Node h, Comparator<Node> cmp) {
            if (h == null || h.next == null) return h;
            Node slow = h, fast = h.next;                 // find middle
            while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
            Node second = slow.next;
            slow.next = null;
            return merge(mergeSort(h, cmp), mergeSort(second, cmp), cmp);
        }

        private Node merge(Node a, Node b, Comparator<Node> cmp) {
            Node dummy = new Node("", 0, 0, 0), tail = dummy;
            while (a != null && b != null) {
                if (cmp.compare(a, b) <= 0) { tail.next = a; a = a.next; }
                else { tail.next = b; b = b.next; }
                tail = tail.next;
            }
            tail.next = (a != null) ? a : b;
            return dummy.next;
        }

        void display() {
            if (head == null) { System.out.println("  (inventory empty)"); return; }
            for (Node cur = head; cur != null; cur = cur.next) System.out.println("  " + cur);
        }
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.addAtEnd("Keyboard", 101, 10, 799.0);
        inv.addAtEnd("Mouse", 102, 25, 349.5);
        inv.addAtBeginning("Monitor", 103, 5, 8999.0);
        inv.addAtPosition(2, "Cable", 104, 50, 120.0);
        System.out.println("Inventory:"); inv.display();

        System.out.println("\nSearch ID 102  : " + inv.searchById(102));
        System.out.println("Search 'Cable' : " + inv.searchByName("Cable"));

        inv.updateQuantity(101, 20);
        System.out.println("\nTotal inventory value: " + inv.totalValue());

        inv.sort("name", true);
        System.out.println("\nSorted by Name (ascending):"); inv.display();
        inv.sort("price", false);
        System.out.println("\nSorted by Price (descending):"); inv.display();

        System.out.println("\nRemove ID 104: " + inv.removeById(104));
        inv.display();
    }
}
