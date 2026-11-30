import circular_roundrobin.RoundRobinScheduler;
import circular_task.TaskScheduler;
import circular_tickets.TicketReservation;
import doubly_library.LibraryManagement;
import doubly_movie.MovieManagement;
import doubly_undoredo.TextEditor;
import singly_friends.FriendConnections;
import singly_inventory.InventoryManagement;
import singly_student.StudentRecords;

/** Runs all 9 LinkedList programs one after another. */
public class Main {
    static void run(String title, Runnable r) {
        System.out.println("==================== " + title + " ====================");
        r.run();
        System.out.println();
    }

    public static void main(String[] args) {
        String[] none = {};
        run("1. Singly: Student Record Management",   () -> StudentRecords.main(none));
        run("2. Doubly: Movie Management System",     () -> MovieManagement.main(none));
        run("3. Circular: Task Scheduler",            () -> TaskScheduler.main(none));
        run("4. Singly: Inventory Management",        () -> InventoryManagement.main(none));
        run("5. Doubly: Library Management",          () -> LibraryManagement.main(none));
        run("6. Circular: Round Robin Scheduling",    () -> RoundRobinScheduler.main(none));
        run("7. Singly: Friend Connections",          () -> FriendConnections.main(none));
        run("8. Doubly: Undo/Redo Text Editor",       () -> TextEditor.main(none));
        run("9. Circular: Ticket Reservation",        () -> TicketReservation.main(none));
    }
}
