package doubly_library;

/** Q5. Doubly Linked List: Library Management System */
public class LibraryManagement {

    static class Node {
        String title, author, genre; int bookId; boolean available;
        Node next, prev;
        Node(String title, String author, String genre, int bookId, boolean available) {
            this.title = title; this.author = author; this.genre = genre;
            this.bookId = bookId; this.available = available;
        }
        @Override public String toString() {
            return "ID: " + bookId + " | " + title + " | " + author + " | " + genre
                    + " | " + (available ? "Available" : "Issued");
        }
    }

    static class Library {
        private Node head, tail;
        private int count;

        void addAtBeginning(String t, String a, String g, int id, boolean av) {
            Node n = new Node(t, a, g, id, av);
            if (head == null) head = tail = n;
            else { n.next = head; head.prev = n; head = n; }
            count++;
        }

        void addAtEnd(String t, String a, String g, int id, boolean av) {
            Node n = new Node(t, a, g, id, av);
            if (tail == null) head = tail = n;
            else { tail.next = n; n.prev = tail; tail = n; }
            count++;
        }

        /** position is 1-based. */
        boolean addAtPosition(int pos, String t, String a, String g, int id, boolean av) {
            if (pos < 1 || pos > count + 1) return false;
            if (pos == 1) { addAtBeginning(t, a, g, id, av); return true; }
            if (pos == count + 1) { addAtEnd(t, a, g, id, av); return true; }
            Node cur = head;
            for (int i = 1; i < pos - 1; i++) cur = cur.next;
            Node n = new Node(t, a, g, id, av);
            n.next = cur.next; n.prev = cur;
            cur.next.prev = n;
            cur.next = n;
            count++;
            return true;
        }

        boolean removeById(int id) {
            Node cur = head;
            while (cur != null && cur.bookId != id) cur = cur.next;
            if (cur == null) return false;
            if (cur.prev != null) cur.prev.next = cur.next; else head = cur.next;
            if (cur.next != null) cur.next.prev = cur.prev; else tail = cur.prev;
            cur.next = cur.prev = null;
            count--;
            return true;
        }

        void searchByTitle(String title) {
            boolean found = false;
            for (Node c = head; c != null; c = c.next)
                if (c.title.equalsIgnoreCase(title)) { System.out.println("  " + c); found = true; }
            if (!found) System.out.println("  No book titled '" + title + "'");
        }

        void searchByAuthor(String author) {
            boolean found = false;
            for (Node c = head; c != null; c = c.next)
                if (c.author.equalsIgnoreCase(author)) { System.out.println("  " + c); found = true; }
            if (!found) System.out.println("  No book by '" + author + "'");
        }

        boolean updateAvailability(int id, boolean available) {
            for (Node c = head; c != null; c = c.next)
                if (c.bookId == id) { c.available = available; return true; }
            return false;
        }

        void displayForward() {
            if (head == null) { System.out.println("  (library is empty)"); return; }
            for (Node c = head; c != null; c = c.next) System.out.println("  " + c);
        }

        void displayReverse() {
            if (tail == null) { System.out.println("  (library is empty)"); return; }
            for (Node c = tail; c != null; c = c.prev) System.out.println("  " + c);
        }

        int count() { return count; }
    }

    public static void main(String[] args) {
        Library lib = new Library();
        lib.addAtEnd("Clean Code", "Robert Martin", "Programming", 1, true);
        lib.addAtEnd("The Alchemist", "Paulo Coelho", "Fiction", 2, true);
        lib.addAtBeginning("Wings of Fire", "A.P.J. Abdul Kalam", "Autobiography", 3, true);
        lib.addAtPosition(2, "Effective Java", "Joshua Bloch", "Programming", 4, true);

        System.out.println("Forward:");  lib.displayForward();
        System.out.println("\nReverse:"); lib.displayReverse();

        System.out.println("\nSearch title 'Clean Code':");   lib.searchByTitle("Clean Code");
        System.out.println("Search author 'Paulo Coelho':");  lib.searchByAuthor("Paulo Coelho");

        lib.updateAvailability(2, false);
        System.out.println("\nRemove book ID 3: " + lib.removeById(3));
        System.out.println("\nAfter update/removal (forward):"); lib.displayForward();
        System.out.println("\nTotal books: " + lib.count());
    }
}
