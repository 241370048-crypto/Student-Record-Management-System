import java.io.*;
import java.util.*;

public class Recordmanagement {
    Node root;
    HashMap<Integer, Node> studentMap = new HashMap<>();
    static int count1 = 1;
    static int count2 = 1;
    static int count3 = 1;
    static int count4 = 1;

    Recordmanagement() {
        this.root = null;
    }

    private int getHeight(Node node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }// height

    public int max(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }// max

    private int getBalance(Node node) {
        if (node == null) {
            return 0;
        }
        return getHeight(node.left) - getHeight(node.right);
    }// getBalance

    // =====================================================
    // MEHAK'S PORTION
    // =====================================================

    // Mehak Muzamil
    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = max(getHeight(y.left), getHeight(y.right)) + 1;
        x.height = max(getHeight(x.left), getHeight(x.right)) + 1;

        return x;
    }// rightRotate

    // Mehak Muzamil
    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = max(getHeight(x.left), getHeight(x.right)) + 1;
        y.height = max(getHeight(y.left), getHeight(y.right)) + 1;

        return y;
    }// leftRotate

    // Height function
    int height(Node node) {
        if (node == null)
            return 0;

        return 1 + Math.max(height(node.left), height(node.right));
    }

    // Check AVL Balance
    //Mehak Muzzamil
    boolean checkAVLBalance(Node node) {
        if (node == null)
            return true;

        int balance = height(node.left) - height(node.right);

        if (balance > 1 || balance < -1)
            return false;

        return checkAVLBalance(node.left) &&
               checkAVLBalance(node.right);
    }

    public boolean checkAVLBalance() {
        return checkAVLBalance(root);
    }

    public int insert(String name, int marks, String department, String address, String phoneNumber, String gender,
            int rollNo, char section) {
        int depCode = 0;
        if (department.equalsIgnoreCase("Medical")) {
            depCode = 1100;
            rollNo = assignRollNumber(depCode, rollNo);
            section = 'A';
        } else if (department.equalsIgnoreCase("Engineering")) {
            depCode = 1200;
            rollNo = assignRollNumber(depCode, rollNo);
            section = 'B';
        } else if (department.equalsIgnoreCase("ICS")) {
            depCode = 1300;
            rollNo = assignRollNumber(depCode, rollNo);
            section = 'C';
        } else if (department.equalsIgnoreCase("FA")) {
            depCode = 1400;
            rollNo = assignRollNumber(depCode, rollNo);
            section = 'D';
        }

        root = insertRecursive(root, name, marks, department, address, phoneNumber, gender, rollNo, section);
        return rollNo;
    }// insert

    private Node insertRecursive(Node root, String name, int marks, String department, String address,
            String phoneNumber, String gender, int rollNo, char section) {
        if (root == null) {
            Node newNode = new Node(name, marks, department, address, phoneNumber, gender, rollNo, section);
            studentMap.put(rollNo, newNode);
            return newNode;
        }

        if (rollNo < root.rollNo) {
            root.left = insertRecursive(root.left, name, marks, department, address, phoneNumber, gender, rollNo,
                    section);
        } else if (rollNo > root.rollNo) {
            root.right = insertRecursive(root.right, name, marks, department, address, phoneNumber, gender, rollNo,
                    section);
        } else {
            return root;
        }

        root.height = 1 + max(getHeight(root.left), getHeight(root.right));

        int balance = getBalance(root);

        if (balance > 1 && rollNo < root.left.rollNo) {
            return rightRotate(root);
        }

        if (balance < -1 && rollNo > root.right.rollNo) {
            return leftRotate(root);
        }

        if (balance > 1 && rollNo > root.left.rollNo) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 && rollNo < root.right.rollNo) {
            root.right = leftRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }// insertRecursive

    public int assignRollNumber(int code, int rollNumber) {
        if (code == 1100) {
            rollNumber = code + count1;
            count1++;
        } else if (code == 1200) {
            rollNumber = code + count2;
            count2++;
        } else if (code == 1300) {
            rollNumber = code + count3;
            count3++;
        } else if (code == 1400) {
            rollNumber = code + count4;
            count4++;
        }
        return rollNumber;
    }// assignRollNumber

    public boolean search(int rollNumber) {
        Node foundNode = searchRec(root, rollNumber);
        if (foundNode != null) {
            System.out.println("\t\tStudent with roll number " + rollNumber + " is found (Detail Given Below)");
            displayStudentRecord(foundNode);
            return true;
        } else {
            System.out.println("\t\tStudent with roll number " + rollNumber + " not found.");
            return false;
        }
    }// search

    public Node searchRec(Node root, int rollNumber) {
        if (root == null || root.rollNo == rollNumber) {
            return root;
        }

        if (rollNumber < root.rollNo) {
            return searchRec(root.left, rollNumber);
        }

        return searchRec(root.right, rollNumber);
    }// searchRec

    public void deleteRecord(int rollNumber) {
        root = deleteRec(root, rollNumber);
    }

    private Node deleteRec(Node root, int rollNumber) {
        if (root == null) {
            return root;
        }

        if (rollNumber < root.rollNo) {
            root.left = deleteRec(root.left, rollNumber);
        } else if (rollNumber > root.rollNo) {
            root.right = deleteRec(root.right, rollNumber);
        } else {
            if (root.left == null) {
                studentMap.remove(root.rollNo);
                return root.right;
            } else if (root.right == null) {
                studentMap.remove(root.rollNo);
                return root.left;
            }

            Node temp = minValueNode(root.right);
            studentMap.remove(root.rollNo);
            root.rollNo = temp.rollNo;
            root.name = temp.name;
            root.marks = temp.marks;
            root.department = temp.department;
            root.address = temp.address;
            root.phoneNumber = temp.phoneNumber;
            root.gender = temp.gender;
            root.section = temp.section;
            studentMap.put(root.rollNo, root);

            root.right = deleteRec(root.right, temp.rollNo);

        }

        root.height = 1 + max(getHeight(root.left), getHeight(root.right));

        int balance = getBalance(root);

        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }

        else if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }

        else if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        else if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private Node minValueNode(Node root) {
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public void displayStudentRecord(Node student) {

        System.out.println("Name: " + student.name);
        System.out.println("Marks: " + student.marks);
        System.out.println("Department: " + student.department);
        System.out.println("Address: " + student.address);
        System.out.println("Phone Number: " + student.phoneNumber);
        System.out.println("Gender: " + student.gender);
        System.out.println("Section: " + student.section);

    }// displayStudentRecord

    public void editRecord() {
        Scanner scanner = new Scanner(System.in);
        String continueEditing = "yes";

        System.out.println("Enter the roll number of the student you want to edit: ");
        int rollNumber = scanner.nextInt();
        scanner.nextLine();

        Node nodeToEdit = searchRec(root, rollNumber);

        if (nodeToEdit == null) {
            System.out.println("Student with roll number " + rollNumber + " not found.");
        } else {
            displayStudentRecord(nodeToEdit);

            while (!continueEditing.equals("no")) {
                System.out.println(
                        "Enter the field you want to edit (name, marks, department, address, phoneNumber, gender, section): ");
                String field = scanner.nextLine().toLowerCase();

                if (field.equals("name")) {
                    System.out.println("Enter new name: ");
                    String name = scanner.nextLine();
                    nodeToEdit.name = name;
                } else if (field.equals("marks")) {
                    System.out.println("Enter new marks: ");
                    int marks = scanner.nextInt();
                    scanner.nextLine();
                    nodeToEdit.marks = marks;
                } else if (field.equals("department")) {
                    System.out.println("Enter new department: ");
                    String department = scanner.nextLine();
                    nodeToEdit.department = department;
                } else if (field.equals("address")) {
                    System.out.println("Enter new address: ");
                    String address = scanner.nextLine();
                    nodeToEdit.address = address;
                } else if (field.equals("phonenumber")) {
                    System.out.println("Enter new phone number: ");
                    String phoneNumber = scanner.nextLine();
                    nodeToEdit.phoneNumber = phoneNumber;
                } else if (field.equals("gender")) {
                    System.out.println("Enter new gender: ");
                    String gender = scanner.nextLine();
                    nodeToEdit.gender = gender;
                } else if (field.equals("section")) {
                    System.out.println("Enter new section: ");
                    char section = scanner.nextLine().charAt(0);
                    nodeToEdit.section = section;
                } else {
                    System.out.println("Invalid field.");
                }

                System.out.println("Student information updated successfully.");

                saveRecordsToFile(root);

                System.out.println("\nDo you want to continue editing? (yes or no)");
                continueEditing = scanner.nextLine();
            } // while
        } // else
    }// editRecord

    private void saveRecordsToFile(Node root) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("record.txt"))) {
            saveRecordsToFile(root, writer);
            System.out.println("Records saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving records to file: " + e.getMessage());
        }
    }

    private void saveRecordsToFile(Node root, BufferedWriter writer) throws IOException {
        if (root != null) {
            saveRecordsToFile(root.left, writer);

            writer.write(root.name + "," + root.marks + "," + root.department + "," + root.address + "," +
                    root.phoneNumber + "," + root.gender + "," + root.rollNo + "," + root.section + "\n");

            saveRecordsToFile(root.right, writer);
        }
    }

    public void allStudentRecord() {
        allStudentRecord(root);

    }// allStudentRecord

    public void allStudentRecord(Node root) {
        if (root != null) {
            allStudentRecord(root.left);
            System.out.printf("%-20s%-10d%-20s%-20s%-15s%-10s%-10d%-10s%n", root.name, root.marks, root.department,
                    root.address, root.phoneNumber, root.gender, root.rollNo, root.section);
            allStudentRecord(root.right);
        }
    }// allStudentRecord

    // Mehak Muzamil
    public void levelOrderTraversal() {

        ArrayList<Node> medicalStudents = new ArrayList<>();
        ArrayList<Node> engineeringStudents = new ArrayList<>();
        ArrayList<Node> icsStudents = new ArrayList<>();
        ArrayList<Node> faStudents = new ArrayList<>();

        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        System.out.println("Level order traversal by queue:");

        while (!queue.isEmpty()) {
            Node tempNode = queue.remove();
            System.out.print(" " + tempNode.rollNo + " ");
            if (tempNode.department.equalsIgnoreCase("Medical")) {
                medicalStudents.add(tempNode);
            } else if (tempNode.department.equalsIgnoreCase("Engineering")) {
                engineeringStudents.add(tempNode);
            } else if (tempNode.department.equalsIgnoreCase("ICS")) {
                icsStudents.add(tempNode);
            } else if (tempNode.department.equalsIgnoreCase("FA")) {
                faStudents.add(tempNode);
            }

            if (tempNode.left != null) {
                queue.add(tempNode.left);
            }
            if (tempNode.right != null) {
                queue.add(tempNode.right);
            }
        } // while

        quickSort(medicalStudents, 0, medicalStudents.size() - 1);
        quickSort(engineeringStudents, 0, engineeringStudents.size() - 1);
        quickSort(icsStudents, 0, icsStudents.size() - 1);
        quickSort(faStudents, 0, faStudents.size() - 1);

        displayAllDepartmentStudents(medicalStudents, engineeringStudents, icsStudents, faStudents);

    }// levelOrderTraversal

    public void displayAllDepartmentStudents(ArrayList<Node> medicalStudents, ArrayList<Node> engineeringStudents,
            ArrayList<Node> icsStudents, ArrayList<Node> faStudents) {
        if (!medicalStudents.isEmpty()) {
            System.out.println("\nMedical Department Students:");
            displayHeader();
            for (int i = 0; i < medicalStudents.size(); i++) {
                display(medicalStudents.get(i));
            }
        } // if

        if (!engineeringStudents.isEmpty()) {
            System.out.println("\nEngineering Department Students:");
            displayHeader();
            for (int i = 0; i < engineeringStudents.size(); i++) {
                display(engineeringStudents.get(i));
            }
        } // if

        if (!icsStudents.isEmpty()) {
            System.out.println("\nICS Department Students:");
            displayHeader();
            for (int i = 0; i < icsStudents.size(); i++) {
                display(icsStudents.get(i));
            }
        } // if

        if (!faStudents.isEmpty()) {
            System.out.println("\nFA Department Students:");
            displayHeader();
            for (int i = 0; i < faStudents.size(); i++) {
                display(faStudents.get(i));
            }
        } // if
    }

    public void displayHeader() {
        System.out.printf("%-20s%-10s%-20s%-20s%-15s%-10s%-10s%-10s%n", "Name", "Marks", "Department", "Address",
                "Contact", "Gender", "Roll No.", "Section");
    }// displayHeader

    public void display(Node student) {
        System.out.printf("%-20s%-10d%-20s%-20s%-15s%-10s%-10d%-10s%n", student.name, student.marks, student.department,
                student.address, student.phoneNumber, student.gender, student.rollNo, student.section);
    }// display

    //mehak Muzzamil
    public int partition(ArrayList<Node> arr, int low, int high) {
        Node pivot = arr.get(high);
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (arr.get(j).marks > pivot.marks) {
                i++;
                Node temp = arr.get(i);
                arr.set(i, arr.get(j));
                arr.set(j, temp);
            }
        }

        Node temp = arr.get(i + 1);
        arr.set(i + 1, arr.get(high));
        arr.set(high, temp);

        return i + 1;
    }// partition

    // =====================================================
    // ARIBA'S PORTION
    // =====================================================

    //Ariba
    public void quickSort(ArrayList<Node> array, int low, int high) {
         if (low < high) {
            Node pivot = array.get(high);
            int i = low - 1;

            for (int j = low; j < high; j++) {
                if (array.get(j).marks >= pivot.marks) {
                    i++;
                    Node temp = array.get(i);
                    array.set(i, array.get(j));
                    array.set(j, temp);
                }
            }
            int q = i + 1;
            Node temp = array.get(q);
            array.set(q, array.get(high));
            array.set(high, temp);

            quickSort(array, low, q - 1);
            quickSort(array, q + 1, high);
        }
    }// quickSort

    //Ariba
    public static void bubbleSortByMarks(ArrayList<Node> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).marks > list.get(j + 1).marks) {
                    Node temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    //Ariba
    public static void showTop5(ArrayList<Node> list) {
        int limit = Math.min(5, list.size()); // Handles cases where list has fewer than 5 students
        
        System.out.println("Top " + limit + " Students:");
        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ". " + list.get(i).marks + " marks");
        }
    }

    //Ariba
    public boolean isDuplicateRollNumber(Node root, int rollNumber) {
        Node current = root;

        while (current != null) {
            if (rollNumber == current.rollNo) {
                return true; // Duplicate found!
            } else if (rollNumber < current.rollNo) {
                current = current.left; // Go left for smaller values
            } else {
                current = current.right; // Go right for larger values
            }
        }

        return false; // Roll number is unique
    }

    // =====================================================
    // ZAINAB'S PORTION
    // =====================================================

    //Zainab
    public Node findLowestMarksStudent() {
        if (root == null) {
            return null;
        }

        Node lowest = root;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            if (current.marks < lowest.marks) {
                lowest = current;
            }

            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        return lowest;
    }

    //Zainab
    public void searchStudentsInRange(int minMarks, int maxMarks) {
        if (root == null) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("Students with marks between " + minMarks + " and " + maxMarks);
        searchStudentsInRange(root, minMarks, maxMarks);
    }

    //Zainab
    private void searchStudentsInRange(Node node, int minMarks, int maxMarks) {
        if (node == null) {
            return;
        }

        if (node.marks >= minMarks && node.marks <= maxMarks) {
            System.out.println("-------------------------");
            System.out.println("Roll No: " + node.rollNo);
            System.out.println("Name: " + node.name);
            System.out.println("Department: " + node.department);
            System.out.println("Marks: " + node.marks);
        }

        searchStudentsInRange(node.left, minMarks, maxMarks);
        searchStudentsInRange(node.right, minMarks, maxMarks);
    }

    //Zainab
    public Node searchUsingHashTable(int rollNo) {
        if (studentMap.containsKey(rollNo)) {
            return studentMap.get(rollNo);
        }
        return null;
    }

    //Zainab
    public Node findSuccessor(int rollNo) {
        Node current = root;
        Node successor = null;

        while (current != null) {
            if (rollNo < current.rollNo) {
                successor = current;
                current = current.left;
            } else if (rollNo > current.rollNo) {
                current = current.right;
            } else {
                if (current.right != null) {
                    successor = minValueNode(current.right);
                }
                break;
            }
        }
        return successor;
    }

    // =====================================================
    // FIZZA'S PORTION
    // =====================================================

    //fiza
    public static double calculateLoadFactor(HashMap<Integer, Node> map, int capacity) {
        if (capacity == 0)
            return 0;

        return (double) map.size() / capacity;
    }

    //fiza
    public static Node[] copyListToArray(LinkedList<Node> list) {
        Node[] array = new Node[list.size()];

        for (int i = 0; i < list.size(); i++) {
            array[i] = list.get(i);
        }

        return array;
    }

    //fiza
    public static LinkedList<Node> mergeLists(LinkedList<Node> list1, LinkedList<Node> list2) {
        LinkedList<Node> merged = new LinkedList<>();

        merged.addAll(list1);
        merged.addAll(list2);

        return merged;
    }

    //fiza
    public boolean isComplete() {
        return isComplete(root);
    }

    //fiza
    public boolean isComplete(Node root) {
        if (root == null)
            return true;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        boolean foundNull = false;

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            if (current == null) {
                foundNull = true;
            } else {
                if (foundNull)
                    return false;

                queue.add(current.left);
                queue.add(current.right);
            }
        }

        return true;
    }

    //fiza
    public static void reverseStudentList(LinkedList<Node> list) {
        int left = 0;
        int right = list.size() - 1;

        while (left < right) {
            Node temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);

            left++;
            right--;
        }
    }

    // =====================================================
    // HYEDA'S PORTION
    // =====================================================

    //hyeda
public void collisionHandlingLinearProbing(int[] hashTable, int size, int value) {
    int index = value % size;
    int count = 0;
    while (hashTable[index] != -1 && count < size) {
        index = (index + 1) % size;
        count++;
    }
    if (count == size) {
        System.out.println("Hash Table is Full.");
    } else {
        hashTable[index] = value;
    }
}
    //hyeda
    public void buildMaxHeap(int[] heap, int size) {
        for (int i = (size / 2) - 1; i >= 0; i--) {
            heapify(heap, size, i);
        }
    }

    //hyeda
    private void heapify(int[] heap, int size, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < size && heap[left] > heap[largest]) {
            largest = left;
        }

        if (right < size && heap[right] > heap[largest]) {
            largest = right;
        }

        if (largest != root) {
            int temp = heap[root];
            heap[root] = heap[largest];
            heap[largest] = temp;

            heapify(heap, size, largest);
        }
    }

    //hyeda
    public int extractTopper(int[] heap, int[] size) {
        if (size[0] == 0) {
            return -1;
        }

        int topper = heap[0];
        heap[0] = heap[size[0] - 1];
        size[0]--;
        heapify(heap, size[0], 0);

        return topper;
    }

    //hyeda
    public int countLeafNodes() {
        return countLeafNodes(root);
    }

    //hyeda
    public int countLeafNodes(Node root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        return countLeafNodes(root.left) + countLeafNodes(root.right);
    }

}// class