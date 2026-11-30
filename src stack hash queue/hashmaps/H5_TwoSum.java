package hashmaps;

import java.util.*;

public class H5_TwoSum {
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> idx = new HashMap<>();   // value -> index
        for (int i = 0; i < a.length; i++) {
            Integer j = idx.get(target - a[i]);
            if (j != null) return new int[]{j, i};
            idx.put(a[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] a = {2, 7, 11, 15};
        System.out.println("Array: " + Arrays.toString(a) + ", target = 9");
        System.out.println("Indices: " + Arrays.toString(twoSum(a, 9)));
        System.out.println("Array: [3, 2, 4], target = 6 -> " + Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));
    }
}
