 

/**
 * StudentList — Singly Linked List to manage student records.
 * Supports add, remove, search, and display operations.
 */
public class StudentList {

    // ── Inner Node Class ──────────────────────────────────────
    public static class StudentNode {
        public int    id;
        public String name;
        public double gpa;
        public StudentNode next;

        public StudentNode(int id, String name, double gpa) {
            this.id   = id;
            this.name = name;
            this.gpa  = gpa;
            this.next = null;
        }
    }

    // ── Fields ────────────────────────────────────────────────
    private StudentNode head;
    private int         count;

    public StudentList() {
        head  = null;
        count = 0;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Adds a new student at the end of the list.
     * @param id   Unique student ID
     * @param name Student name
     * @param gpa  GPA (0.0 – 4.0)
     * @return true if added, false if ID already exists
     * Complexity: O(n)
     */
    public boolean addStudent(int id, String name, double gpa) {
        if (findStudent(id) != null) {
            System.out.println("  [!] Student ID " + id + " already exists.");
            return false;
        }
        StudentNode newNode = new StudentNode(id, name, gpa);
        if (head == null) {
            head = newNode;
        } else {
            StudentNode cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = newNode;
        }
        count++;
        System.out.println("  [+] Added student: " + name + " (ID: " + id + ")");
        return true;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Removes a student by ID.
     * @param id Student ID to remove
     * @return true if found and removed, false otherwise
     * Complexity: O(n)
     */
    public boolean removeStudent(int id) {
        if (head == null) { System.out.println("  [!] List is empty."); return false; }

        if (head.id == id) {
            System.out.println("  [-] Removed student: " + head.name);
            head = head.next;
            count--;
            return true;
        }
        StudentNode prev = head, cur = head.next;
        while (cur != null) {
            if (cur.id == id) {
                System.out.println("  [-] Removed student: " + cur.name);
                prev.next = cur.next;
                count--;
                return true;
            }
            prev = cur; cur = cur.next;
        }
        System.out.println("  [!] Student ID " + id + " not found.");
        return false;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Searches for a student by ID.
     * @param id Student ID
     * @return StudentNode if found, null otherwise
     * Complexity: O(n)
     */
    public StudentNode findStudent(int id) {
        StudentNode cur = head;
        while (cur != null) {
            if (cur.id == id) return cur;
            cur = cur.next;
        }
        return null;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Displays all students in a formatted table.
     * Complexity: O(n)
     */
    public void displayAll() {
        if (head == null) { System.out.println("  [!] No students registered."); return; }
        System.out.println("\n  +--------+----------------------+---------+");
        System.out.println("  |   ID   |         Name         |   GPA   |");
        System.out.println("  +--------+----------------------+---------+");
        StudentNode cur = head;
        while (cur != null) {
            System.out.printf("  | %-6d | %-20s | %-7.2f |%n", cur.id, cur.name, cur.gpa);
            cur = cur.next;
        }
        System.out.println("  +--------+----------------------+---------+");
        System.out.println("  Total students: " + count);
    }

    public int  getCount() { return count; }
    public StudentNode getHead() { return head; }
}
