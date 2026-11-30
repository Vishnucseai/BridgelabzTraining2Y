package singly_student;

/** Q1. Singly Linked List: Student Record Management */
public class StudentRecords {

    static class Node {
        int roll; String name; int age; String grade;
        Node next;
        Node(int roll, String name, int age, String grade) {
            this.roll = roll; this.name = name; this.age = age; this.grade = grade;
        }
        @Override public String toString() {
            return "Roll: " + roll + " | Name: " + name + " | Age: " + age + " | Grade: " + grade;
        }
    }

    static class StudentList {
        private Node head;

        void addAtBeginning(int roll, String name, int age, String grade) {
            Node n = new Node(roll, name, age, grade);
            n.next = head;
            head = n;
        }

        void addAtEnd(int roll, String name, int age, String grade) {
            Node n = new Node(roll, name, age, grade);
            if (head == null) { head = n; return; }
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }

        /** position is 1-based: position 1 = beginning. */
        boolean addAtPosition(int pos, int roll, String name, int age, String grade) {
            if (pos < 1) return false;
            if (pos == 1) { addAtBeginning(roll, name, age, grade); return true; }
            Node cur = head;
            for (int i = 1; i < pos - 1 && cur != null; i++) cur = cur.next;
            if (cur == null) return false;                 // position beyond size + 1
            Node n = new Node(roll, name, age, grade);
            n.next = cur.next;
            cur.next = n;
            return true;
        }

        boolean deleteByRoll(int roll) {
            if (head == null) return false;
            if (head.roll == roll) { Node old = head; head = head.next; old.next = null; return true; }
            Node cur = head;
            while (cur.next != null && cur.next.roll != roll) cur = cur.next;
            if (cur.next == null) return false;
            Node old = cur.next;
            cur.next = old.next;
            old.next = null;
            return true;
        }

        Node search(int roll) {
            for (Node cur = head; cur != null; cur = cur.next)
                if (cur.roll == roll) return cur;
            return null;
        }

        boolean updateGrade(int roll, String newGrade) {
            Node n = search(roll);
            if (n == null) return false;
            n.grade = newGrade;
            return true;
        }

        void display() {
            if (head == null) { System.out.println("  (no student records)"); return; }
            for (Node cur = head; cur != null; cur = cur.next) System.out.println("  " + cur);
        }
    }

    public static void main(String[] args) {
        StudentList list = new StudentList();
        list.addAtEnd(102, "Rahul", 20, "B");
        list.addAtBeginning(101, "Vishnu", 19, "A");
        list.addAtEnd(104, "Priya", 21, "A");
        list.addAtPosition(3, 103, "Aman", 20, "C");
        System.out.println("All students:");
        list.display();

        System.out.println("\nSearch roll 103: " + list.search(103));
        System.out.println("Search roll 999: " + list.search(999));

        list.updateGrade(103, "B+");
        System.out.println("\nAfter updating grade of 103:");
        list.display();

        System.out.println("\nDelete roll 101: " + list.deleteByRoll(101));
        System.out.println("Delete roll 555: " + list.deleteByRoll(555));
        list.display();
    }
}
