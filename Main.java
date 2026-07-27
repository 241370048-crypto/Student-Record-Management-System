import java.io.*;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    private static final String RECORD_FILE = "record.txt";
    private static final String LINE = "==========================================================================================";
    private static final String DASH = "------------------------------------------------------------------------------------------";

    public static void main(String[] args) {
        Recordmanagement rm = new Recordmanagement();
        Scanner scanner = new Scanner(System.in);
        
        // ensureRecordsLoaded()
        ensureRecordsLoaded(rm);

        // printWelcomeScreen()
        printWelcomeScreen();

        while (true) {
            // printMainMenu()
            printMainMenu();

            // readValidMenuChoice()
            int choice = readValidMenuChoice(scanner, "\tEnter your choice: ", 1, 9);

            if (choice == 1) {
                // insertStudentRecord()
                insertStudentRecord(rm, scanner);
            } else if (choice == 2) {
                // deleteStudentRecord()
                deleteStudentRecord(rm, scanner);
            } else if (choice == 3) {
                // viewAllStudentRecords()
                viewAllStudentRecords(rm);
            } else if (choice == 4) {
                // editRecord()
                rm.editRecord();
            } else if (choice == 5) {
                // searchStudentRecord()
                searchStudentRecord(rm, scanner);
            } else if (choice == 6) {
                // levelOrderTraversal()
                rm.levelOrderTraversal();
            } else if (choice == 7) {
                // clearAllData()
                clearAllData(rm);
            } else if (choice == 8) {
                // runAdvancedOperations()
                runAdvancedOperations(rm, scanner);
                continue;
            } else if (choice == 9) {
                // saveRecordsToFile()
                saveRecordsToFile(rm);
                // printGoodbyeScreen()
                printGoodbyeScreen();
                System.exit(0);
            }

            // askContinue()
            if (!askContinue(scanner)) {
                // saveRecordsToFile()
                saveRecordsToFile(rm);
                // printGoodbyeScreen()
                printGoodbyeScreen();
                System.exit(0);
            }
        } // while
    }// main

    // ==================== UI SCREENS ====================

    private static void printWelcomeScreen() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("|                                                                                        |");
        System.out.println("|                     STUDENT RECORD MANAGEMENT SYSTEM                                   |");
        System.out.println("|                          Developed as DSA Project                                      |");
        System.out.println("|                                                                                        |");
        System.out.println(LINE);
        System.out.println();
    }// printWelcomeScreen

    private static void printMainMenu() {
        System.out.println("\n" + LINE);
        System.out.println("                                MAIN MENU");
        System.out.println(LINE);
        System.out.println("  1.  Insert Student Record");
        System.out.println("  2.  Delete Student Record");
        System.out.println("  3.  View All Student Records");
        System.out.println("  4.  Edit Any Student Records");
        System.out.println("  5.  Search Any Student Records");
        System.out.println("  6.  Display Department-wise Sorted Records");
        System.out.println("  7.  Clear All Records");
        System.out.println("  8.  Advanced Operations (Custom Methods Menu)");
        System.out.println("  9.  Exit");
        System.out.println(DASH);
    }// printMainMenu

    private static void printAdvancedMenu() {
        System.out.println("\n" + LINE);
        System.out.println("                      ADVANCED & CUSTOM OPERATIONS");
        System.out.println(LINE);

        System.out.println("   --- ARIBA ---");
        System.out.println("   1.  Bubble Sort by Marks");
        System.out.println("   2.  Show Top 5 Students");
        System.out.println("   3.  Check Duplicate Roll Number");
        System.out.println("   4.  Quick Sort Demo");
        System.out.println();

        System.out.println("   --- ZAINAB ---");
        System.out.println("   5.  Find Lowest Marks Student");
        System.out.println("   6.  Search Students in Marks Range");
        System.out.println("   7.  Search using Hash Table");
        System.out.println("   8.  Find Inorder Successor");
        System.out.println();

        System.out.println("   --- FIZA ---");
        System.out.println("   9.  Calculate Load Factor");
        System.out.println("   10. Copy List to Array");
        System.out.println("   11. Merge Two Lists");
        System.out.println("   12. Reverse Student List");
        System.out.println();

        System.out.println("   --- HYEDA ---");
        System.out.println("   13. Linear Probing Collision Handling");
        System.out.println("   14. Build Max Heap");
        System.out.println("   15. Extract Topper (Max Heap)");
        System.out.println("   16. Count Leaf Nodes");
        System.out.println();

        System.out.println("   --- MEHAK ---");
        System.out.println("   17. Level Order Traversal");
        System.out.println("   18. AVL Left & Right Rotation Demo");
        System.out.println("   19. Check AVL Balance");
        System.out.println("   20. Partition Demonstration");
        System.out.println();

        System.out.println("   21. Go Back to Main Menu");
        System.out.println(LINE);
    }

    private static void printGoodbyeScreen() {
        System.out.println("\n" + LINE);
        System.out.println("|                                                                                        |");
        System.out.println("|            Thank you for using the Student Record Management System!                   |");
        System.out.println("|                          Goodbye & Have a Great Day!                                   |");
        System.out.println("|                                                                                        |");
        System.out.println(LINE + "\n");
    }

    // ==================== INPUT VALIDATION HELPERS ====================

    private static int readValidMenuChoice(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // fall through to error message
            }
            System.out.println("[ERROR] Invalid choice. Please enter a number between " + min + " and " + max + ".");
        }
    }

    private static String readValidName(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = scanner.nextLine().trim();
            if (!name.isEmpty() && name.matches("[a-zA-Z ]+")) {
                return name;
            }
            System.out.println("[ERROR] Invalid name. Only alphabets and spaces are allowed.");
        }
    }

    private static int readValidMarks(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int marks = Integer.parseInt(input);
                if (marks >= min && marks <= max) {
                    return marks;
                }
            } catch (NumberFormatException e) {
                // fall through to error message
            }
            System.out.println("[ERROR] Marks must be between " + min + " and " + max + ".");
        }
    }

    private static String readValidDepartment(Scanner scanner, String prompt) {
        String[] valid = {"Medical", "Engineering", "ICS", "FA" };
        while (true) {
            System.out.print(prompt);
            String dept = scanner.nextLine().trim();
            for (String v : valid) {
                if (v.equalsIgnoreCase(dept)) {
                    return v;
                }
            }
            System.out.println("[ERROR] Invalid department. Valid options: Medical, Engineering, ICS, FA");
        }
    }

    private static String readValidGender(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String gender = scanner.nextLine().trim();
            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female")) {
                return gender.substring(0, 1).toUpperCase() + gender.substring(1).toLowerCase();
            }
            System.out.println("[ERROR] Invalid gender. Please enter Male or Female.");
        }
    }

    private static String readValidPhone(Scanner scanner, String prompt) {
    while (true) {
        System.out.print(prompt);
        String phone = scanner.nextLine().trim();

        if (phone.matches("[0-9]{11}")) {
            return phone;
        }

        System.out.println("[ERROR] Invalid phone number. Phone number must be exactly 11 digits.");
    }
}

    private static int readValidRollNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int roll = Integer.parseInt(input);
                if (roll > 0) {
                    return roll;
                }
            } catch (NumberFormatException e) {
                // fall through to error message
            }
            System.out.println("[ERROR] Invalid input. Please enter a valid roll number.");
        }
    }
    private static char readValidSection(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String section = scanner.nextLine().trim().toUpperCase();
            if (section.length() == 1 && "ABCD".contains(section)) {
                return section.charAt(0);
            }
            System.out.println("[ERROR] Invalid section. Please enter A, B, C, or D.");
        }
    }

    private static boolean askContinue(Scanner scanner) {
        while (true) {
            System.out.print("\nDo you want to continue using the Student Record Management System? (Y/N) : ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Y")) {
                return true;
            } else if (input.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("[ERROR] Invalid input. Please enter Y or N.");
        }
    }

    private static boolean askAdvancedContinue(Scanner scanner) {
        while (true) {
            System.out.print("\nDo you want to perform another Advanced Operation? (Y/N) : ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Y")) {
                return true;
            } else if (input.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("[ERROR] Invalid input. Please enter Y or N.");
        }
    }

    // ==================== CRUD OPERATIONS ====================

    private static void insertStudentRecord(Recordmanagement rm, Scanner scanner) {
        System.out.println("\n" + LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - INSERT NEW STUDENT");
        System.out.println(LINE + "\n");

        // readValidName()
        String name = readValidName(scanner, "Enter Student Name                           : ");

        // readValidMarks()
        int marks = readValidMarks(scanner, "Enter Marks (0-1100)                         : ", 0, 1100);

        if (marks < 450) {
            System.out.println("\n[REJECTED] Student is NOT eligible for admission.");
            System.out.println("           Marks must be greater than or equal to 450.");
            System.out.println(LINE + "\n");
            return;
        }

        // readValidDepartment()
        String department = readValidDepartment(scanner, "Enter Department (Medical/Engineering/ICS/FA) : ");

        System.out.print("Enter Address                                : ");
        String address = scanner.nextLine().trim();
        while (address.isEmpty()) {
            System.out.println("[ERROR] Address cannot be empty.");
            System.out.print("Enter Address                                : ");
            address = scanner.nextLine().trim();
        }

        // readValidPhone()
        String phoneNumber = readValidPhone(scanner, "Enter Phone Number (0-11 digits)             : ");

        // readValidGender()
        String gender = readValidGender(scanner, "Enter Gender (Male/Female)                   : ");
        // insert()
        int assignedRoll = rm.insert(name, marks, department, address, phoneNumber, gender, 0, ' ');
        // saveRecordsToFile()
        saveRecordsToFile(rm);

        char assignedSection = ' ';
        if (department.equalsIgnoreCase("Medical")) {
            assignedSection = 'A';
        } else if (department.equalsIgnoreCase("Engineering")) {
            assignedSection = 'B';
        } else if (department.equalsIgnoreCase("ICS")) {
            assignedSection = 'C';
        } else if (department.equalsIgnoreCase("FA")) {
            assignedSection = 'D';
        }

        System.out.println("\n[SUCCESS] Student record inserted successfully!");
        System.out.println("          Assigned Roll Number : " + assignedRoll);
        System.out.println("          Assigned Section     : " + assignedSection);
        System.out.println(LINE + "\n");
    }// insertStudentRecord

    private static void deleteStudentRecord(Recordmanagement rm, Scanner scanner) {
        System.out.println("\n" + LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - DELETE STUDENT");
        System.out.println(LINE + "\n");

        // readValidRollNumber()
        int rollNumberToDelete = readValidRollNumber(scanner, "Enter Roll Number to Delete : ");

        // search()
        if (rm.search(rollNumberToDelete)) {
            // deleteRecord()
            rm.deleteRecord(rollNumberToDelete);
            // saveRecordsToFile()
            saveRecordsToFile(rm);
            System.out.println("\n[SUCCESS] Student record deleted successfully!");
        }

        System.out.println(LINE + "\n");
    }// deleteStudentRecord

    private static void searchStudentRecord(Recordmanagement rm, Scanner scanner) {
        System.out.println("\n" + LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - SEARCH STUDENT");
        System.out.println(LINE + "\n");

        // readValidRollNumber()
        int rollNumberToSearch = readValidRollNumber(scanner, "Enter Roll Number to Search : ");

        // search()
        if (rm.search(rollNumberToSearch)) {
            System.out.println("\n[SUCCESS] Student record found!");
        } else {
            System.out.println("\n[INFO] Student with roll number " + rollNumberToSearch + " not found.");
        }

        System.out.println(LINE + "\n");
    }// searchStudentRecord

    private static void viewAllStudentRecords(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - ALL STUDENT RECORDS");
        System.out.println(LINE + "\n");

        System.out.printf("%-20s%-10s%-20s%-20s%-15s%-10s%-10s%-10s%n", "Name", "Marks", "Department", "Address",
                "Contact", "Gender", "Roll No.", "Section");
        System.out.println(DASH);
        // allStudentRecord()
        rm.allStudentRecord();

        System.out.println("\n" + LINE + "\n");
    }// viewAllStudentRecords

    // ==================== FILE OPERATIONS ====================

    private static void ensureRecordsLoaded(Recordmanagement rm) {
        // loadRecordsFromFile()
        loadRecordsFromFile(rm);
    }// ensureRecordsLoaded

    private static void loadRecordsFromFile(Recordmanagement rm) {
        try (BufferedReader reader = new BufferedReader(new FileReader(RECORD_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split(",");
                if (data.length < 8) {
                    continue;
                }
                String name = data[0];
                int marks = Integer.parseInt(data[1]);
                String department = data[2];
                String address = data[3];
                String phoneNumber = data[4];
                String gender = data[5];
                int rollNumber = Integer.parseInt(data[6]);
                char section = data[7].charAt(0);

                // insert()
                rm.insert(name, marks, department, address, phoneNumber, gender, rollNumber, section);
            } // while
        } catch (IOException e) {
            System.out.println("Error loading records from file: " + e.getMessage());
        }
    }// loadRecordsFromFile

    private static void saveRecordsToFile(Recordmanagement rm) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RECORD_FILE))) {
            // saveRecordsToFileHelper()
            saveRecordsToFileHelper(rm.root, writer);
        } catch (IOException e) {
            System.out.println("Error saving records to file: " + e.getMessage());
        }
    }

    private static void saveRecordsToFileHelper(Node root, BufferedWriter writer) throws IOException {
        if (root != null) {
            // saveRecordsToFileHelper()
            saveRecordsToFileHelper(root.left, writer);

            // appendNewRecord()
            appendNewRecord(root, writer);

            // saveRecordsToFileHelper()
            saveRecordsToFileHelper(root.right, writer);
        }
    }

    private static void appendNewRecord(Node node, BufferedWriter writer) throws IOException {
        writer.write(node.name + "," + node.marks + "," + node.department + "," + node.address + "," +
                node.phoneNumber + "," + node.gender + "," + node.rollNo + "," + node.section + "\n");
    }

    private static boolean searchExistingRecord(int rollNumber) {
        try (BufferedReader reader = new BufferedReader(new FileReader(RECORD_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split(",");
                if (data.length < 7) {
                    continue;
                }
                int existingRollNumber = Integer.parseInt(data[6]);
                if (existingRollNumber == rollNumber) {
                    return true;
                }
            } // while
        } catch (IOException e) {
            System.out.println("Error searching records from file: " + e.getMessage());
        }
        return false;
    }// searchExistingRecord

    public static void clearAllData(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - CLEAR ALL RECORDS");
        System.out.println(LINE + "\n");

        rm.root = null;
        rm.studentMap.clear();
        if (rm.root == null) {
            System.out.println("[SUCCESS] All Records Cleared Successfully!");
        }

        try (PrintWriter writer = new PrintWriter("record.txt")) {
            writer.print("");
            System.out.println("[SUCCESS] Data cleared from the record.txt file.");
        } catch (FileNotFoundException e) {
            System.out.println("Error clearing data from file: " + e.getMessage());
        }

        System.out.println(LINE + "\n");
    }// clearAllData

    // ==================== ADVANCED OPERATIONS ====================

    private static void runAdvancedOperations(Recordmanagement rm, Scanner scanner) {
        while (true) {
            // printAdvancedMenu()
            printAdvancedMenu();

            // readValidMenuChoice()
            int opt = readValidMenuChoice(scanner, "  Enter option: ", 1, 21);

            switch (opt) {

                // ========================================
                // ARIBA START
                // ========================================
                case 1:
                    // runBubbleSortDemo()
                    runBubbleSortDemo(rm);
                    break;
                case 2:
                    // runTop5Demo()
                    runTop5Demo(rm);
                    break;
                case 3:
                    // runDuplicateCheckDemo()
                    runDuplicateCheckDemo(rm, scanner);
                    break;
                case 4:
                    // runQuickSortDemo()
                    runQuickSortDemo(rm);
                    break;
                // ========================================
                // ARIBA END
                // ========================================

                // ========================================
                // ZAINAB START
                // ========================================
                case 5:
                    // runLowestMarksDemo()
                    runLowestMarksDemo(rm);
                    break;
                case 6:
                    // runMarksRangeDemo()
                    runMarksRangeDemo(rm, scanner);
                    break;
                case 7:
                    // runHashSearchDemo()
                    runHashSearchDemo(rm, scanner);
                    break;
                case 8:
                    // runSuccessorDemo()
                    runSuccessorDemo(rm, scanner);
                    break;
                // ========================================
                // ZAINAB END
                // ========================================

                // ========================================
                // FIZA START
                // ========================================
                case 9:
                    // runLoadFactorDemo()
                    runLoadFactorDemo(rm);
                    break;
                case 10:
                    // runCopyListDemo()
                    runCopyListDemo(rm);
                    break;
                case 11:
                    // runMergeListsDemo()
                    runMergeListsDemo(rm);
                    break;
                case 12:
                    // runReverseListDemo()
                    runReverseListDemo(rm);
                    break;
                // ========================================
                // FIZA END
                // ========================================

                // ========================================
                // HYEDA START
                // ========================================
                case 13:
                    // runLinearProbingDemo()
                    runLinearProbingDemo(rm);
                    break;
                case 14:
                    // runBuildMaxHeapDemo()
                    runBuildMaxHeapDemo(rm);
                    break;
                case 15:
                    // runExtractTopperDemo()
                    runExtractTopperDemo(rm);
                    break;
                case 16:
                    // runCountLeafNodesDemo()
                    runCountLeafNodesDemo(rm);
                    break;
                // ========================================
                // HYEDA END
                // ========================================

                // ========================================
                // MEHAK START
                // ========================================
                case 17:
                    // runLevelOrderDemo()
                    runLevelOrderDemo(rm);
                    break;
                case 18:
                    // runAVLRotationDemo()
                    runAVLRotationDemo();
                    break;
                case 19:
                    // runCheckAVLBalanceDemo()
                    runCheckAVLBalanceDemo(rm);
                    break;
                case 20:
                    // runPartitionDemo()
                    runPartitionDemo(rm);
                    break;
                // ========================================
                // MEHAK END
                // ========================================

                case 21:
                    return;
                default:
                    break;
            }

            if (opt != 21) {
                // askAdvancedContinue()
                if (!askAdvancedContinue(scanner)) {
                    return;
                }
            }
        }
    }

    // ========================================
    // ARIBA START
    // ========================================

    private static void runBubbleSortDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   ARIBA - BUBBLE SORT OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - BUBBLE SORT BY MARKS");
        System.out.println(LINE);
        System.out.println("Operation      : Sorting student records by marks (Ascending Order)");
        System.out.println("Algorithm      : Bubble Sort");
        System.out.println("Data Source    : Student Records loaded from AVL Tree");
        System.out.println(DASH + "\n");

        java.util.ArrayList<Node> list = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, list);

        if (list.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
            System.out.println(LINE);
            System.out.println("   END OF ARIBA OPERATIONS");
            System.out.println(LINE + "\n");
            return;
        }

        int n = list.size();
        System.out.println("Total Student Records : " + n + "\n");

        System.out.println("--- Original Order (Before Sorting) ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "No.", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < n; i++) {
            Node nd = list.get(i);
            System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", (i + 1), nd.rollNo, nd.name, nd.department, nd.marks);
        }

        System.out.println("\nSorting using Bubble Sort algorithm...\n");

        // bubbleSortByMarks()
        Recordmanagement.bubbleSortByMarks(list);

        System.out.println("--- Sorted Order (Ascending by Marks) ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "Rank", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < n; i++) {
            Node nd = list.get(i);
            System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", (i + 1), nd.rollNo, nd.name, nd.department, nd.marks);
        }

        System.out.println(DASH);
        System.out.println("Total Records Sorted : " + n);
        System.out.println(LINE);
        System.out.println("   END OF ARIBA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runTop5Demo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   ARIBA - TOP 5 STUDENTS OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - TOP 5 STUDENTS");
        System.out.println(LINE);
        System.out.println("Operation      : Displaying Top 5 Students by Highest Marks");
        System.out.println("Data Source    : Student Records loaded from AVL Tree");
        System.out.println(DASH + "\n");

        java.util.ArrayList<Node> listTop = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, listTop);

        if (listTop.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
            System.out.println(LINE);
            System.out.println("   END OF ARIBA OPERATIONS");
            System.out.println(LINE + "\n");
            return;
        }

        java.util.Collections.sort(listTop, (a, b) -> Integer.compare(b.marks, a.marks));
        int limit = Math.min(5, listTop.size());

        System.out.println("Total Student Records : " + listTop.size());
        System.out.println("Displaying Top        : " + limit + " Students\n");

        System.out.println("--- Top " + limit + " Students ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "Rank", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < limit; i++) {
            Node nd = listTop.get(i);
            System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", (i + 1), nd.rollNo, nd.name, nd.department, nd.marks);
        }

        System.out.println(DASH);
        System.out.println("Top " + limit + " out of " + listTop.size() + " total students displayed.");
        System.out.println(LINE);
        System.out.println("   END OF ARIBA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runDuplicateCheckDemo(Recordmanagement rm, Scanner scanner) {
        System.out.println("\n" + LINE);
        System.out.println("   ARIBA - DUPLICATE ROLL NUMBER CHECK OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - DUPLICATE ROLL NUMBER CHECK");
        System.out.println(LINE);
        System.out.println("Operation      : Checking if a Roll Number already exists in AVL Tree");
        System.out.println("Data Source    : Student Records stored in AVL Tree");
        System.out.println(DASH + "\n");

        // readValidRollNumber()
        int roll = readValidRollNumber(scanner, "Enter Roll Number to Check : ");

        System.out.println("\nSearching for Roll Number " + roll + " in AVL Tree...\n");

        // isDuplicateRollNumber()
        boolean isDup = rm.isDuplicateRollNumber(rm.root, roll);

        System.out.println("--- Result ---\n");
        System.out.println("Roll Number    : " + roll);
        if (isDup) {
            System.out.println("Status         : ALREADY ASSIGNED (TAKEN)");
            System.out.println("Description    : Roll Number " + roll + " is already assigned to a student.");
            Node student = rm.studentMap.get(roll);
            if (student != null) {
                System.out.println("\n--- Existing Student Details ---\n");
                System.out.println("Student ID     : " + student.rollNo);
                System.out.println("Name           : " + student.name);
                System.out.println("Department     : " + student.department);
                System.out.println("Marks          : " + student.marks);
                System.out.println("Section        : " + student.section);
            }
        } else {
            System.out.println("Status         : AVAILABLE (UNIQUE)");
            System.out.println("Description    : Roll Number " + roll + " is not assigned and is available for registration.");
        }

        System.out.println("\n" + LINE);
        System.out.println("   END OF ARIBA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runQuickSortDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   ARIBA - QUICK SORT OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - QUICK SORT BY MARKS");
        System.out.println(LINE);
        System.out.println("Operation      : Sorting student records by marks (Descending Order)");
        System.out.println("Algorithm      : Quick Sort (Lomuto Partition)");
        System.out.println("Data Source    : Student Records loaded from AVL Tree");
        System.out.println(DASH + "\n");

        java.util.ArrayList<Node> qsList = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, qsList);

        if (qsList.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
            System.out.println(LINE);
            System.out.println("   END OF ARIBA OPERATIONS");
            System.out.println(LINE + "\n");
            return;
        }

        int n = qsList.size();
        System.out.println("Total Student Records : " + n + "\n");

        System.out.println("--- Original Order (Before Sorting) ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "No.", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < n; i++) {
            Node nd = qsList.get(i);
            System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", (i + 1), nd.rollNo, nd.name, nd.department, nd.marks);
        }

        System.out.println("\nSorting using Quick Sort algorithm...\n");

        // quickSort()
        rm.quickSort(qsList, 0, qsList.size() - 1);

        System.out.println("--- Sorted Order (Descending by Marks) ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "Rank", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < n; i++) {
            Node nd = qsList.get(i);
            System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", (i + 1), nd.rollNo, nd.name, nd.department, nd.marks);
        }

        System.out.println(DASH);
        System.out.println("Total Records Sorted : " + n);
        System.out.println(LINE);
        System.out.println("   END OF ARIBA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    // ========================================
    // ARIBA END
    // ========================================

    // ========================================
    // ZAINAB START
    // ========================================

    private static void runLowestMarksDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   ZAINAB - LOWEST MARKS STUDENT OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - FIND LOWEST MARKS STUDENT");
        System.out.println(LINE);
        System.out.println("Operation      : Finding the student with the lowest marks");
        System.out.println("Algorithm      : BFS Traversal of AVL Tree");
        System.out.println("Data Source    : Student Records stored in AVL Tree");
        System.out.println(DASH + "\n");

        // findLowestMarksStudent()
        Node lowest = rm.findLowestMarksStudent();

        System.out.println("--- Result ---\n");
        if (lowest != null) {
            System.out.println("Student with Lowest Marks Found:");
            System.out.println("--------------------------------------------------");
            System.out.println("Student ID     : " + lowest.rollNo);
            System.out.println("Name           : " + lowest.name);
            System.out.println("Department     : " + lowest.department);
            System.out.println("Marks          : " + lowest.marks);
            System.out.println("Section        : " + lowest.section);
        } else {
            System.out.println("[INFO] No student records found in the database.");
        }

        System.out.println("\n" + LINE);
        System.out.println("   END OF ZAINAB OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runMarksRangeDemo(Recordmanagement rm, Scanner scanner) {
        System.out.println("\n" + LINE);
        System.out.println("   ZAINAB - SEARCH IN MARKS RANGE OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - SEARCH STUDENTS IN MARKS RANGE");
        System.out.println(LINE);
        System.out.println("Operation      : Searching students within a specified marks range");
        System.out.println("Data Source    : Student Records stored in AVL Tree");
        System.out.println(DASH + "\n");

        // readValidMarks()
        int min = readValidMarks(scanner, "Enter Minimum Marks (0-1100) : ", 0, 1100);
        // readValidMarks()
        int max = readValidMarks(scanner, "Enter Maximum Marks (0-1100) : ", 0, 1100);

        while (min > max) {
            System.out.println("[ERROR] Minimum marks cannot be greater than maximum marks. Please re-enter.");
            // readValidMarks()
            min = readValidMarks(scanner, "Enter Minimum Marks (0-1100) : ", 0, 1100);
            // readValidMarks()
            max = readValidMarks(scanner, "Enter Maximum Marks (0-1100) : ", 0, 1100);
        }

        System.out.println("\nSearch Criteria : Marks between " + min + " and " + max + "\n");

        // searchStudentsInRange()
        rm.searchStudentsInRange(min, max);

        System.out.println("\n" + LINE);
        System.out.println("   END OF ZAINAB OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runHashSearchDemo(Recordmanagement rm, Scanner scanner) {
        System.out.println("\n" + LINE);
        System.out.println("   ZAINAB - HASH TABLE SEARCH OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - HASH TABLE SEARCH");
        System.out.println(LINE);
        System.out.println("Operation      : Searching for a student using Hash Table (studentMap)");
        System.out.println("Data Structure : HashMap<Integer, Node>");
        System.out.println("Lookup Time    : O(1) Average Case");
        System.out.println(DASH + "\n");

        // readValidRollNumber()
        int searchRoll = readValidRollNumber(scanner, "Enter Roll Number to Search : ");

        System.out.println("\nSearching Hash Table for Roll Number " + searchRoll + "...\n");

        // searchUsingHashTable()
        Node hashNode = rm.searchUsingHashTable(searchRoll);

        System.out.println("--- Result ---\n");
        if (hashNode != null) {
            System.out.println("Status         : FOUND");
            System.out.println("--------------------------------------------------");
            System.out.println("Student ID     : " + hashNode.rollNo);
            System.out.println("Name           : " + hashNode.name);
            System.out.println("Department     : " + hashNode.department);
            System.out.println("Marks          : " + hashNode.marks);
            System.out.println("Section        : " + hashNode.section);
        } else {
            System.out.println("Status         : NOT FOUND");
            System.out.println("Description    : No student with Roll Number " + searchRoll + " exists in Hash Table.");
        }

        System.out.println("\n" + LINE);
        System.out.println("   END OF ZAINAB OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runSuccessorDemo(Recordmanagement rm, Scanner scanner) {
        System.out.println("\n" + LINE);
        System.out.println("   ZAINAB - INORDER SUCCESSOR OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - INORDER SUCCESSOR");
        System.out.println(LINE);
        System.out.println("Operation      : Finding the Inorder Successor of a given Roll Number");
        System.out.println("Definition     : The node with the smallest key greater than the given key");
        System.out.println("Data Source    : Student Records stored in AVL Tree");
        System.out.println(DASH + "\n");

        // readValidRollNumber()
        int succRoll = readValidRollNumber(scanner, "Enter Roll Number to Find Successor : ");

        System.out.println("\nSearching for Inorder Successor of Roll Number " + succRoll + "...\n");

        // findSuccessor()
        Node successor = rm.findSuccessor(succRoll);

        System.out.println("--- Result ---\n");
        System.out.println("Given Roll No  : " + succRoll);
        if (successor != null) {
            System.out.println("Status         : SUCCESSOR FOUND");
            System.out.println("--------------------------------------------------");
            System.out.println("Successor ID   : " + successor.rollNo);
            System.out.println("Name           : " + successor.name);
            System.out.println("Department     : " + successor.department);
            System.out.println("Marks          : " + successor.marks);
            System.out.println("Section        : " + successor.section);
        } else {
            System.out.println("Status         : NO SUCCESSOR FOUND");
            System.out.println("Description    : This is the last node in inorder traversal or does not exist.");
        }

        System.out.println("\n" + LINE);
        System.out.println("   END OF ZAINAB OPERATIONS");
        System.out.println(LINE + "\n");
    }

    // ========================================
    // ZAINAB END
    // ========================================

    // ========================================
    // FIZA START
    // ========================================

    private static void runLoadFactorDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   FIZA - LOAD FACTOR OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - HASH TABLE LOAD FACTOR");
        System.out.println(LINE);
        System.out.println("Operation      : Calculating the Load Factor of the Hash Table (studentMap)");
        System.out.println("Formula        : Load Factor = Number of Entries / Table Capacity");
        System.out.println("Data Source    : studentMap (HashMap<Integer, Node>)");
        System.out.println(DASH + "\n");

        int capacity = 16;
        int entries = rm.studentMap.size();

        // calculateLoadFactor()
        double lf = Recordmanagement.calculateLoadFactor(rm.studentMap, capacity);

        System.out.println("--- Load Factor Analysis ---\n");
        System.out.println("Table Capacity       : " + capacity);
        System.out.println("Current Entries      : " + entries);
        System.out.printf("Load Factor          : %.4f%n", lf);
        System.out.println();

        if (lf < 0.5) {
            System.out.println("Interpretation       : LOW - Table has plenty of space available.");
        } else if (lf < 0.75) {
            System.out.println("Interpretation       : MODERATE - Table is filling up. Consider monitoring.");
        } else {
            System.out.println("Interpretation       : HIGH - Table is nearly full. Consider resizing.");
        }

        System.out.println("\n" + LINE);
        System.out.println("   END OF FIZA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runCopyListDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   FIZA - COPY LIST TO ARRAY OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - COPY LINKED LIST TO ARRAY");
        System.out.println(LINE);
        System.out.println("Operation      : Copying a LinkedList of student records to a Node[] array");
        System.out.println("Data Source    : Student Records loaded from AVL Tree");
        System.out.println(DASH + "\n");

        java.util.ArrayList<Node> al = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, al);

        if (al.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
            System.out.println(LINE);
            System.out.println("   END OF FIZA OPERATIONS");
            System.out.println(LINE + "\n");
            return;
        }

        java.util.LinkedList<Node> l = new java.util.LinkedList<>(al);

        System.out.println("Source LinkedList Size : " + l.size() + "\n");

        // copyListToArray()
        Node[] array = Recordmanagement.copyListToArray(l);

        System.out.println("Target Array Length   : " + array.length + "\n");

        System.out.println("--- Copied Array Contents ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "Index", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null) {
                System.out.printf("%-6d %-12d %-20s %-15s %-8d%n",
                        i, array[i].rollNo, array[i].name, array[i].department, array[i].marks);
            }
        }

        System.out.println(DASH);
        System.out.println("[SUCCESS] LinkedList copied to array successfully. Total elements: " + array.length);
        System.out.println(LINE);
        System.out.println("   END OF FIZA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runMergeListsDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   FIZA - MERGE TWO LISTS OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - MERGE TWO LISTS");
        System.out.println(LINE);
        System.out.println("Operation      : Merging two LinkedLists of student records into one");
        System.out.println("Data Source    : Student Records loaded from AVL Tree");
        System.out.println(DASH + "\n");

        java.util.LinkedList<Node> list1 = new java.util.LinkedList<>();
        java.util.LinkedList<Node> list2 = new java.util.LinkedList<>();
        if (rm.root != null) {
            if (rm.root.left != null)
                list1.add(rm.root.left);
            list1.add(rm.root);
            if (rm.root.right != null)
                list2.add(rm.root.right);
        }

        System.out.println("--- List 1 (Size: " + list1.size() + ") ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "No.", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        int idx = 1;
        for (Node nd : list1) {
            if (nd != null) {
                System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", idx++, nd.rollNo, nd.name, nd.department, nd.marks);
            }
        }

        System.out.println("\n--- List 2 (Size: " + list2.size() + ") ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "No.", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        idx = 1;
        for (Node nd : list2) {
            if (nd != null) {
                System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", idx++, nd.rollNo, nd.name, nd.department, nd.marks);
            }
        }

        System.out.println("\nMerging List 1 and List 2...\n");

        // mergeLists()
        java.util.LinkedList<Node> merged = Recordmanagement.mergeLists(list1, list2);

        System.out.println("--- Merged List (Size: " + merged.size() + ") ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "No.", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        idx = 1;
        for (Node nd : merged) {
            if (nd != null) {
                System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", idx++, nd.rollNo, nd.name, nd.department, nd.marks);
            }
        }

        System.out.println(DASH);
        System.out.println("[SUCCESS] Lists merged successfully. Total elements: " + merged.size());
        System.out.println(LINE);
        System.out.println("   END OF FIZA OPERATIONS");
        System.out.println(LINE + "\n");
    }



    private static void runReverseListDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   FIZA - REVERSE STUDENT LIST OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - REVERSE STUDENT LIST");
        System.out.println(LINE);
        System.out.println("Operation      : Reversing LinkedList of Student Records");
        System.out.println("Data Source    : Student Records loaded from record.txt / AVL Tree");
        System.out.println(DASH + "\n");

        java.util.ArrayList<Node> allNodes = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, allNodes);

        if (allNodes.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
            System.out.println(LINE);
            System.out.println("   END OF FIZA OPERATIONS");
            System.out.println(LINE + "\n");
            return;
        }

        java.util.LinkedList<Node> list = new java.util.LinkedList<>(allNodes);

        System.out.println("Total Student Records : " + list.size() + "\n");

        System.out.println("Original Student List:\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "No.", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < list.size(); i++) {
            Node nd = list.get(i);
            System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", (i + 1), nd.rollNo, nd.name, nd.department, nd.marks);
        }

        System.out.println("\n----------------------------------------\n");

        System.out.println("Reversing Student List using two-pointer swapping algorithm...\n");

        // reverseStudentList()
        Recordmanagement.reverseStudentList(list);

        System.out.println("Reversed Student List:\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "No.", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < list.size(); i++) {
            Node nd = list.get(i);
            System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", (i + 1), nd.rollNo, nd.name, nd.department, nd.marks);
        }

        System.out.println(DASH);
        System.out.println("[SUCCESS] Student List reversed successfully. Total elements: " + list.size());
        System.out.println(LINE);
        System.out.println("   END OF FIZA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    // ========================================
    // FIZA END
    // ========================================

    // ========================================
    // HYEDA START
    // ========================================

    private static void runLinearProbingDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   HYEDA - LINEAR PROBING OPERATIONS");
        System.out.println(LINE);
        System.out.println("         STUDENT RECORD MANAGEMENT SYSTEM - HASH TABLE & LINEAR PROBING DEMO");
        System.out.println(LINE);

        java.util.ArrayList<Node> list = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, list);

        if (list.isEmpty()) {
            System.out.println("[INFO] No student records found in database. Using sample student records for demonstration...");
            list.add(new Node("Hyeda", 928, "Medical", "Okara", "03001234567", "Male", 1101, 'A'));
            list.add(new Node("Mehak", 1020, "Engineering", "Pasrur", "03007654321", "Female", 1201, 'B'));
            list.add(new Node("Ariba", 1035, "Engineering", "Qila", "03009876543", "Female", 1202, 'B'));
            list.add(new Node("Fizza", 1100, "ICS", "Gujranwala", "03001122334", "Female", 1301, 'C'));
            list.add(new Node("Ali", 850, "ICS", "Gujranwala", "03004455667", "Male", 1302, 'C'));
            for (Node n : list) {
                rm.studentMap.put(n.rollNo, n);
            }
        }

        int tableSize = Math.max(10, list.size() + 3);
        int[] hashTable = new int[tableSize];
        java.util.Arrays.fill(hashTable, -1);

        System.out.println("Storage Structure: int[] hashTable (Stores Student IDs only)");
        System.out.println("Metadata Lookup  : Student details retrieved from Student Record Database");
        System.out.println("Total Students   : " + list.size());
        System.out.println("Table Capacity   : " + tableSize);
        System.out.println("Hash Function    : Index = (Student ID) % " + tableSize);
        System.out.println(DASH + "\n");

        System.out.println("--- Step-by-Step Student ID Insertion & Collision Detection ---");
        int step = 0;
        for (Node student : list) {
            step++;
            int rollNo = student.rollNo;
            int initialIndex = rollNo % tableSize;
            int currIndex = initialIndex;

            System.out.printf("[Step %d/%d] Inserting Student ID: %d (%s, %s)%n",
                    step, list.size(), rollNo, student.name, student.department);

            if (hashTable[currIndex] == -1) {
                System.out.printf("  Status     : NO COLLISION -> Hashed directly to Index %d%n", currIndex);
            } else {
                System.out.printf("  Status     : COLLISION DETECTED at initial Index %d (Occupied)%n", initialIndex);
                int probeCount = 0;
                while (hashTable[currIndex] != -1) {
                    probeCount++;
                    int occupiedRoll = hashTable[currIndex];
                    Node occupiedStudent = rm.studentMap.get(occupiedRoll);
                    String occupiedName = (occupiedStudent != null) ? occupiedStudent.name : "Unknown";
                    int nextIndex = (currIndex + 1) % tableSize;
                    System.out.printf("  Probe #%-2d : Slot %d contains Student ID %d (%s) --> Probing Index %d%n",
                            probeCount, currIndex, occupiedRoll, occupiedName, nextIndex);
                    currIndex = nextIndex;
                }
                System.out.printf("  Result     : Empty slot (-1) found at Index %d after %d probe(s)%n", currIndex, probeCount);
            }

            // collisionHandlingLinearProbing()
            rm.collisionHandlingLinearProbing(hashTable, tableSize, rollNo);

            System.out.printf("  Placement  : Student ID %d (%s) stored at hashTable[%d]%n%n",
                    rollNo, student.name, currIndex);
        }

        System.out.println(LINE);
        System.out.println("                         FINAL HASH TABLE AFTER LINEAR PROBING");
        System.out.println(LINE);
        System.out.printf("%-7s %-14s %-20s %-15s %-8s %-12s%n",
                "Index", "Student ID", "Student Name", "Department", "Marks", "Status");
        System.out.println(DASH);

        for (int i = 0; i < tableSize; i++) {
            if (hashTable[i] == -1) {
                System.out.printf("%-7d %-14s %-20s %-15s %-8s %-12s%n",
                        i, "-1 (EMPTY)", "-", "-", "-", "Free Slot");
            } else {
                int rollNo = hashTable[i];
                Node student = rm.studentMap.get(rollNo);
                if (student != null) {
                    System.out.printf("%-7d %-14d %-20s %-15s %-8d %-12s%n",
                            i, student.rollNo, student.name, student.department, student.marks, "Occupied");
                } else {
                    System.out.printf("%-7d %-14d %-20s %-15s %-8s %-12s%n",
                            i, rollNo, "Unknown", "-", "-", "Occupied");
                }
            }
        }

        System.out.println(DASH);
        System.out.println(LINE);
        System.out.println("   END OF HYEDA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runBuildMaxHeapDemo(Recordmanagement rm) {
        java.util.ArrayList<Node> list = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, list);

        if (list.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
            return;
        }

        System.out.println("\n" + LINE);
        System.out.println("   HYEDA - MAX HEAP OPERATIONS");
        System.out.println(LINE);
        System.out.println("             STUDENT RECORD MANAGEMENT SYSTEM - MAX HEAP BUILD DEMO");
        System.out.println(LINE);

        int n = list.size();
        int[] heapMarks = new int[n];
        System.out.println("Heap Priority Criterion : Student Marks (Highest Marks at Root index 0)");
        System.out.println("Total Student Records   : " + n);
        System.out.println(DASH + "\n");

        System.out.println("--- Student Marks Loaded from Records ---");
        for (int i = 0; i < n; i++) {
            Node s = list.get(i);
            heapMarks[i] = s.marks;
            System.out.printf("  [%d] Student ID: %-5d | Name: %-18s | Dept: %-12s | Marks: %d%n",
                    i, s.rollNo, s.name, s.department, s.marks);
        }

        System.out.println("\nOriginal Unsorted Marks Array : " + java.util.Arrays.toString(heapMarks));
        System.out.println("\nBuilding Max Heap using bottom-up heapify algorithm...");

        // buildMaxHeap()
        rm.buildMaxHeap(heapMarks, n);

        System.out.println("\nFinal Max Heap Array (heapMarks) : " + java.util.Arrays.toString(heapMarks));

        System.out.println(LINE);
        System.out.println("   END OF HYEDA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runExtractTopperDemo(Recordmanagement rm) {
        java.util.ArrayList<Node> list = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, list);

        if (list.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
            return;
        }

        int n = list.size();
        int[] heapMarks = new int[n];
        for (int i = 0; i < n; i++) {
            heapMarks[i] = list.get(i).marks;
        }

        // buildMaxHeap()
        rm.buildMaxHeap(heapMarks, n);

        int[] heapSize = { n };

        System.out.println("\n" + LINE);
        System.out.println("   HYEDA - EXTRACT TOPPER OPERATIONS");
        System.out.println(LINE);
        System.out.println("           STUDENT RECORD MANAGEMENT SYSTEM - EXTRACT TOPPER DEMO");
        System.out.println(LINE);
        System.out.println("Heap Priority Criterion : Student Marks (Highest Marks at Root)");
        System.out.println("Total Student Records   : " + n);
        System.out.println(DASH + "\n");

        System.out.println("Original Max Heap :");
        System.out.println(java.util.Arrays.toString(heapMarks));

        System.out.println("\nExtracting Topper from Max Heap...\n");

        // extractTopper()
        int extractedMarks = rm.extractTopper(heapMarks, heapSize);

        Node topperNode = null;
        for (Node s : list) {
            if (s.marks == extractedMarks) {
                topperNode = s;
                break;
            }
        }

        System.out.println("Extracted Topper");
        System.out.println("--------------------------------------------------");
        if (topperNode != null) {
            System.out.println("Student ID   : " + topperNode.rollNo);
            System.out.println("Name         : " + topperNode.name);
            System.out.println("Department   : " + topperNode.department);
            System.out.println("Marks        : " + topperNode.marks);
        } else {
            System.out.println("Marks        : " + extractedMarks);
        }

        System.out.println("\nHeap After Extraction :");
        System.out.println(java.util.Arrays.toString(java.util.Arrays.copyOf(heapMarks, heapSize[0])));

        System.out.println("\nRemaining Heap Size : " + heapSize[0]);
        System.out.println(LINE);
        System.out.println("   END OF HYEDA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runCountLeafNodesDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   HYEDA - COUNT LEAF NODES OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - COUNT LEAF NODES DEMO");
        System.out.println(LINE);
        System.out.println("Tree Structure : Student Records stored in AVL/Binary Tree");
        System.out.println("Operation      : Counting nodes with no left and right child");
        System.out.println(DASH + "\n");

        if (rm.root == null) {
            System.out.println("[INFO] Tree is empty. No student records found.");
            System.out.println(DASH);
            System.out.println("Total Leaf Nodes Count : 0");
            System.out.println(LINE);
            System.out.println("   END OF HYEDA OPERATIONS");
            System.out.println(LINE + "\n");
            return;
        }

        java.util.ArrayList<Node> leafList = new java.util.ArrayList<>();
        // collectLeafNodes()
        collectLeafNodes(rm.root, leafList);

        System.out.println("--- Leaf Nodes Found ---\n");

        for (int i = 0; i < leafList.size(); i++) {
            Node leaf = leafList.get(i);
            System.out.println("Leaf Node " + (i + 1) + ":");
            System.out.println("Student ID : " + leaf.rollNo);
            System.out.println("Name       : " + leaf.name);
            System.out.println("Department : " + leaf.department);
            System.out.println("Marks      : " + leaf.marks);
            System.out.println();
        }

        System.out.println(DASH);
        // countLeafNodes()
        int totalLeaves = rm.countLeafNodes();
        System.out.println("Total Leaf Nodes Count : " + totalLeaves);
        System.out.println(LINE);
        System.out.println("   END OF HYEDA OPERATIONS");
        System.out.println(LINE + "\n");
    }

    // ========================================
    // HYEDA END
    // ========================================

    // ========================================
    // MEHAK START
    // ========================================

    private static void runLevelOrderDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   MEHAK - LEVEL ORDER TRAVERSAL OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - LEVEL ORDER TRAVERSAL");
        System.out.println(LINE);
        System.out.println("Operation      : BFS Level Order Traversal of AVL Tree");
        System.out.println("Algorithm      : Breadth-First Search using Queue");
        System.out.println("Output         : Department-wise sorted student records");
        System.out.println(DASH + "\n");

        // levelOrderTraversal()
        rm.levelOrderTraversal();

        System.out.println("\n" + LINE);
        System.out.println("   END OF MEHAK OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runAVLRotationDemo() {
        System.out.println("\n" + LINE);
        System.out.println("   MEHAK - AVL ROTATION OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - AVL ROTATION DEMO");
        System.out.println(LINE);
        System.out.println("Operation      : Demonstrating AVL Left & Right Rotation");
        System.out.println("Purpose        : Maintaining balance in AVL Tree after insertion/deletion");
        System.out.println(DASH + "\n");

        System.out.println("--- Right Rotation (LL Case) ---\n");
        System.out.println("  Before Rotation:        After Right Rotation:");
        System.out.println("       30                       20");
        System.out.println("      /                        /  \\");
        System.out.println("    20            -->         10    30");
        System.out.println("   /");
        System.out.println("  10\n");

        System.out.println("--- Left Rotation (RR Case) ---\n");
        System.out.println("  Before Rotation:        After Left Rotation:");
        System.out.println("  10                            20");
        System.out.println("    \\                          /  \\");
        System.out.println("     20           -->        10    30");
        System.out.println("      \\");
        System.out.println("       30\n");

        System.out.println("--- Left-Right Rotation (LR Case) ---\n");
        System.out.println("  Before Rotation:        After LR Rotation:");
        System.out.println("     30                        20");
        System.out.println("    /                         /  \\");
        System.out.println("  10              -->       10    30");
        System.out.println("    \\");
        System.out.println("     20\n");

        System.out.println("--- Right-Left Rotation (RL Case) ---\n");
        System.out.println("  Before Rotation:        After RL Rotation:");
        System.out.println("  10                            20");
        System.out.println("    \\                          /  \\");
        System.out.println("     30           -->        10    30");
        System.out.println("    /");
        System.out.println("   20\n");

        System.out.println("--- Example AVL Tree Structure ---\n");
        System.out.println("       30");
        System.out.println("      /  \\");
        System.out.println("    20    40");
        System.out.println("   /       \\");
        System.out.println("  10        50\n");

        System.out.println("[NOTE] Rotations are triggered automatically during insertion/deletion");
        System.out.println("       in AVL Tree to maintain balance factor between -1 and +1.");

        System.out.println("\n" + LINE);
        System.out.println("   END OF MEHAK OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runCheckAVLBalanceDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   MEHAK - CHECK AVL BALANCE OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - CHECK AVL BALANCE");
        System.out.println(LINE);
        System.out.println("Operation      : Checking Balance Factor of AVL Tree");
        System.out.println("Property       : Height difference between left & right subtrees <= 1");
        System.out.println("Data Source    : Student Records stored in AVL Tree");
        System.out.println(DASH + "\n");

        java.util.ArrayList<Node> allNodes = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, allNodes);

        System.out.println("Total Nodes in Tree : " + allNodes.size() + "\n");

        // checkAVLBalance()
        boolean isBalanced = rm.checkAVLBalance();

        System.out.println("--- Result ---\n");
        if (isBalanced) {
            System.out.println("Status         : BALANCED");
            System.out.println("Description    : The AVL Tree is perfectly balanced.");
            System.out.println("                 Every node satisfies the AVL property (|balance| <= 1).");
        } else {
            System.out.println("Status         : UNBALANCED");
            System.out.println("Description    : The tree balance factor exceeds threshold.");
        }

        System.out.println("\n" + LINE);
        System.out.println("   END OF MEHAK OPERATIONS");
        System.out.println(LINE + "\n");
    }

    private static void runPartitionDemo(Recordmanagement rm) {
        System.out.println("\n" + LINE);
        System.out.println("   MEHAK - PARTITION OPERATIONS");
        System.out.println(LINE);
        System.out.println("        STUDENT RECORD MANAGEMENT SYSTEM - PARTITION DEMO");
        System.out.println(LINE);
        System.out.println("Operation      : Partitioning student list around a pivot element");
        System.out.println("Algorithm      : Lomuto Partition Scheme (used in Quick Sort)");
        System.out.println("Data Source    : Student Records loaded from AVL Tree");
        System.out.println(DASH + "\n");

        java.util.ArrayList<Node> pList = new java.util.ArrayList<>();
        // collectAllNodes()
        collectAllNodes(rm.root, pList);

        if (pList.isEmpty()) {
            System.out.println("[INFO] No student records found in the database.");
            System.out.println(LINE);
            System.out.println("   END OF MEHAK OPERATIONS");
            System.out.println(LINE + "\n");
            return;
        }

        Node pivotNode = pList.get(pList.size() - 1);
        System.out.println("Pivot Element  : " + pivotNode.name + " (" + pivotNode.marks + " marks)");
        System.out.println("Pivot Position : Last element (index " + (pList.size() - 1) + ")\n");

        System.out.println("--- Before Partition ---\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s%n", "Index", "Student ID", "Name", "Department", "Marks");
        System.out.println(DASH);
        for (int i = 0; i < pList.size(); i++) {
            Node nd = pList.get(i);
            System.out.printf("%-6d %-12d %-20s %-15s %-8d%n", i, nd.rollNo, nd.name, nd.department, nd.marks);
        }

        System.out.println("\nPartitioning around pivot (" + pivotNode.name + ", " + pivotNode.marks + " marks)...\n");

        // partition()
        int pivotIdx = rm.partition(pList, 0, pList.size() - 1);

        System.out.println("--- After Partition ---\n");
        System.out.println("Partition Index Returned : " + pivotIdx + "\n");
        System.out.printf("%-6s %-12s %-20s %-15s %-8s %-18s%n",
                "Index", "Student ID", "Name", "Department", "Marks", "Position");
        System.out.println(DASH);
        for (int i = 0; i < pList.size(); i++) {
            Node nd = pList.get(i);
            String position;
            if (i < pivotIdx) {
                position = "Left of Pivot";
            } else if (i == pivotIdx) {
                position = "= PIVOT =";
            } else {
                position = "Right of Pivot";
            }
            System.out.printf("%-6d %-12d %-20s %-15s %-8d %-18s%n",
                    i, nd.rollNo, nd.name, nd.department, nd.marks, position);
        }

        System.out.println(DASH);
        System.out.println("Pivot (" + pList.get(pivotIdx).name + ") placed at final index " + pivotIdx + " after partition.");
        System.out.println(LINE);
        System.out.println("   END OF MEHAK OPERATIONS");
        System.out.println(LINE + "\n");
    }

    // ========================================
    // MEHAK END
    // ========================================

    // ==================== TREE TRAVERSAL HELPERS ====================

    private static void collectLeafNodes(Node node, java.util.ArrayList<Node> leafList) {
        if (node != null) {
            // collectLeafNodes()
            collectLeafNodes(node.left, leafList);
            if (node.left == null && node.right == null) {
                leafList.add(node);
            }
            // collectLeafNodes()
            collectLeafNodes(node.right, leafList);
        }
    }

    private static void collectAllNodes(Node node, java.util.ArrayList<Node> list) {
        if (node != null) {
            // collectAllNodes()
            collectAllNodes(node.left, list);
            list.add(node);
            // collectAllNodes()
            collectAllNodes(node.right, list);
        }
    }

}// class
