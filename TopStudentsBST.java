 

/**
 * TopStudentsBST — Binary Search Tree ordered by GPA.
 * Provides In-order traversal (ascending) and findMaxGPA.
 */
public class TopStudentsBST {

    // ── Inner Node Class ──────────────────────────────────────
    public static class BSTNode {
        public double  gpa;
        public int     studentId;
        public String  studentName;
        public BSTNode left, right;

        public BSTNode(double gpa, int id, String name) {
            this.gpa         = gpa;
            this.studentId   = id;
            this.studentName = name;
            this.left = this.right = null;
        }
    }

    // ── Fields ────────────────────────────────────────────────
    private BSTNode root;

    public TopStudentsBST() { root = null; }

    // ─────────────────────────────────────────────────────────
    /**
     * Inserts a student into the BST based on GPA.
     * @param gpa  Key used for ordering
     * @param id   Student ID
     * @param name Student name
     * Complexity: O(log n) average, O(n) worst case
     */
    public void insert(double gpa, int id, String name) {
        root = insertHelper(root, gpa, id, name);
        System.out.printf("  [+] Added to Honor Board: %s (GPA: %.2f)%n", name, gpa);
    }

    private BSTNode insertHelper(BSTNode node, double gpa, int id, String name) {
        if (node == null) return new BSTNode(gpa, id, name);
        if      (gpa < node.gpa) node.left  = insertHelper(node.left,  gpa, id, name);
        else if (gpa > node.gpa) node.right = insertHelper(node.right, gpa, id, name);
        else                     node.left  = insertHelper(node.left,  gpa, id, name); // equal -> left
        return node;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Removes a student from the BST by GPA.
     * @param gpa GPA of the student to remove
     * Complexity: O(log n) average
     */
    public void remove(double gpa) {
        BSTNode found = search(gpa);
        if (found == null) {
            System.out.printf("  [!] No student with GPA %.2f found in tree.%n", gpa);
            return;
        }
        System.out.println("  [-] Removed from Honor Board: " + found.studentName);
        root = removeHelper(root, gpa);
    }

    private BSTNode removeHelper(BSTNode node, double gpa) {
        if (node == null) return null;
        if      (gpa < node.gpa) node.left  = removeHelper(node.left,  gpa);
        else if (gpa > node.gpa) node.right = removeHelper(node.right, gpa);
        else {
            if (node.left  == null) return node.right;
            if (node.right == null) return node.left;
            BSTNode successor = findMinNode(node.right);
            node.gpa         = successor.gpa;
            node.studentId   = successor.studentId;
            node.studentName = successor.studentName;
            node.right       = removeHelper(node.right, successor.gpa);
        }
        return node;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * In-order traversal — prints students sorted ascending by GPA.
     * Complexity: O(n)
     */
    public void inorderDisplay() {
        if (root == null) { System.out.println("  [!] Honor Board is empty."); return; }
        System.out.println("\n  === Honor Board — Sorted by GPA (Ascending) ===");
        System.out.println("  +------------------------+------+-------+");
        System.out.println("  | Name                   |  ID  |  GPA  |");
        System.out.println("  +------------------------+------+-------+");
        inorderHelper(root);
        System.out.println("  +------------------------+------+-------+");
    }

    private void inorderHelper(BSTNode node) {
        if (node == null) return;
        inorderHelper(node.left);
        System.out.printf("  | %-22s | %-4d | %-5.2f |%n",
                          node.studentName, node.studentId, node.gpa);
        inorderHelper(node.right);
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Finds and displays the student with the highest GPA.
     * Complexity: O(log n)
     */
    public void findMaxGPA() {
        if (root == null) { System.out.println("  [!] Honor Board is empty."); return; }
        BSTNode max = findMaxNode(root);
        System.out.println("\n  *** Top Student ***");
        System.out.println("  Name : " + max.studentName);
        System.out.println("  ID   : " + max.studentId);
        System.out.printf ("  GPA  : %.2f%n", max.gpa);
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Searches for a student by GPA.
     * @param gpa GPA to search for
     * @return BSTNode if found, null otherwise
     * Complexity: O(log n) average
     */
    public BSTNode search(double gpa) { return searchHelper(root, gpa); }

    private BSTNode searchHelper(BSTNode node, double gpa) {
        if (node == null)      return null;
        if (gpa == node.gpa)  return node;
        if (gpa < node.gpa)   return searchHelper(node.left,  gpa);
        return                        searchHelper(node.right, gpa);
    }

    private BSTNode findMinNode(BSTNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    private BSTNode findMaxNode(BSTNode node) {
        while (node.right != null) node = node.right;
        return node;
    }

    public boolean isEmpty() { return root == null; }
}
