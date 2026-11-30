package hashmaps;

import java.util.*;

public class H1_ZeroSumSubarrays {
    static List<int[]> zeroSumSubarrays(int[] a) {
        List<int[]> res = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();   // prefix sum -> end indices
        map.computeIfAbsent(0, k -> new ArrayList<>()).add(-1);
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            if (map.containsKey(sum))
                for (int start : map.get(sum)) res.add(new int[]{start + 1, i});
            map.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        System.out.println("Array: " + Arrays.toString(a));
        for (int[] r : zeroSumSubarrays(a))
            System.out.println("Subarray [" + r[0] + ".." + r[1] + "] = "
                + Arrays.toString(Arrays.copyOfRange(a, r[0], r[1] + 1)));
    }
}
