package circular_task;

/** Q3. Circular Linked List: Task Scheduler */
public class TaskScheduler {

    static class Node {
        int id; String name; int priority; String dueDate;
        Node next;
        Node(int id, String name, int priority, String dueDate) {
            this.id = id; this.name = name; this.priority = priority; this.dueDate = dueDate;
        }
        @Override public String toString() {
            return "ID: " + id + " | " + name + " | Priority: " + priority + " | Due: " + dueDate;
        }
    }

    static class TaskList {
        private Node tail;      // tail.next == head
        private Node current;   // task currently in focus
        private int size;

        private Node head() { return tail == null ? null : tail.next; }

        void addAtBeginning(int id, String name, int pr, String due) {
            Node n = new Node(id, name, pr, due);
            if (tail == null) { tail = n; n.next = n; current = n; }
            else { n.next = tail.next; tail.next = n; }
            size++;
        }

        void addAtEnd(int id, String name, int pr, String due) {
            addAtBeginning(id, name, pr, due);
            tail = tail.next;       // the new node becomes the tail
        }

        /** position is 1-based. */
        boolean addAtPosition(int pos, int id, String name, int pr, String due) {
            if (pos < 1 || pos > size + 1) return false;
            if (pos == 1) { addAtBeginning(id, name, pr, due); return true; }
            if (pos == size + 1) { addAtEnd(id, name, pr, due); return true; }
            Node cur = head();
            for (int i = 1; i < pos - 1; i++) cur = cur.next;
            Node n = new Node(id, name, pr, due);
            n.next = cur.next;
            cur.next = n;
            size++;
            return true;
        }

        boolean removeById(int id) {
            if (tail == null) return false;
            Node prev = tail, cur = tail.next;
            for (int i = 0; i < size; i++) {
                if (cur.id == id) {
                    if (size == 1) { tail = null; current = null; }
                    else {
                        prev.next = cur.next;
                        if (cur == tail) tail = prev;
                        if (cur == current) current = cur.next;
                    }
                    cur.next = null;
                    size--;
                    return true;
                }
                prev = cur; cur = cur.next;
            }
            return false;
        }

        void viewCurrent() {
            System.out.println(current == null ? "  (no tasks)" : "  Current task -> " + current);
        }

        void moveToNext() {
            if (current == null) { System.out.println("  (no tasks)"); return; }
            current = current.next;
            System.out.println("  Moved to next -> " + current);
        }

        void displayAll() {
            if (tail == null) { System.out.println("  (no tasks)"); return; }
            Node cur = tail.next;
            do { System.out.println("  " + cur); cur = cur.next; } while (cur != tail.next);
        }

        void searchByPriority(int priority) {
            boolean found = false;
            if (tail != null) {
                Node cur = tail.next;
                do {
                    if (cur.priority == priority) { System.out.println("  " + cur); found = true; }
                    cur = cur.next;
                } while (cur != tail.next);
            }
            if (!found) System.out.println("  No task with priority " + priority);
        }
    }

    public static void main(String[] args) {
        TaskList list = new TaskList();
        list.addAtEnd(1, "Write report", 2, "05-12-2026");
        list.addAtEnd(2, "Fix bug #42", 1, "03-12-2026");
        list.addAtBeginning(3, "Team meeting", 3, "01-12-2026");
        list.addAtPosition(3, 4, "Code review", 2, "04-12-2026");

        System.out.println("All tasks from head:"); list.displayAll();
        System.out.println("\nCurrent task:"); list.viewCurrent();
        list.moveToNext(); list.moveToNext();
        System.out.println("\nSearch priority 2:"); list.searchByPriority(2);

        System.out.println("\nRemove ID 2: " + list.removeById(2));
        list.displayAll();

        System.out.println("\nCircular movement (5 moves over 3 tasks):");
        for (int i = 0; i < 5; i++) list.moveToNext();
    }
}
