package circular_tickets;

/** Q9. Circular Linked List: Online Ticket Reservation System */
public class TicketReservation {

    static class Node {
        int ticketId; String customer, movie, seat, bookingTime;
        Node next;
        Node(int ticketId, String customer, String movie, String seat, String bookingTime) {
            this.ticketId = ticketId; this.customer = customer; this.movie = movie;
            this.seat = seat; this.bookingTime = bookingTime;
        }
        @Override public String toString() {
            return "Ticket " + ticketId + " | " + customer + " | " + movie
                    + " | Seat " + seat + " | " + bookingTime;
        }
    }

    static class Reservations {
        private Node tail;   // tail.next == head
        private int count;

        void addTicket(int id, String customer, String movie, String seat, String time) {
            Node n = new Node(id, customer, movie, seat, time);
            if (tail == null) { tail = n; n.next = n; }
            else { n.next = tail.next; tail.next = n; tail = n; }
            count++;
        }

        boolean removeTicket(int id) {
            if (tail == null) return false;
            Node prev = tail, cur = tail.next;
            for (int i = 0; i < count; i++) {
                if (cur.ticketId == id) {
                    if (count == 1) tail = null;
                    else { prev.next = cur.next; if (cur == tail) tail = prev; }
                    cur.next = null;
                    count--;
                    return true;
                }
                prev = cur; cur = cur.next;
            }
            return false;
        }

        void display() {
            if (tail == null) { System.out.println("  (no tickets booked)"); return; }
            Node cur = tail.next;
            do { System.out.println("  " + cur); cur = cur.next; } while (cur != tail.next);
        }

        void searchByCustomer(String name) { search(name, true); }
        void searchByMovie(String movie)   { search(movie, false); }

        private void search(String key, boolean byCustomer) {
            boolean found = false;
            if (tail != null) {
                Node cur = tail.next;
                do {
                    String field = byCustomer ? cur.customer : cur.movie;
                    if (field.equalsIgnoreCase(key)) { System.out.println("  " + cur); found = true; }
                    cur = cur.next;
                } while (cur != tail.next);
            }
            if (!found) System.out.println("  No tickets found for '" + key + "'");
        }

        int totalTickets() { return count; }
    }

    public static void main(String[] args) {
        Reservations r = new Reservations();
        r.addTicket(1001, "Vishnu", "Inception", "A1", "10:00");
        r.addTicket(1002, "Rahul", "Dangal", "B4", "10:15");
        r.addTicket(1003, "Priya", "Inception", "A2", "10:30");
        r.addTicket(1004, "Vishnu", "Interstellar", "C7", "11:00");

        System.out.println("All tickets:"); r.display();
        System.out.println("\nSearch customer 'Vishnu':"); r.searchByCustomer("Vishnu");
        System.out.println("Search movie 'Inception':");  r.searchByMovie("Inception");
        System.out.println("\nTotal tickets: " + r.totalTickets());

        System.out.println("\nRemove ticket 1002: " + r.removeTicket(1002));
        System.out.println("Remove ticket 9999: " + r.removeTicket(9999));
        r.display();
        System.out.println("Total tickets: " + r.totalTickets());
    }
}
