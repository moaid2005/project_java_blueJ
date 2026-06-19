@echo off
echo ==========================================
echo  EdTech System - Build and Run
echo ==========================================

REM Compile all Java files
echo Compiling...
javac -d out src\edtech\StudentList.java src\edtech\RegistrationQueue.java src\edtech\OperationStack.java src\edtech\TopStudentsBST.java src\edtech\Main.java

IF %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Compilation failed. Make sure Java JDK is installed.
    echo Download from: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b
)

echo [OK] Compilation successful!
echo.
echo Running EdTech System...
echo ==========================================
java -cp out edtech.Main

pause
