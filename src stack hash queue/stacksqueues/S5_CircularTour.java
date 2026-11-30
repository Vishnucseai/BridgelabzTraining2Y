package stacksqueues;

import java.util.*;

public class S5_CircularTour {
    // Returns starting pump index, or -1 if the tour is impossible
    static int startingPump(int[] petrol, int[] dist) {
        int n = petrol.length;
        Queue<Integer> q = new ArrayDeque<>();   // pumps in the current tour
        int surplus = 0;
        for (int next = 0; next < 2 * n; next++) {
            int cur = next % n;
            q.add(cur);                                   // go to the next pump
            surplus += petrol[cur] - dist[cur];
            while (surplus < 0 && !q.isEmpty()) {         // not enough petrol:
                int p = q.poll();                         // drop the starting pump
                surplus -= petrol[p] - dist[p];
            }
            if (q.size() == n) return q.peek();           // covered the full circle
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] dist   = {6, 5, 3, 5};
        System.out.println("Petrol   : " + Arrays.toString(petrol));
        System.out.println("Distance : " + Arrays.toString(dist));
        System.out.println("Start at pump index: " + startingPump(petrol, dist));
        System.out.println("Impossible case    : " + startingPump(new int[]{1, 2}, new int[]{3, 4}));
    }
}
