package doubly_movie;

/** Q2. Doubly Linked List: Movie Management System */
public class MovieManagement {

    static class Node {
        String title, director; int year; double rating;
        Node next, prev;
        Node(String title, String director, int year, double rating) {
            this.title = title; this.director = director; this.year = year; this.rating = rating;
        }
        @Override public String toString() {
            return title + " | " + director + " | " + year + " | " + rating;
        }
    }

    static class MovieList {
        private Node head, tail;

        void addAtBeginning(String t, String d, int y, double r) {
            Node n = new Node(t, d, y, r);
            if (head == null) head = tail = n;
            else { n.next = head; head.prev = n; head = n; }
        }

        void addAtEnd(String t, String d, int y, double r) {
            Node n = new Node(t, d, y, r);
            if (tail == null) head = tail = n;
            else { tail.next = n; n.prev = tail; tail = n; }
        }

        /** position is 1-based. */
        boolean addAtPosition(int pos, String t, String d, int y, double r) {
            if (pos < 1) return false;
            if (pos == 1) { addAtBeginning(t, d, y, r); return true; }
            Node cur = head;
            for (int i = 1; i < pos - 1 && cur != null; i++) cur = cur.next;
            if (cur == null) return false;
            if (cur == tail) { addAtEnd(t, d, y, r); return true; }
            Node n = new Node(t, d, y, r);
            n.next = cur.next; n.prev = cur;
            cur.next.prev = n;
            cur.next = n;
            return true;
        }

        boolean removeByTitle(String title) {
            Node cur = head;
            while (cur != null && !cur.title.equalsIgnoreCase(title)) cur = cur.next;
            if (cur == null) return false;
            if (cur.prev != null) cur.prev.next = cur.next; else head = cur.next;
            if (cur.next != null) cur.next.prev = cur.prev; else tail = cur.prev;
            cur.next = cur.prev = null;
            return true;
        }

        void searchByDirector(String director) {
            boolean found = false;
            for (Node cur = head; cur != null; cur = cur.next)
                if (cur.director.equalsIgnoreCase(director)) { System.out.println("  " + cur); found = true; }
            if (!found) System.out.println("  No movie found for director " + director);
        }

        void searchByRating(double rating) {
            boolean found = false;
            for (Node cur = head; cur != null; cur = cur.next)
                if (cur.rating == rating) { System.out.println("  " + cur); found = true; }
            if (!found) System.out.println("  No movie found with rating " + rating);
        }

        boolean updateRating(String title, double newRating) {
            for (Node cur = head; cur != null; cur = cur.next)
                if (cur.title.equalsIgnoreCase(title)) { cur.rating = newRating; return true; }
            return false;
        }

        void displayForward() {
            if (head == null) { System.out.println("  (no movies)"); return; }
            for (Node cur = head; cur != null; cur = cur.next) System.out.println("  " + cur);
        }

        void displayReverse() {
            if (tail == null) { System.out.println("  (no movies)"); return; }
            for (Node cur = tail; cur != null; cur = cur.prev) System.out.println("  " + cur);
        }
    }

    public static void main(String[] args) {
        MovieList list = new MovieList();
        list.addAtEnd("Inception", "Christopher Nolan", 2010, 8.8);
        list.addAtEnd("Dangal", "Nitesh Tiwari", 2016, 8.3);
        list.addAtBeginning("Interstellar", "Christopher Nolan", 2014, 8.7);
        list.addAtPosition(2, "3 Idiots", "Rajkumar Hirani", 2009, 8.4);

        System.out.println("Forward:");  list.displayForward();
        System.out.println("\nReverse:"); list.displayReverse();

        System.out.println("\nSearch by director 'Christopher Nolan':");
        list.searchByDirector("Christopher Nolan");
        System.out.println("Search by rating 8.3:");
        list.searchByRating(8.3);

        list.updateRating("Dangal", 8.5);
        System.out.println("\nRemove '3 Idiots': " + list.removeByTitle("3 Idiots"));
        System.out.println("\nAfter update and removal (forward):"); list.displayForward();
        System.out.println("Reverse:"); list.displayReverse();
    }
}
