import hashmaps.*;
import stacksqueues.*;

public class Main {
    static void run(String title, Runnable r) {
        System.out.println("=== " + title + " ===");
        r.run();
        System.out.println();
    }

    public static void main(String[] args) {
        String[] none = {};
        run("S1 Queue Using Stacks",     () -> S1_QueueUsingStacks.main(none));
        run("S2 Sort a Stack",           () -> S2_SortStack.main(none));
        run("S3 Stock Span",             () -> S3_StockSpan.main(none));
        run("S4 Sliding Window Maximum", () -> S4_SlidingWindowMax.main(none));
        run("S5 Circular Tour",          () -> S5_CircularTour.main(none));
        run("H1 Zero Sum Subarrays",     () -> H1_ZeroSumSubarrays.main(none));
        run("H2 Pair With Given Sum",    () -> H2_PairWithSum.main(none));
        run("H3 Longest Consecutive",    () -> H3_LongestConsecutive.main(none));
        run("H4 Custom Hash Map",        () -> H4_CustomHashMap.main(none));
        run("H5 Two Sum",                () -> H5_TwoSum.main(none));
    }
}
