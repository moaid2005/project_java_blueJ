 

/**
 * RegistrationQueue — FIFO Queue for handling course registration requests.
 * First request in is the first to be processed.
 */
public class RegistrationQueue {

    // ── Inner Node Class ──────────────────────────────────────
    private static class QueueNode {
        int       studentId;
        String    courseName;
        QueueNode next;

        QueueNode(int id, String course) {
            this.studentId  = id;
            this.courseName = course;
            this.next       = null;
        }
    }

    // ── Fields ────────────────────────────────────────────────
    private QueueNode front;
    private QueueNode rear;
    private int       size;

    public RegistrationQueue() {
        front = rear = null;
        size  = 0;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Adds a registration request to the rear of the queue.
     * @param studentId  Student ID
     * @param courseName Course being requested
     * Complexity: O(1)
     */
    public void enqueue(int studentId, String courseName) {
        QueueNode node = new QueueNode(studentId, courseName);
        if (rear == null) { front = rear = node; }
        else              { rear.next = node; rear = node; }
        size++;
        System.out.println("  [+] Enqueued: Student(" + studentId + ") -> " + courseName);
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Processes (removes) the front registration request.
     * @return true if successful, false if queue is empty
     * Complexity: O(1)
     */
    public boolean dequeue() {
        if (isEmpty()) { System.out.println("  [!] Queue is empty."); return false; }
        System.out.println("  [✓] Processed: Student(" + front.studentId
                           + ") -> " + front.courseName);
        front = front.next;
        if (front == null) rear = null;
        size--;
        return true;
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Shows the front request without removing it.
     * Complexity: O(1)
     */
    public void peekFront() {
        if (isEmpty()) { System.out.println("  [!] Queue is empty."); return; }
        System.out.println("  [>] Next request: Student(" + front.studentId
                           + ") -> " + front.courseName);
    }

    // ─────────────────────────────────────────────────────────
    /**
     * Displays all pending registration requests.
     * Complexity: O(n)
     */
    public void displayQueue() {
        if (isEmpty()) { System.out.println("  [!] No pending requests."); return; }
        System.out.println("\n  === Registration Queue (FIFO) — " + size + " request(s) ===");
        System.out.print("  [FRONT] ");
        QueueNode cur = front;
        int i = 1;
        while (cur != null) {
            System.out.print(i++ + ". Student(" + cur.studentId + ")->" + cur.courseName);
            if (cur.next != null) System.out.print("  =>  ");
            cur = cur.next;
        }
        System.out.println(" [REAR]");
    }

    public boolean isEmpty() { return front == null; }
    public int     getSize() { return size; }
}
