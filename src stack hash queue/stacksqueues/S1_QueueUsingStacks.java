package stacksqueues;

import java.util.*;

public class S1_QueueUsingStacks {
    static class MyQueue {
        private final Deque<Integer> in = new ArrayDeque<>();   // enqueue stack
        private final Deque<Integer> out = new ArrayDeque<>();  // dequeue stack

        void enqueue(int x) { in.push(x); }

        private void shift() {
            if (out.isEmpty())
                while (!in.isEmpty()) out.push(in.pop());
        }

        int dequeue() {
            shift();
            if (out.isEmpty()) throw new RuntimeException("Queue Underflow");
            return out.pop();
        }

        int peek() {
            shift();
            if (out.isEmpty()) throw new RuntimeException("Queue is empty");
            return out.peek();
        }

        boolean isEmpty() { return in.isEmpty() && out.isEmpty(); }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println("Dequeue: " + q.dequeue());
        q.enqueue(4);
        System.out.println("Peek:    " + q.peek());
        System.out.println("Dequeue: " + q.dequeue());
        System.out.println("Dequeue: " + q.dequeue());
        System.out.println("Dequeue: " + q.dequeue());
        System.out.println("isEmpty: " + q.isEmpty());
    }
}
