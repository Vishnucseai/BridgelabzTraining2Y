import java.util.*;

public class Problem3_NQueens {

    static long nodes = 0;      // number of recursive calls (search effort)

    // ---------- (b) Optimised solver: 1-D array + column / diagonal marker arrays ----------
    // board[row] = column of queen in that row
    // cols[c]            : column c used
    // d1[row - col + n-1]: "\" diagonal used   (row - col is constant)
    // d2[row + col]      : "/" diagonal used   (row + col is constant)
    static boolean solve(int row, int n, int[] board, boolean[] cols, boolean[] d1, boolean[] d2,
                         boolean[][] forbidden, boolean firstOnly, List<int[]> sols, boolean trace) {
        nodes++;
        if (row == n) {                              // all queens placed
            sols.add(board.clone());
            return firstOnly;                        // true => stop everything (part d)
        }
        for (int c = 0; c < n; c++) {
            if (forbidden != null && forbidden[row][c]) continue;       // part (e)
            if (cols[c] || d1[row - c + n - 1] || d2[row + c]) continue; // O(1) safety check
            board[row] = c;
            cols[c] = d1[row - c + n - 1] = d2[row + c] = true;          // make choice
            if (trace) System.out.println("place  row=" + row + " col=" + c + "  board=" + show(board, row)
                    + "  cols=" + bits(cols) + " d1=" + bits(d1) + " d2=" + bits(d2));
            if (solve(row + 1, n, board, cols, d1, d2, forbidden, firstOnly, sols, trace)) return true;
            cols[c] = d1[row - c + n - 1] = d2[row + c] = false;         // undo choice
            board[row] = -1;
            if (trace) System.out.println("remove row=" + row + " col=" + c + "  (BACKTRACK)");
        }
        return false;
    }

    static List<int[]> run(int n, boolean[][] forbidden, boolean firstOnly, boolean trace) {
        int[] board = new int[n];
        Arrays.fill(board, -1);
        List<int[]> sols = new ArrayList<>();
        nodes = 0;
        solve(0, n, board, new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1],
              forbidden, firstOnly, sols, trace);
        return sols;
    }

    static String show(int[] b, int upto) {
        StringBuilder s = new StringBuilder("[");
        for (int i = 0; i < b.length; i++) s.append(i <= upto ? b[i] : "-").append(i < b.length - 1 ? "," : "]");
        return s.toString();
    }
    static String bits(boolean[] a) {
        StringBuilder s = new StringBuilder();
        for (boolean x : a) s.append(x ? '1' : '0');
        return s.toString();
    }
    static void print(int[] b) {
        for (int r = 0; r < b.length; r++) {
            StringBuilder s = new StringBuilder();
            for (int c = 0; c < b.length; c++) s.append(b[r] == c ? "Q " : ". ");
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== (a) Search space for 8x8 ===");
        long brute = 1;                       // C(64,8)
        for (int i = 0; i < 8; i++) brute = brute * (64 - i) / (i + 1);
        System.out.println("Any 8 of 64 squares : C(64,8) = " + brute);
        System.out.println("One queen per row   : 8^8     = " + (long) Math.pow(8, 8));
        System.out.println("Row + column unique : 8!      = 40320");
        List<int[]> all = run(8, null, false, false);
        System.out.println("Backtracking: solutions = " + all.size() + ", recursive calls = " + nodes);

        System.out.println("\n=== (c) Trace N=4, first solution ===");
        List<int[]> first = run(4, null, true, true);
        System.out.println("Solution board = " + Arrays.toString(first.get(0)) + "  (calls = " + nodes + ")");
        print(first.get(0));

        System.out.println("\n=== (d) First solution only, N=8 ===");
        List<int[]> one = run(8, null, true, false);
        System.out.println(Arrays.toString(one.get(0)) + "  calls = " + nodes + " (vs full enumeration above)");

        System.out.println("\n=== (e) N=6 with forbidden squares ===");
        boolean[][] f = new boolean[6][6];
        f[0][1] = f[1][3] = f[2][5] = f[4][2] = true;
        System.out.println("Without forbidden: " + run(6, null, false, false).size() + " solutions");
        List<int[]> r = run(6, f, false, false);
        System.out.println("With forbidden   : " + r.size() + " solutions, calls = " + nodes);
        for (int[] s : r) System.out.println(Arrays.toString(s));

        System.out.println("\n=== Solution counts ===");
        for (int n = 1; n <= 10; n++) System.out.println("N=" + n + " -> " + run(n, null, false, false).size());
    }
}
