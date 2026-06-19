 

/**
 * OperationStack — LIFO Stack that tracks all system operations.
 * Supports Undo (pop) functionality.
 */
public class OperationStack {

    // ── Inner Node Class ──────────────────────────────────────
    private static class StackNode {
        String    description;
        int       studentId;
        StackNode next;

        StackNode(String desc, int id) {
            this.description = desc;
            this.studentId   = id;
            this.next        = null;
        }
    }

    // ── Fields ────────────────────────────────────────────────
    private StackNode top;
    private int       size;

    public OperationStack() {
        top  = null;
        size = 0;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Pushes a new operation onto the top of the stack.
     * @param description Operation description
     * @param studentId   Related student ID
     * Complexity: O(1)
     */
    public void push(String description, int studentId) {
        StackNode node = new StackNode(description, studentId);
        node.next = top;
        top       = node;
        size++;
        System.out.println("  [LOG] Operation recorded: " + description);
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Removes the top operation (Undo).
     * @return true if successful, false if stack is empty
     * Complexity: O(1)
     */
    public boolean pop() {
        if (isEmpty()) { System.out.println("  [!] No operations to undo."); return false; }
        System.out.println("  [UNDO] Reversed: " + top.description
                           + " (Student: " + top.studentId + ")");
        top = top.next;
        size--;
        return true;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Shows the most recent operation without removing it.
     * Complexity: O(1)
     */
    public void peekTop() {
        if (isEmpty()) { System.out.println("  [!] Stack is empty."); return; }
        System.out.println("  [TOP] Last operation: " + top.description
                           + " (Student: " + top.studentId + ")");
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Displays the full operation history (newest first).
     * Complexity: O(n)
     */
    public void displayHistory() {
        if (isEmpty()) { System.out.println("  [!] Operation log is empty."); return; }
        System.out.println("\n  === Operation History (LIFO) — " + size + " operation(s) ===");
        StackNode cur = top;
        int i = 1;
        while (cur != null) {
            System.out.println("  " + i++ + ". [Student " + cur.studentId
                               + "] " + cur.description);
            cur = cur.next;
        }
    }

    public boolean isEmpty() { return top == null; }
    public int     getSize() { return size; }
}
