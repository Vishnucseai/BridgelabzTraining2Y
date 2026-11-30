package stacksqueues;

import java.util.*;

public class S2_SortStack {
    // Sort so that the smallest element is at the bottom and the largest on top
    static void sortStack(Deque<Integer> st) {
        if (st.isEmpty()) return;
        int top = st.pop();          // remove top
        sortStack(st);               // sort the rest
        insertSorted(st, top);       // put it back at the right place
    }

    static void insertSorted(Deque<Integer> st, int x) {
        if (st.isEmpty() || st.peek() <= x) { st.push(x); return; }
        int t = st.pop();
        insertSorted(st, x);
        st.push(t);
    }

    public static void main(String[] args) {
        Deque<Integer> st = new ArrayDeque<>();
        for (int v : new int[]{34, 3, 31, 98, 92, 23}) st.push(v);
        System.out.println("Before (top first): " + st);
        sortStack(st);
        System.out.println("After  (top first): " + st);
    }
}
