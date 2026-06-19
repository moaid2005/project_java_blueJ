 

import java.util.Scanner;

/**
 * Main entry point — EdTech System (Computer Institute Management)
 * Implements: Linked List | Queue (FIFO) | Stack (LIFO) | BST
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);

    // ── Helper: read int safely ───────────────────────────────
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                return v;
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid integer.");
            }
        }
    }

    // ── Helper: read double safely ────────────────────────────
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v < 0.0 || v > 4.0) { System.out.println("  [!] GPA must be between 0.0 and 4.0."); continue; }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.");
            }
        }
    }

    private static void pause() {
        System.out.print("\n  Press Enter to continue...");
        sc.nextLine();
    }

    // ═══════════════════════════════════════════════════════════
    //  Phase 1 — Student List (Linked List)
    // ═══════════════════════════════════════════════════════════
    private static void menuStudentList(StudentList list, OperationStack opStack) {
        int choice;
        do {
            System.out.println("\n  +------------------------------------------+");
            System.out.println("  |   Phase 1: Student Management (List)     |");
            System.out.println("  +------------------------------------------+");
            System.out.println("  | 1. Add Student                           |");
            System.out.println("  | 2. Remove Student                        |");
            System.out.println("  | 3. Search Student                        |");
            System.out.println("  | 4. Display All Students                  |");
            System.out.println("  | 0. Back                                  |");
            System.out.println("  +------------------------------------------+");
            choice = readInt("  Choice: ");

            switch (choice) {
                case 1 -> {
                    int    id   = readInt("  Student ID  : ");
                    System.out.print("  Student Name : "); String name = sc.nextLine().trim();
                    double gpa  = readDouble("  GPA (0-4.0) : ");
                    if (list.addStudent(id, name, gpa))
                        opStack.push("Added student: " + name, id);
                }
                case 2 -> {
                    int id = readInt("  Student ID to remove: ");
                    StudentList.StudentNode s = list.findStudent(id);
                    if (s != null) {
                        String saved = s.name;
                        if (list.removeStudent(id))
                            opStack.push("Removed student: " + saved, id);
                    } else {
                        list.removeStudent(id);
                    }
                }
                case 3 -> {
                    int id = readInt("  Student ID to search: ");
                    StudentList.StudentNode f = list.findStudent(id);
                    if (f != null)
                        System.out.printf("  [FOUND] Name: %s | GPA: %.2f%n", f.name, f.gpa);
                    else
                        System.out.println("  [!] Student not found.");
                }
                case 4 -> list.displayAll();
                case 0 -> {}
                default -> System.out.println("  [!] Invalid choice.");
            }
            if (choice != 0) pause();
        } while (choice != 0);
    }

    // ═══════════════════════════════════════════════════════════
    //  Phase 2 — Registration Queue (FIFO)
    // ═══════════════════════════════════════════════════════════
    private static void menuQueue(RegistrationQueue queue, OperationStack opStack) {
        int choice;
        do {
            System.out.println("\n  +------------------------------------------+");
            System.out.println("  |   Phase 2: Registration Queue (FIFO)     |");
            System.out.println("  +------------------------------------------+");
            System.out.println("  | 1. Add Request     (Enqueue)             |");
            System.out.println("  | 2. Process Request (Dequeue)             |");
            System.out.println("  | 3. View Next Request (Peek)              |");
            System.out.println("  | 4. Display All Requests                  |");
            System.out.println("  | 0. Back                                  |");
            System.out.println("  +------------------------------------------+");
            choice = readInt("  Choice: ");

            switch (choice) {
                case 1 -> {
                    int id = readInt("  Student ID  : ");
                    System.out.print("  Course Name  : "); String course = sc.nextLine().trim();
                    queue.enqueue(id, course);
                    opStack.push("Enqueued course: " + course, id);
                }
                case 2 -> queue.dequeue();
                case 3 -> queue.peekFront();
                case 4 -> queue.displayQueue();
                case 0 -> {}
                default -> System.out.println("  [!] Invalid choice.");
            }
            if (choice != 0) pause();
        } while (choice != 0);
    }

    // ═══════════════════════════════════════════════════════════
    //  Phase 3 — Operation Stack (LIFO)
    // ═══════════════════════════════════════════════════════════
    private static void menuStack(OperationStack opStack) {
        int choice;
        do {
            System.out.println("\n  +------------------------------------------+");
            System.out.println("  |   Phase 3: Operation Log (Stack LIFO)    |");
            System.out.println("  +------------------------------------------+");
            System.out.println("  | 1. View Last Operation (Peek)            |");
            System.out.println("  | 2. Undo Last Operation (Pop)             |");
            System.out.println("  | 3. Display Full History                  |");
            System.out.println("  | 0. Back                                  |");
            System.out.println("  +------------------------------------------+");
            choice = readInt("  Choice: ");

            switch (choice) {
                case 1 -> opStack.peekTop();
                case 2 -> opStack.pop();
                case 3 -> opStack.displayHistory();
                case 0 -> {}
                default -> System.out.println("  [!] Invalid choice.");
            }
            if (choice != 0) pause();
        } while (choice != 0);
    }

    // ═══════════════════════════════════════════════════════════
    //  Phase 4 — Honor Board (BST)
    // ═══════════════════════════════════════════════════════════
    private static void menuBST(TopStudentsBST bst, StudentList list) {
        int choice;
        do {
            System.out.println("\n  +------------------------------------------+");
            System.out.println("  |   Phase 4: Honor Board (BST)             |");
            System.out.println("  +------------------------------------------+");
            System.out.println("  | 1. Add Student to Honor Board            |");
            System.out.println("  | 2. Remove Student from Board             |");
            System.out.println("  | 3. Display Sorted (In-order Traversal)   |");
            System.out.println("  | 4. Find Top Student (Max GPA)            |");
            System.out.println("  | 5. Search by GPA                         |");
            System.out.println("  | 0. Back                                  |");
            System.out.println("  +------------------------------------------+");
            choice = readInt("  Choice: ");

            switch (choice) {
                case 1 -> {
                    int id = readInt("  Student ID: ");
                    StudentList.StudentNode s = list.findStudent(id);
                    if (s != null) {
                        System.out.println("  [INFO] Auto-loaded from student list.");
                        bst.insert(s.gpa, s.id, s.name);
                    } else {
                        System.out.print("  Student Name : "); String name = sc.nextLine().trim();
                        double gpa = readDouble("  GPA (0-4.0) : ");
                        bst.insert(gpa, id, name);
                    }
                }
                case 2 -> {
                    double gpa = readDouble("  GPA to remove: ");
                    bst.remove(gpa);
                }
                case 3 -> bst.inorderDisplay();
                case 4 -> bst.findMaxGPA();
                case 5 -> {
                    double gpa = readDouble("  GPA to search: ");
                    TopStudentsBST.BSTNode f = bst.search(gpa);
                    if (f != null)
                        System.out.printf("  [FOUND] %s (ID: %d, GPA: %.2f)%n",
                                          f.studentName, f.studentId, f.gpa);
                    else
                        System.out.println("  [!] No student with that GPA in the tree.");
                }
                case 0 -> {}
                default -> System.out.println("  [!] Invalid choice.");
            }
            if (choice != 0) pause();
        } while (choice != 0);
    }

    // ═══════════════════════════════════════════════════════════
    //  Main Menu
    // ═══════════════════════════════════════════════════════════
    public static void main(String[] args) {
        StudentList       studentList = new StudentList();
        RegistrationQueue regQueue    = new RegistrationQueue();
        OperationStack    opStack     = new OperationStack();
        TopStudentsBST    honorBoard  = new TopStudentsBST();

        int choice;
        do {
            System.out.println("\n  ==========================================");
            System.out.println("   EdTech System — Computer Institute Mgmt  ");
            System.out.println("  ==========================================");
            System.out.println("  | 1. Student Management   (Linked List)  |");
            System.out.println("  | 2. Registration Queue   (FIFO)         |");
            System.out.println("  | 3. Operation Log        (Stack LIFO)   |");
            System.out.println("  | 4. Honor Board          (BST)          |");
            System.out.println("  | 0. Exit                                |");
            System.out.println("  ==========================================");
            choice = readInt("  Choice: ");

            switch (choice) {
                case 1 -> menuStudentList(studentList, opStack);
                case 2 -> menuQueue(regQueue, opStack);
                case 3 -> menuStack(opStack);
                case 4 -> menuBST(honorBoard, studentList);
                case 0 -> System.out.println("  Goodbye!");
                default -> System.out.println("  [!] Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
