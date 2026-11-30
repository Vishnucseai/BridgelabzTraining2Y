package circular_roundrobin;

import java.util.ArrayList;
import java.util.List;

/** Q6. Circular Linked List: Round Robin Scheduling Algorithm */
public class RoundRobinScheduler {

    static class Node {
        int pid, burst, priority;
        int remaining, completion;
        Node next;
        Node(int pid, int burst, int priority) {
            this.pid = pid; this.burst = burst; this.priority = priority; this.remaining = burst;
        }
    }

    static class Scheduler {
        private Node tail;   // tail.next == head
        private int size;

        void addProcess(int pid, int burst, int priority) {
            Node n = new Node(pid, burst, priority);
            if (tail == null) { tail = n; n.next = n; }
            else { n.next = tail.next; tail.next = n; tail = n; }
            size++;
        }

        /** Removes a process by ID. Returns the removed node (or null). */
        Node removeProcess(int pid) {
            if (tail == null) return null;
            Node prev = tail, cur = tail.next;
            for (int i = 0; i < size; i++) {
                if (cur.pid == pid) {
                    if (size == 1) tail = null;
                    else { prev.next = cur.next; if (cur == tail) tail = prev; }
                    size--;
                    return cur;
                }
                prev = cur; cur = cur.next;
            }
            return null;
        }

        void displayQueue() {
            if (tail == null) { System.out.println("  Queue: (empty)"); return; }
            StringBuilder sb = new StringBuilder("  Queue: ");
            Node cur = tail.next;
            do {
                sb.append("P").append(cur.pid).append("(rem=").append(cur.remaining).append(") ");
                cur = cur.next;
            } while (cur != tail.next);
            System.out.println(sb);
        }

        void simulate(int quantum) {
            List<Node> finished = new ArrayList<>();
            int time = 0, round = 1;
            System.out.println("Time quantum = " + quantum + "\n");
            while (tail != null) {
                System.out.println("Round " + round++ + ":");
                int n = size;
                Node prev = tail, cur = tail.next;
                for (int i = 0; i < n; i++) {
                    int run = Math.min(quantum, cur.remaining);
                    time += run;
                    cur.remaining -= run;
                    System.out.println("  P" + cur.pid + " runs for " + run + " (time = " + time + ")");
                    if (cur.remaining == 0) {
                        cur.completion = time;
                        finished.add(cur);
                        Node done = cur;
                        removeProcess(done.pid);                       // remove after execution
                        // prev stays the same; continue with the node after the removed one
                        cur = (tail == null) ? null : prev.next;
                    } else {
                        prev = cur;
                        cur = cur.next;
                    }
                }
                displayQueue();
                System.out.println();
            }
            printAverages(finished);
        }

        private void printAverages(List<Node> finished) {
            double totalWait = 0, totalTat = 0;
            System.out.printf("%-8s %-8s %-12s %-12s%n", "PID", "Burst", "Turnaround", "Waiting");
            for (Node p : finished) {
                int tat = p.completion;            // all processes arrive at time 0
                int wait = tat - p.burst;
                totalWait += wait; totalTat += tat;
                System.out.printf("P%-7d %-8d %-12d %-12d%n", p.pid, p.burst, tat, wait);
            }
            System.out.printf("%nAverage waiting time     : %.2f%n", totalWait / finished.size());
            System.out.printf("Average turn-around time : %.2f%n", totalTat / finished.size());
        }
    }

    public static void main(String[] args) {
        Scheduler s = new Scheduler();
        s.addProcess(1, 10, 2);
        s.addProcess(2, 5, 1);
        s.addProcess(3, 8, 3);
        s.simulate(3);
    }
}
