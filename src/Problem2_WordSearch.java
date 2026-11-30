import java.util.*;

public class Problem2_WordSearch {

    static final char[][] GRID = {
        {'C','A','T','S'},
        {'O','R','E','A'},
        {'D','E','A','M'},
        {'E','L','L','S'}
    };
    // 8 directions: horizontal, vertical, diagonal
    static final int[] DR = {-1,-1,-1, 0, 0, 1, 1, 1};
    static final int[] DC = {-1, 0, 1,-1, 1,-1, 0, 1};

    static int calls = 0;

    // ---------- (a) Decide: can the word be formed? ----------
    // STATE   : (row, col, index of letter we are matching, visited[][])
    // CHOICES : the 8 neighbours of (row, col)
    // CONSTRAINT: inside grid, not visited, letter == word[index]
    // GOAL    : index == word.length()
    static boolean dfs(char[][] g, String w, int r, int c, int idx, boolean[][] vis, String indent) {
        calls++;
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length) return false;  // outside
        if (vis[r][c] || g[r][c] != w.charAt(idx)) return false;                 // constraint fails

        System.out.println(indent + "choose " + g[r][c] + "(" + r + "," + c + ")");
        if (idx == w.length() - 1) {                                             // GOAL
            System.out.println(indent + "  GOAL reached!");
            return true;
        }
        vis[r][c] = true;                                                        // make choice
        for (int d = 0; d < 8; d++)
            if (dfs(g, w, r + DR[d], c + DC[d], idx + 1, vis, indent + "  ")) {
                vis[r][c] = false;
                return true;
            }
        vis[r][c] = false;                                                       // undo choice
        System.out.println(indent + "  backtrack from " + g[r][c] + "(" + r + "," + c + ")");
        return false;
    }

    static boolean exists(char[][] g, String w) {
        boolean[][] vis = new boolean[g.length][g[0].length];
        for (int r = 0; r < g.length; r++)
            for (int c = 0; c < g[0].length; c++)
                if (g[r][c] == w.charAt(0) && dfs(g, w, r, c, 0, vis, "")) return true;
        return false;
    }

    // ---------- (e) Find ALL ways: keep a path list, don't stop at first success ----------
    static void dfsAll(char[][] g, String w, int r, int c, int idx, boolean[][] vis,
                       Deque<String> path, List<String> out) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length) return;
        if (vis[r][c] || g[r][c] != w.charAt(idx)) return;
        vis[r][c] = true;
        path.addLast(g[r][c] + "(" + r + "," + c + ")");
        if (idx == w.length() - 1) out.add(String.join(" -> ", path));
        else for (int d = 0; d < 8; d++) dfsAll(g, w, r + DR[d], c + DC[d], idx + 1, vis, path, out);
        path.removeLast();                  // undo
        vis[r][c] = false;                  // undo
    }

    static List<String> allPaths(char[][] g, String w) {
        List<String> out = new ArrayList<>();
        boolean[][] vis = new boolean[g.length][g[0].length];
        for (int r = 0; r < g.length; r++)
            for (int c = 0; c < g[0].length; c++)
                dfsAll(g, w, r, c, 0, vis, new ArrayDeque<>(), out);
        return out;
    }

    public static void main(String[] args) {
        System.out.println("=== Trace for DREAM ===");
        boolean found = exists(GRID, "DREAM");
        System.out.println("\nDREAM found? " + found + "   (dfs calls: " + calls + ")");

        System.out.println("\n=== All paths for DREAM ===");
        List<String> paths = allPaths(GRID, "DREAM");
        for (String p : paths) System.out.println(p);
        System.out.println("Total ways = " + paths.size());
    }
}
