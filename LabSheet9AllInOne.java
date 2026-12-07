import java.util.*;

public class LabSheet9AllInOne {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n================ JAVA LAB SHEET 9: COLLECTIONS (MENU) ================");
            System.out.println("1.  Q1  - Student List (ArrayList)");
            System.out.println("2.  Q2  - Marks List (First, Last, Middle using get)");
            System.out.println("3.  Q3  - Update Student Name (set & remove)");
            System.out.println("4.  Q4  - Unique Departments (HashSet)");
            System.out.println("5.  Q5  - Sorted Roll Numbers (TreeSet)");
            System.out.println("6.  Q6  - ArrayList Searching (contains)");
            System.out.println("7.  Q7  - Collections Utility Methods");
            System.out.println("8.  Q8  - LinkedList Student Queue");
            System.out.println("9.  Q9  - ListIterator Modification");
            System.out.println("10. Q10 - List vs Set Experiment");
            System.out.println("11. Q11 - Sorted Student IDs (TreeSet Navigation)");
            System.out.println("12. Q12 - Hospital Patient List (ArrayList + HashSet)");
            System.out.println("13. Q13 - ListIterator Report (Forward, Backward, Indexes)");
            System.out.println("14. Q14 - ArrayList vs LinkedList Lab & Comparison Table");
            System.out.println("15. Q15 - Mini Student Collection Management System");
            System.out.println("0.  Exit");
            System.out.print("Enter Question Number (0-15): ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 0 and 15.");
                continue;
            }

            if (choice == 0) {
                System.out.println("Exiting Lab Sheet 9. Goodbye!");
                break;
            }

            switch (choice) {
                case 1:  q1();  break;
                case 2:  q2();  break;
                case 3:  q3();  break;
                case 4:  q4();  break;
                case 5:  q5();  break;
                case 6:  q6();  break;
                case 7:  q7();  break;
                case 8:  q8();  break;
                case 9:  q9();  break;
                case 10: q10(); break;
                case 11: q11(); break;
                case 12: q12(); break;
                case 13: q13(); break;
                case 14: q14(); break;
                case 15: q15(); break;
                default: System.out.println("Invalid choice! Choose between 0 and 15.");
            }
        }
        sc.close();
    }

    // Q1. Student List
    static void q1() {
        ArrayList<String> students = new ArrayList<>(Arrays.asList(
            "Aarav", "Bhavna", "Chirag", "Divya", "Eshan",
            "Farah", "Gaurav", "Hina", "Ishaan", "Jiya"
        ));
        System.out.println("Student Names: " + students);
        System.out.println("Total Size: " + students.size());
    }

    // Q2. Marks List
    static void q2() {
        ArrayList<Integer> marks = new ArrayList<>(Arrays.asList(78, 85, 92, 67, 95));
        System.out.println("Marks List: " + marks);
        System.out.println("First Element: " + marks.get(0));
        System.out.println("Middle Element: " + marks.get(marks.size() / 2));
        System.out.println("Last Element: " + marks.get(marks.size() - 1));
    }

    // Q3. Update Student Name
    static void q3() {
        ArrayList<String> students = new ArrayList<>(Arrays.asList("Aman", "Riya", "Kabir", "Neha", "Vikas"));
        System.out.println("Original List: " + students);

        students.set(1, "Riya Sharma"); // Replace 2nd student (index 1)
        System.out.println("After replacing 2nd student: " + students);

        students.remove(3); // Remove 4th student (index 3)
        System.out.println("After removing 4th student: " + students);
    }

    // Q4. Unique Departments
    static void q4() {
        HashSet<String> departments = new HashSet<>();
        departments.add("Computer Science");
        departments.add("Mechanical");
        departments.add("Electrical");
        departments.add("Computer Science"); // Duplicate
        departments.add("Civil");
        departments.add("Mechanical");       // Duplicate

        System.out.println("Unique Departments: " + departments);
    }

    // Q5. Sorted Roll Numbers
    static void q5() {
        TreeSet<Integer> rollNumbers = new TreeSet<>(Arrays.asList(45, 12, 89, 3, 67, 23, 91, 5, 34, 78));
        System.out.println("Sorted Roll Numbers: " + rollNumbers);
    }

    // Q6. ArrayList Searching
    static void q6() {
        ArrayList<String> courses = new ArrayList<>(Arrays.asList("Java", "Python", "Data Structures", "DBMS", "Operating Systems"));
        System.out.println("Available Courses: " + courses);
        System.out.print("Enter course name to search: ");
        String target = sc.nextLine();

        if (courses.contains(target)) {
            System.out.println("'" + target + "' exists in the course list.");
        } else {
            System.out.println("'" + target + "' does NOT exist in the course list.");
        }
    }

    // Q7. Collections Utility Methods
    static void q7() {
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(40, 10, 20, 40, 50, 30, 40));
        System.out.println("Original List: " + nums);

        Collections.sort(nums);
        System.out.println("After sort(): " + nums);

        Collections.reverse(nums);
        System.out.println("After reverse(): " + nums);

        System.out.println("Max element: " + Collections.max(nums));
        System.out.println("Min element: " + Collections.min(nums));
        System.out.println("Frequency of 40: " + Collections.frequency(nums, 40));
    }

    // Q8. LinkedList Student Queue
    static void q8() {
        LinkedList<String> queue = new LinkedList<>(Arrays.asList("Student1", "Student2", "Student3"));
        System.out.println("Initial Lab Queue: " + queue);

        queue.addFirst("PriorityStudent");
        System.out.println("After addFirst(): " + queue);

        queue.addLast("LateStudent");
        System.out.println("After addLast(): " + queue);

        System.out.println("Removed First: " + queue.removeFirst());
        System.out.println("Removed Last: " + queue.removeLast());
        System.out.println("Final Lab Queue: " + queue);
    }

    // Q9. ListIterator Modification
    static void q9() {
        List<String> items = new ArrayList<>(Arrays.asList("Pen", "Pencil", "Eraser", "Scale"));
        System.out.println("Before Iteration: " + items);

        ListIterator<String> it = items.listIterator();
        while (it.hasNext()) {
            String current = it.next();
            if (current.equals("Pencil")) {
                it.set("Gel Pen");         // Replace "Pencil" with "Gel Pen"
                it.add("Highlighter");     // Insert "Highlighter" right after it
            }
        }
        System.out.println("After Iteration Modification: " + items);
    }

    // Q10. List vs Set Experiment
    static void q10() {
        List<Integer> input = Arrays.asList(50, 20, 10, 20, 40, 10, 30);
        ArrayList<Integer> list = new ArrayList<>(input);
        HashSet<Integer> set = new HashSet<>(input);

        System.out.println("Input Values: " + input);
        System.out.println("ArrayList<Integer>: " + list);
        System.out.println("HashSet<Integer>:   " + set);
        System.out.println("Explanation:");
        System.out.println("- ArrayList preserves insertion order and allows duplicate elements.");
        System.out.println("- HashSet automatically removes duplicates and stores elements in hash-based order (no guaranteed insertion order).");
    }

    // Q11. Sorted Student IDs
    static void q11() {
        TreeSet<Integer> ids = new TreeSet<>(Arrays.asList(105, 101, 108, 103, 105, 101, 110));
        System.out.println("Unique Sorted IDs: " + ids);
        System.out.println("first(): " + ids.first());
        System.out.println("last(): " + ids.last());
        System.out.println("higher(105): " + ids.higher(105));
        System.out.println("lower(105): " + ids.lower(105));
    }

    // Q12. Hospital Patient List
    static void q12() {
        ArrayList<String> patientNames = new ArrayList<>();
        HashSet<String> patientIds = new HashSet<>();

        // Add records
        patientNames.add("Ramesh"); patientIds.add("P101");
        patientNames.add("Suresh"); patientIds.add("P102");
        patientNames.add("Anita");  patientIds.add("P103");
        patientIds.add("P101"); // Duplicate ID ignored by HashSet

        System.out.println("Patient Names (List): " + patientNames);
        System.out.println("Unique Patient IDs (Set): " + patientIds);

        // Search
        System.out.println("Contains ID P102? " + patientIds.contains("P102"));
        System.out.println("Contains Name Anita? " + patientNames.contains("Anita"));

        // Remove
        patientNames.remove("Suresh");
        patientIds.remove("P102");
        System.out.println("After Removing Suresh (P102):");
        System.out.println("Patient Names: " + patientNames);
        System.out.println("Patient IDs: " + patientIds);
    }

    // Q13. ListIterator Report
    static void q13() {
        ArrayList<String> courses = new ArrayList<>(Arrays.asList("C", "C++", "Java", "Python", "JavaScript"));
        ListIterator<String> it = courses.listIterator();

        System.out.println("--- Forward Traversal ---");
        while (it.hasNext()) {
            System.out.println("Next Index: " + it.nextIndex() + " -> " + it.next());
        }

        System.out.println("--- Backward Traversal ---");
        while (it.hasPrevious()) {
            System.out.println("Previous Index: " + it.previousIndex() + " -> " + it.previous());
        }
    }

    // Q14. ArrayList vs LinkedList Lab
    static void q14() {
        ArrayList<Integer> arrayList = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        LinkedList<Integer> linkedList = new LinkedList<>(Arrays.asList(10, 20, 30, 40));

        // Insertion at index 2
        arrayList.add(2, 25);
        linkedList.add(2, 25);

        // Deletion at index 1
        arrayList.remove(1);
        linkedList.remove(1);

        // Random Access get()
        int alVal = arrayList.get(2);
        int llVal = linkedList.get(2);

        System.out.println("ArrayList:  " + arrayList + " | Size: " + arrayList.size() + " | get(2): " + alVal);
        System.out.println("LinkedList: " + linkedList + " | Size: " + linkedList.size() + " | get(2): " + llVal);

        System.out.print("Iteration (ArrayList): ");
        for (int n : arrayList) System.out.print(n + " ");
        System.out.print("\nIteration (LinkedList): ");
        for (int n : linkedList) System.out.print(n + " ");
        System.out.println();

        System.out.println("\n--- Comparison Table ---");
        System.out.printf("%-22s | %-28s | %-28s%n", "Operation / Feature", "ArrayList", "LinkedList");
        System.out.println("------------------------------------------------------------------------------------");
        System.out.printf("%-22s | %-28s | %-28s%n", "Underlying Structure", "Dynamic Resizable Array", "Doubly Linked List");
        System.out.printf("%-22s | %-28s | %-28s%n", "get(index)", "O(1) - Very Fast", "O(n) - Sequential Traversal");
        System.out.printf("%-22s | %-28s | %-28s%n", "Middle Insert/Delete", "O(n) - Shifts elements", "O(1) once node is located");
        System.out.printf("%-22s | %-28s | %-28s%n", "Memory Overhead", "Low (stores data only)", "High (data + 2 pointers)");
    }

    // Q15. Mini Student Collection Management System
    static void q15() {
        ArrayList<String> studentRecords = new ArrayList<>(); // Insertion order, allows duplicates
        HashSet<Integer> uniqueIds = new HashSet<>();         // Fast O(1) lookup, unique, unordered
        TreeSet<Integer> sortedIds = new TreeSet<>();         // Unique & automatically sorted

        // Pre-populate sample data
        addStudentRecord(studentRecords, uniqueIds, sortedIds, 103, "Ananya");
        addStudentRecord(studentRecords, uniqueIds, sortedIds, 101, "Rohan");
        addStudentRecord(studentRecords, uniqueIds, sortedIds, 105, "Sneha");

        while (true) {
            System.out.println("\n--- Q15: Mini Student Collection Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student by ID");
            System.out.println("3. Search Student ID");
            System.out.println("4. Display All (List vs Set vs SortedSet)");
            System.out.println("5. Traverse Records (Forward & Backward using ListIterator)");
            System.out.println("6. Count Total Students");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter sub-choice: ");

            int sub;
            try {
                sub = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!");
                continue;
            }

            if (sub == 0) break;

            switch (sub) {
                case 1:
                    try {
                        System.out.print("Enter Student ID (integer): ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();
                        addStudentRecord(studentRecords, uniqueIds, sortedIds, id, name);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID format!");
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Enter Student ID to remove: ");
                        int remId = Integer.parseInt(sc.nextLine());
                        if (uniqueIds.remove(remId)) {
                            sortedIds.remove(remId);
                            studentRecords.removeIf(rec -> rec.startsWith(remId + " - "));
                            System.out.println("Student ID " + remId + " removed.");
                        } else {
                            System.out.println("Student ID not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID format!");
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Enter Student ID to search: ");
                        int searchId = Integer.parseInt(sc.nextLine());
                        System.out.println("Exists in HashSet? " + uniqueIds.contains(searchId));
                        if (sortedIds.contains(searchId)) {
                            System.out.println("Next Higher ID in TreeSet: " + sortedIds.higher(searchId));
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID format!");
                    }
                    break;
                case 4:
                    System.out.println("1) ArrayList (List - Insertion Order): " + studentRecords);
                    System.out.println("2) HashSet   (Set  - Unordered Unique): " + uniqueIds);
                    System.out.println("3) TreeSet   (SortedSet - Sorted Unique): " + sortedIds);
                    break;
                case 5:
                    ListIterator<String> lit = studentRecords.listIterator();
                    System.out.print("Forward:  ");
                    while (lit.hasNext()) System.out.print("[" + lit.next() + "] ");
                    System.out.print("\nBackward: ");
                    while (lit.hasPrevious()) System.out.print("[" + lit.previous() + "] ");
                    System.out.println();
                    break;
                case 6:
                    System.out.println("Total Students (ArrayList size): " + studentRecords.size());
                    System.out.println("Unique IDs (HashSet size):     " + uniqueIds.size());
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    static void addStudentRecord(ArrayList<String> records, HashSet<Integer> hashSet, TreeSet<Integer> treeSet, int id, String name) {
        if (!hashSet.add(id)) {
            System.out.println("Duplicate ID " + id + " rejected by Set! (List would allow it, Set enforces uniqueness).");
            return;
        }
        treeSet.add(id);
        records.add(id + " - " + name);
        System.out.println("Added: " + id + " - " + name);
    }
}