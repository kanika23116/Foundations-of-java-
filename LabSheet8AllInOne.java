import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

// --- Generic Classes for Q1 - Q15 ---

// Q1. Generic Box
class Box<T> {
    private T value;
    public Box(T value) { this.value = value; }
    public T getValue() { return value; }
}

// Q2. Generic Result
class Result<T> {
    private T marks;
    public Result(T marks) { this.marks = marks; }
    public T getMarks() { return marks; }
}

// Q3. Generic Student (1 Type Parameter)
class StudentIdOnly<T> {
    private T id;
    public StudentIdOnly(T id) { this.id = id; }
    public T getId() { return id; }
}

// Q4 & Q5. Generic Pair (2 Type Parameters)
class Pair<T, U> {
    private T first;
    private U second;
    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }
    public T getFirst() { return first; }
    public U getSecond() { return second; }
}

// Q6. Generic Employee
class Employee<T, U> {
    private T empId;
    private U empName;
    public Employee(T empId, U empName) {
        this.empId = empId;
        this.empName = empName;
    }
    public void display() {
        System.out.println("Employee ID: " + empId + " | Name: " + empName);
    }
}

// Q12. Generic Container
class Container<T> {
    private T item;
    public void add(T item) { this.item = item; }
    public T get() { return item; }
}

// Q13 & Q15. Generic Student (3 Type Parameters)
class Student<T, U, V> {
    private T id;
    private U name;
    private V marks;

    public Student(T id, U name, V marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public T getId() { return id; }
    public U getName() { return name; }
    public V getMarks() { return marks; }

    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks);
    }

    // Overriding equals() so ArrayList.contains() works properly in Q15
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student<?, ?, ?> student = (Student<?, ?, ?>) o;
        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

// --- Main Menu-Driven Class ---
public class LabSheet8AllInOne {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n================ JAVA LAB SHEET 8: GENERICS (MENU) ================");
            System.out.println("1.  Q1  - Generic Box<T>");
            System.out.println("2.  Q2  - Generic Result<T>");
            System.out.println("3.  Q3  - Generic Student<T>");
            System.out.println("4.  Q4  - Generic Pair<T, U> (Employee)");
            System.out.println("5.  Q5  - Product Pair<T, U>");
            System.out.println("6.  Q6  - Generic Employee<T, U> with display()");
            System.out.println("7.  Q7  - Generic Method display()");
            System.out.println("8.  Q8  - Generic Method for Three Values");
            System.out.println("9.  Q9  - Generic ArrayList<Integer>");
            System.out.println("10. Q10 - Generic String List Operations");
            System.out.println("11. Q11 - Search in Generic List");
            System.out.println("12. Q12 - Generic Container<T>");
            System.out.println("13. Q13 - Generic Class with Three Parameters Student<T, U, V>");
            System.out.println("14. Q14 - Generic Method and ArrayList<T>");
            System.out.println("15. Q15 - Mini Generic Student Management Program");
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
                System.out.println("Exiting Lab Sheet 8. Goodbye!");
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

    // Q1. Generic Box
    static void q1() {
        Box<Integer> intBox = new Box<>(100);
        Box<String> strBox = new Box<>("Hello Generics");
        Box<Double> dblBox = new Box<>(99.95);

        System.out.println("Integer Value: " + intBox.getValue());
        System.out.println("String Value: " + strBox.getValue());
        System.out.println("Double Value: " + dblBox.getValue());
    }

    // Q2. Generic Result
    static void q2() {
        Result<Integer> intResult = new Result<>(88);
        Result<Double> dblResult = new Result<>(92.75);

        System.out.println("Integer Marks: " + intResult.getMarks());
        System.out.println("Double Marks: " + dblResult.getMarks());
    }

    // Q3. Generic Student
    static void q3() {
        StudentIdOnly<Integer> s1 = new StudentIdOnly<>(101);
        System.out.println("Student ID: " + s1.getId());
    }

    // Q4. Generic Pair
    static void q4() {
        Pair<Integer, String> emp = new Pair<>(501, "Aarav Sharma");
        System.out.println("Employee ID: " + emp.getFirst() + ", Employee Name: " + emp.getSecond());
    }

    // Q5. Product Pair
    static void q5() {
        Pair<String, Double> p1 = new Pair<>("P101", 499.99);
        Pair<String, Double> p2 = new Pair<>("P102", 1299.50);
        Pair<String, Double> p3 = new Pair<>("P103", 249.00);

        System.out.println("Product 1 -> ID: " + p1.getFirst() + ", Price: Rs." + p1.getSecond());
        System.out.println("Product 2 -> ID: " + p2.getFirst() + ", Price: Rs." + p2.getSecond());
        System.out.println("Product 3 -> ID: " + p3.getFirst() + ", Price: Rs." + p3.getSecond());
    }

    // Q6. Generic Employee
    static void q6() {
        Employee<Integer, String> emp1 = new Employee<>(1001, "Priya Verma");
        Employee<String, String> emp2 = new Employee<>("EMP-02", "Rohan Das");
        emp1.display();
        emp2.display();
    }

    // Q7. Generic Method
    static <T> void display(T value) {
        System.out.println("Value (" + value.getClass().getSimpleName() + "): " + value);
    }

    static void q7() {
        display(42);
        display(3.14);
        display("Java Generics");
        display('A');
    }

    // Q8. Generic Method for Three Values
    static <T> void displayThree(T val1, T val2, T val3) {
        System.out.println("Values: " + val1 + ", " + val2 + ", " + val3);
    }

    static void q8() {
        displayThree(10, 20, 30);
        displayThree("Apple", "Banana", "Cherry");
        displayThree(1.1, 2.2, 3.3);
    }

    // Q9. Generic ArrayList
    static void q9() {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            numbers.add(i * 10);
        }
        System.out.print("10 Numbers in ArrayList: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Q10. Generic String List
    static void q10() {
        ArrayList<String> names = new ArrayList<>();
        names.add("Aman");
        names.add("Bhavna");
        names.add("Chirag");
        names.add("Divya");
        names.add("Eshan");
        System.out.println("Initial List: " + names);

        System.out.println("Element at index 2 (get): " + names.get(2));
        names.set(1, "Bhumi");
        System.out.println("After set(1, \"Bhumi\"): " + names);

        names.remove("Divya");
        System.out.println("After remove(\"Divya\"): " + names);
        System.out.println("Total Size: " + names.size());
    }

    // Q11. Search in Generic List
    static void q11() {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            list.add(i * 5); // 5, 10, 15, ..., 50
        }
        System.out.println("List elements: " + list);
        System.out.print("Enter a number to search: ");
        try {
            int target = Integer.parseInt(sc.nextLine());
            if (list.contains(target)) {
                System.out.println(target + " exists in the list.");
            } else {
                System.out.println(target + " does NOT exist in the list.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter an integer.");
        }
    }

    // Q12. Generic Container
    static void q12() {
        Container<Integer> c1 = new Container<>();
        c1.add(555);

        Container<String> c2 = new Container<>();
        c2.add("Container Text");

        Container<Double> c3 = new Container<>();
        c3.add(78.9);

        System.out.println("Integer Container: " + c1.get());
        System.out.println("String Container: " + c2.get());
        System.out.println("Double Container: " + c3.get());
    }

    // Q13. Generic Class with Three Parameters
    static void q13() {
        Student<Integer, String, Double> s1 = new Student<>(1, "Karan", 89.5);
        Student<Integer, String, Double> s2 = new Student<>(2, "Meera", 94.0);
        Student<Integer, String, Double> s3 = new Student<>(3, "Nikhil", 76.25);

        s1.display();
        s2.display();
        s3.display();
    }

    // Q14. Generic Method and ArrayList
    static <T> void printList(ArrayList<T> list) {
        System.out.print("List Elements: ");
        for (T element : list) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    static void q14() {
        ArrayList<Integer> intList = new ArrayList<>();
        intList.add(10);
        intList.add(20);
        intList.add(30);

        ArrayList<String> strList = new ArrayList<>();
        strList.add("Java");
        strList.add("Python");
        strList.add("C++");

        printList(intList);
        printList(strList);
    }

    // Q15. Mini Generic Student Management Program
    static void q15() {
        // Type-safe ArrayList storing only Student<Integer, String, Double>
        ArrayList<Student<Integer, String, Double>> studentList = new ArrayList<>();

        // Adding 5 students using add() and constructor
        studentList.add(new Student<>(101, "Ananya", 91.5));
        studentList.add(new Student<>(102, "Rohan", 84.0));
        studentList.add(new Student<>(103, "Sneha", 95.2));
        studentList.add(new Student<>(104, "Vikram", 78.8));
        studentList.add(new Student<>(105, "Pooja", 88.4));

        // Compile-time type safety demonstration:
        // studentList.add("Invalid String"); // Would cause a compile-time error!

        System.out.println("--- All Students ---");
        for (int i = 0; i < studentList.size(); i++) {
            studentList.get(i).display(); // Using get() and size()
        }

        System.out.println("Total Number of Students: " + studentList.size());

        // Search for a student by ID using contains()
        System.out.print("Enter Student ID to search (e.g., 103): ");
        try {
            int searchId = Integer.parseInt(sc.nextLine());
            Student<Integer, String, Double> searchKey = new Student<>(searchId, "", 0.0);

            if (studentList.contains(searchKey)) {
                System.out.println("Student Found!");
                for (Student<Integer, String, Double> s : studentList) {
                    if (s.getId().equals(searchId)) {
                        s.display();
                        break;
                    }
                }
            } else {
                System.out.println("Student with ID " + searchId + " not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Enter a numeric Student ID.");
        }
    }
}