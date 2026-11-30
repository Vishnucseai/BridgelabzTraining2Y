package hashmaps;

import java.util.*;

public class H2_PairWithSum {
    static boolean hasPair(int[] a, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int x : a) {
            if (seen.contains(target - x)) return true;
            seen.add(x);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] a = {8, 7, 2, 5, 3, 1};
        System.out.println("Array: " + Arrays.toString(a));
        System.out.println("Target 10 -> " + hasPair(a, 10));
        System.out.println("Target 20 -> " + hasPair(a, 20));
    }
}
