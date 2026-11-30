package hashmaps;

import java.util.*;

public class H3_LongestConsecutive {
    static int longestConsecutive(int[] a) {
        Set<Integer> set = new HashSet<>();
        for (int x : a) set.add(x);
        int best = 0;
        for (int x : set) {
            if (!set.contains(x - 1)) {            // x is the start of a sequence
                int cur = x, len = 1;
                while (set.contains(cur + 1)) { cur++; len++; }
                best = Math.max(best, len);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[] a = {100, 4, 200, 1, 3, 2};
        System.out.println("Array: " + Arrays.toString(a));
        System.out.println("Longest consecutive sequence length: " + longestConsecutive(a));
    }
}
