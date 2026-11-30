package doubly_undoredo;

/** Q8. Doubly Linked List: Undo/Redo Functionality for a Text Editor */
public class TextEditor {

    static class Node {
        String text;
        Node next, prev;
        Node(String text) { this.text = text; }
    }

    static class Editor {
        private final int limit;
        private Node head, tail, current;
        private int size;

        Editor(int limit) { this.limit = limit; addState(""); }   // initial empty state

        /** Adds a new state after the current one (clears any redo history). */
        void addState(String text) {
            if (current != null) {
                // typing after an undo discards the redo history
                Node n = current.next;
                while (n != null) { Node nx = n.next; n.prev = n.next = null; size--; n = nx; }
                current.next = null;
                tail = current;
            }
            Node node = new Node(text);
            if (tail == null) head = tail = node;
            else { tail.next = node; node.prev = tail; tail = node; }
            current = node;
            size++;
            if (size > limit) {                      // drop the oldest state
                Node old = head;
                head = head.next;
                head.prev = null;
                old.next = null;
                size--;
            }
        }

        void type(String more) { addState(current.text + more); }

        boolean undo() {
            if (current.prev == null) { System.out.println("  Nothing to undo"); return false; }
            current = current.prev;
            return true;
        }

        boolean redo() {
            if (current.next == null) { System.out.println("  Nothing to redo"); return false; }
            current = current.next;
            return true;
        }

        void display() { System.out.println("  Current text: \"" + current.text + "\""); }
        int historySize() { return size; }
    }

    public static void main(String[] args) {
        Editor ed = new Editor(10);
        ed.type("Hello");
        ed.type(" World");
        ed.type("!");
        System.out.println("After typing:");             ed.display();

        ed.undo(); System.out.println("Undo:");          ed.display();
        ed.undo(); System.out.println("Undo:");          ed.display();
        ed.redo(); System.out.println("Redo:");          ed.display();

        ed.type(" Java");
        System.out.println("Typed ' Java' after undo (redo history cleared):"); ed.display();
        System.out.println("Redo attempt:"); ed.redo();

        System.out.println("\nHistory limit test (limit = 10):");
        for (int i = 1; i <= 15; i++) ed.type(String.valueOf(i % 10));
        System.out.println("  States stored: " + ed.historySize());
        int undos = 0;
        while (ed.current.prev != null) { ed.undo(); undos++; }
        System.out.println("  Undo steps possible: " + undos);
    }
}
