============================================================
  EdTech System — Computer Institute Management (Java)
============================================================

HOW TO RUN ON WINDOWS:
-----------------------
1. Make sure Java JDK is installed.
   Download from: https://www.oracle.com/java/technologies/downloads/
   (Choose: JDK 17 or 21 — Windows x64 Installer)

2. Double-click  run.bat
   OR open CMD in this folder and type:

   run.bat

MANUAL COMPILE & RUN (CMD):
-----------------------------
   javac -d out src\edtech\StudentList.java src\edtech\RegistrationQueue.java src\edtech\OperationStack.java src\edtech\TopStudentsBST.java src\edtech\Main.java
   java -cp out edtech.Main

PROJECT STRUCTURE:
-------------------
EdTech_Java/
  src/edtech/
    StudentList.java       <- Phase 1: Linked List
    RegistrationQueue.java <- Phase 2: Queue (FIFO)
    OperationStack.java    <- Phase 3: Stack (LIFO)
    TopStudentsBST.java    <- Phase 4: BST + In-order
    Main.java              <- Menu System
  run.bat                  <- One-click build & run
  out/                     <- Compiled .class files (auto-created)
============================================================
