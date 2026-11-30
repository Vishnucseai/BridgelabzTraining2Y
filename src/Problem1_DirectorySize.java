import java.util.*;

public class Problem1_DirectorySize {

    // ---------- Model: a file or a directory ----------
    static class Node {
        String name;
        int sizeKb;                 // only used for files
        boolean isDir;
        List<Node> children = new ArrayList<>();
        Node linkTarget;            // non-null => symbolic link

        Node(String name, int sizeKb) { this.name = name; this.sizeKb = sizeKb; }
        Node(String name) { this.name = name; this.isDir = true; }
        Node add(Node c) { children.add(c); return this; }
    }

    static int depth = 0;           // only for the trace printing

    // ---------- (a) Recursive solution (cycle-safe, see part e) ----------
    static int totalSize(Node n, Set<Node> visiting) {
        String pad = "  ".repeat(depth);
        // Symbolic link: never follow it (breaks cycles)
        if (n.linkTarget != null) {
            System.out.println(pad + "skip symlink " + n.name);
            return 0;
        }
        // BASE CASE: a plain file -> its own size
        if (!n.isDir) {
            System.out.println(pad + "file " + n.name + " -> " + n.sizeKb);
            return n.sizeKb;
        }
        // Guard for cycles (same directory reached twice on the current path)
        if (!visiting.add(n)) return 0;

        System.out.println(pad + "CALL  totalSize(" + n.name + "/)");
        int sum = 0;
        depth++;
        // RECURSIVE CASE: size of dir = sum of sizes of everything inside it
        for (Node child : n.children) sum += totalSize(child, visiting);
        depth--;
        System.out.println(pad + "RETURN " + n.name + "/ = " + sum);
        visiting.remove(n);          // backtrack: leave the directory
        return sum;
    }

    // ---------- (d) Iterative solution using an explicit stack ----------
    static int totalSizeIterative(Node root) {
        int sum = 0;
        Deque<Node> stack = new ArrayDeque<>();
        Set<Node> seen = new HashSet<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Node n = stack.pop();
            if (n.linkTarget != null || !seen.add(n)) continue;
            if (n.isDir) for (Node c : n.children) stack.push(c);
            else sum += n.sizeKb;
        }
        return sum;
    }

    public static void main(String[] args) {
        Node guides = new Node("guides").add(new Node("setup.pdf", 200));
        Node src  = new Node("src").add(new Node("main.java", 100)).add(new Node("utils.java", 50));
        Node docs = new Node("docs").add(new Node("readme.txt", 10)).add(guides);
        Node project = new Node("project").add(src).add(docs).add(new Node("config.xml", 20));

        System.out.println("=== Recursive trace ===");
        int total = totalSize(project, new HashSet<>());
        System.out.println("\nRecursive total = " + total + " KB");
        System.out.println("Iterative total = " + totalSizeIterative(project) + " KB");

        // (e) add a symlink that points back to the root -> would loop forever if followed
        Node loop = new Node("loop_to_project");
        loop.linkTarget = project;
        guides.add(loop);
        System.out.println("\n=== With cyclic symlink ===");
        depth = 0;
        System.out.println("Total = " + totalSize(project, new HashSet<>()) + " KB (no infinite recursion)");
    }
}
