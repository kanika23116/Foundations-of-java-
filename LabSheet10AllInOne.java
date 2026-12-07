import java.io.*;
import java.util.Scanner;

public class LabSheet10AllInOne {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n================ JAVA LAB SHEET 10: FILE HANDLING (MENU) ================");
            System.out.println("1.  Q1  - Create and Write to a File (student.txt)");
            System.out.println("2.  Q2  - Read Data from a File (student.txt)");
            System.out.println("3.  Q3  - Count Characters, Words and Lines (data.txt)");
            System.out.println("4.  Q4  - Append Data to an Existing File (students.txt)");
            System.out.println("5.  Q5  - Copy One File into Another File (source.txt -> backup.txt)");
            System.out.println("6.  Q6  - Search for a Word in a File (notes.txt)");
            System.out.println("7.  Q7  - Display File Information");
            System.out.println("8.  Q8  - Count Vowels, Consonants, Digits and Spaces (input.txt)");
            System.out.println("9.  Q9  - Student Record File (5 Students in student_records.txt)");
            System.out.println("10. Q10 - File-Based Employee Management (employees.txt)");
            System.out.println("0.  Exit");
            System.out.print("Enter Question Number (0-10): ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 0 and 10.");
                continue;
            }

            if (choice == 0) {
                System.out.println("Exiting Lab Sheet 10. Goodbye!");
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
                default: System.out.println("Invalid choice! Choose between 0 and 10.");
            }
        }
        sc.close();
    }

    // Q1. Create and Write to a File
    static void q1() {
        File file = new File("student.txt");
        try (FileWriter writer = new FileWriter(file)) {
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            }
            writer.write("Student Name: Aarav Sharma\n");
            writer.write("Roll Number: 101\n");
            writer.write("Course: B.Tech Computer Science\n");
            writer.write("Semester: 3rd\n");
            System.out.println("student.txt successfully created and data written.");
        } catch (IOException e) {
            System.out.println("Error writing to student.txt: " + e.getMessage());
        }
    }

    // Q2. Read Data from a File
    static void q2() {
        File file = new File("student.txt");
        if (!file.exists()) {
            System.out.println("Error: student.txt does not exist! Please run Q1 first.");
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            System.out.println("--- Contents of student.txt ---");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading student.txt: " + e.getMessage());
        }
    }

    // Q3. Count Characters, Words and Lines
    static void q3() {
        File file = new File("data.txt");
        // Create sample data.txt if it does not exist yet
        if (!file.exists()) {
            try (FileWriter fw = new FileWriter(file)) {
                fw.write("Java File Handling Lab.\n");
                fw.write("Counting lines, words, and characters.\n");
                fw.write("Third line of sample text.");
                System.out.println("Created sample data.txt automatically.");
            } catch (IOException e) {
                System.out.println("Error creating data.txt: " + e.getMessage());
                return;
            }
        }

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length();
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    wordCount += trimmed.split("\\s+").length;
                }
            }
            System.out.println("--- Analysis of data.txt ---");
            System.out.println("Lines:      " + lineCount);
            System.out.println("Words:      " + wordCount);
            System.out.println("Characters: " + charCount);
        } catch (IOException e) {
            System.out.println("Error reading data.txt: " + e.getMessage());
        }
    }

    // Q4. Append Data to an Existing File
    static void q4() {
        try (FileWriter writer = new FileWriter("students.txt", true)) { // true enables append mode
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Roll Number: ");
            String roll = sc.nextLine();
            System.out.print("Enter Marks: ");
            String marks = sc.nextLine();

            writer.write("Roll No: " + roll + " | Name: " + name + " | Marks: " + marks + "\n");
            System.out.println("Record appended successfully to students.txt.");
        } catch (IOException e) {
            System.out.println("Error appending to students.txt: " + e.getMessage());
        }
    }

    // Q5. Copy One File into Another File
    static void q5() {
        File source = new File("source.txt");
        if (!source.exists()) {
            try (FileWriter fw = new FileWriter(source)) {
                fw.write("This is the original content inside source.txt.\nLine 2 of source file.");
                System.out.println("Created sample source.txt automatically.");
            } catch (IOException e) {
                System.out.println("Error creating source.txt: " + e.getMessage());
                return;
            }
        }

        try (FileReader reader = new FileReader(source);
             FileWriter writer = new FileWriter("backup.txt")) {
            int ch;
            while ((ch = reader.read()) != -1) {
                writer.write(ch);
            }
            System.out.println("Copying operation completed: source.txt -> backup.txt");
        } catch (IOException e) {
            System.out.println("Error copying file: " + e.getMessage());
        }
    }

    // Q6. Search for a Word in a File
    static void q6() {
        File notes = new File("notes.txt");
        if (!notes.exists()) {
            try (FileWriter fw = new FileWriter(notes)) {
                fw.write("Java is object oriented. Java supports file handling and exception handling.\n");
                fw.write("Practice Java daily to master programming.");
                System.out.println("Created sample notes.txt automatically.");
            } catch (IOException e) {
                System.out.println("Error creating notes.txt: " + e.getMessage());
                return;
            }
        }

        System.out.print("Enter word to search in notes.txt: ");
        String target = sc.nextLine().trim();
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(notes))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.toLowerCase().contains(target.toLowerCase())) {
                    String[] words = line.split("\\W+");
                    for (String w : words) {
                        if (w.equalsIgnoreCase(target)) {
                            count++;
                        }
                    }
                }
            }
            if (count > 0) {
                System.out.println("Word '" + target + "' FOUND! Occurrences: " + count);
            } else {
                System.out.println("Word '" + target + "' NOT found in notes.txt.");
            }
        } catch (IOException e) {
            System.out.println("Error searching notes.txt: " + e.getMessage());
        }
    }

    // Q7. Display File Information
    static void q7() {
        System.out.print("Enter file name (e.g., student.txt): ");
        String fileName = sc.nextLine();
        File file = new File(fileName);

        System.out.println("--- File Information ---");
        System.out.println("Exists:        " + file.exists());
        if (file.exists()) {
            System.out.println("File Name:     " + file.getName());
            System.out.println("Absolute Path: " + file.getAbsolutePath());
            System.out.println("File Size:     " + file.length() + " bytes");
            System.out.println("Is File:       " + file.isFile());
            System.out.println("Is Directory:  " + file.isDirectory());
            System.out.println("Is Readable:   " + file.canRead());
            System.out.println("Is Writable:   " + file.canWrite());
        } else {
            System.out.println("File does not exist at path: " + file.getAbsolutePath());
        }
    }

    // Q8. Count Vowels, Consonants, Digits and Spaces
    static void q8() {
        File input = new File("input.txt");
        if (!input.exists()) {
            try (FileWriter fw = new FileWriter(input)) {
                fw.write("Java 21 File Handling 101!");
                System.out.println("Created sample input.txt automatically.");
            } catch (IOException e) {
                System.out.println("Error creating input.txt: " + e.getMessage());
                return;
            }
        }

        int vowels = 0, consonants = 0, digits = 0, spaces = 0;

        try (FileReader reader = new FileReader(input)) {
            int ch;
            while ((ch = reader.read()) != -1) {
                char c = Character.toLowerCase((char) ch);
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vowels++;
                } else if (c >= 'a' && c <= 'z') {
                    consonants++;
                } else if (Character.isDigit(c)) {
                    digits++;
                } else if (c == ' ') {
                    spaces++;
                }
            }
            System.out.println("--- Character Analysis of input.txt ---");
            System.out.println("Vowels:     " + vowels);
            System.out.println("Consonants: " + consonants);
            System.out.println("Digits:     " + digits);
            System.out.println("Spaces:     " + spaces);
        } catch (IOException e) {
            System.out.println("Error reading input.txt: " + e.getMessage());
        }
    }

    // Q9. Student Record File
    static void q9() {
        String filename = "student_records.txt";
        try (FileWriter writer = new FileWriter(filename)) {
            System.out.println("Enter details for 5 students:");
            for (int i = 1; i <= 5; i++) {
                System.out.println("Student " + i + ":");
                System.out.print("  Roll Number: ");
                String roll = sc.nextLine();
                System.out.print("  Name: ");
                String name = sc.nextLine();
                System.out.print("  Course: ");
                String course = sc.nextLine();
                System.out.print("  Marks: ");
                String marks = sc.nextLine();

                writer.write("Roll: " + roll + " | Name: " + name + " | Course: " + course + " | Marks: " + marks + "\n");
            }
            System.out.println("All 5 records saved to " + filename + ".");
        } catch (IOException e) {
            System.out.println("Error writing student records: " + e.getMessage());
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            System.out.println("\n--- Reading Records from " + filename + " ---");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading student records: " + e.getMessage());
        }
    }

    // Q10. File-Based Employee Management
    static void q10() {
        File empFile = new File("employees.txt");
        while (true) {
            System.out.println("\n--- Q10: Employee Management (employees.txt) ---");
            System.out.println("1. Add Employee Record");
            System.out.println("2. Search Employee by ID");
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

            if (sub == 1) {
                try (FileWriter writer = new FileWriter(empFile, true)) {
                    System.out.print("Enter Employee ID: ");
                    String id = sc.nextLine().trim();
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine().trim();
                    System.out.print("Enter Salary: ");
                    String salary = sc.nextLine().trim();

                    writer.write(id + "," + name + "," + dept + "," + salary + "\n");
                    System.out.println("Employee record saved to employees.txt.");
                } catch (IOException e) {
                    System.out.println("Error writing employee record: " + e.getMessage());
                }
            } else if (sub == 2) {
                if (!empFile.exists()) {
                    System.out.println("Error: employees.txt does not exist yet! Add a record first.");
                    continue;
                }
                System.out.print("Enter Employee ID to search: ");
                String searchId = sc.nextLine().trim();
                boolean found = false;

                try (BufferedReader reader = new BufferedReader(new FileReader(empFile))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String[] parts = line.split(",");
                        if (parts.length == 4 && parts[0].equalsIgnoreCase(searchId)) {
                            System.out.println("Employee Found -> ID: " + parts[0] +
                                               " | Name: " + parts[1] +
                                               " | Department: " + parts[2] +
                                               " | Salary: " + parts[3]);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Employee record not found.");
                    }
                } catch (IOException e) {
                    System.out.println("Error reading employees.txt: " + e.getMessage());
                }
            } else {
                System.out.println("Invalid option!");
            }
        }
    }
}
