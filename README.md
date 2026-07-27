# Student Record Management System — DSA Web UI

A professional HTML/CSS/JavaScript web interface connected to the original Java DSA project.

## Included DSA
- AVL Tree insertion, deletion, recursive search, rotations and balance checking
- HashMap student lookup and load factor
- BFS / Level Order traversal
- Lowest marks student
- Marks range search
- Inorder successor
- Bubble Sort and Quick Sort / Partition
- Top 5 students
- Duplicate roll-number check
- LinkedList copy, merge and reverse
- Linear probing collision handling
- Max Heap build and topper extraction
- Leaf node count and complete-tree check
- Student record file persistence

## Run in VS Code

### Requirement
Install a JDK (17+ recommended) and VS Code's Microsoft Extension Pack for Java.

### Windows
1. Extract this ZIP.
2. Open the extracted folder in VS Code using **File → Open Folder**.
3. Open the integrated terminal.
4. Compile:
   `javac *.java`
5. Start:
   `java WebServer`
6. Open:
   `http://localhost:8765`

### Important
Keep `record.txt` in the same root folder as the `.java` files. The server loads it at startup and writes updates back to it.

The original `Main.java` console application is preserved. The new `WebServer.java` is an adapter that exposes the existing DSA logic to the web UI; it does not replace the original project.

## Portfolio
For GitHub, upload the full folder. For LinkedIn, add screenshots of:
- Dashboard
- Student Records
- Search & Discover
- DSA Lab
- Advanced Operations

