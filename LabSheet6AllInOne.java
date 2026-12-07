import java.util.Scanner;

// --- Custom Exceptions (for Q10 - Q15) ---
class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) { super(msg); }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) { super(msg); }
}

class InvalidPatientAgeException extends Exception {
    public InvalidPatientAgeException(String msg) { super(msg); }
}

class InvalidDosageException extends Exception {
    public InvalidDosageException(String msg) { super(msg); }
}

class InvalidExamMarksException extends Exception {
    public InvalidExamMarksException(String msg) { super(msg); }
}

class InvalidQuantityException extends Exception {
    public InvalidQuantityException(String msg) { super(msg); }
}

class InsufficientMedicineStockException extends Exception {
    public InsufficientMedicineStockException(String msg) { super(msg); }
}

// --- Main Menu-Driven Class ---
public class LabSheet6AllInOne {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n================ JAVA LAB SHEET 6 (MENU) ================");
            System.out.println("1.  Q1  - ArithmeticException");
            System.out.println("2.  Q2  - ArrayIndexOutOfBoundsException");
            System.out.println("3.  Q3  - NumberFormatException");
            System.out.println("4.  Q4  - Multiple catch Blocks");
            System.out.println("5.  Q5  - Using finally");
            System.out.println("6.  Q6  - Using throw");
            System.out.println("7.  Q7  - Using throws");
            System.out.println("8.  Q8  - Nested try-catch");
            System.out.println("9.  Q9  - Exception Propagation");
            System.out.println("10. Q10 - User-Defined Exception (Marks)");
            System.out.println("11. Q11 - Bank Withdrawal System");
            System.out.println("12. Q12 - Hospital Patient Age Validation");
            System.out.println("13. Q13 - Drug Dosage Validation");
            System.out.println("14. Q14 - Online Examination System");
            System.out.println("15. Q15 - Pharmacy Inventory System");
            System.out.println("0.  Exit");
            System.out.print("Enter Question Number (0-15): ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number between 0 and 15.");
                continue;
            }

            if (choice == 0) {
                System.out.println("Exiting Lab Sheet 6. Goodbye!");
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

    // Q1. ArithmeticException
    static void q1() {
        try {
            System.out.print("Enter numerator: ");
            int a = Integer.parseInt(sc.nextLine());
            System.out.print("Enter denominator: ");
            int b = Integer.parseInt(sc.nextLine());
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Enter valid integers.");
        }
    }

    // Q2. ArrayIndexOutOfBoundsException
    static void q2() {
        int[] arr = {10, 20, 30, 40, 50};
        try {
            System.out.print("Enter index (0-4): ");
            int idx = Integer.parseInt(sc.nextLine());
            System.out.println("Element: " + arr[idx]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid index! Range is 0 to 4.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Enter a valid integer index.");
        }
    }

    // Q3. NumberFormatException
    static void q3() {
        System.out.print("Enter a string to convert into integer: ");
        String str = sc.nextLine();
        try {
            int num = Integer.parseInt(str);
            System.out.println("Converted integer: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + str + "' is not a valid integer.");
        }
    }

    // Q4. Multiple catch Blocks
    static void q4() {
        int[] arr = {5, 15, 25, 35, 45};
        try {
            System.out.print("Enter first number: ");
            int a = Integer.parseInt(sc.nextLine());
            System.out.print("Enter second number: ");
            int b = Integer.parseInt(sc.nextLine());
            System.out.println("Division: " + (a / b));

            System.out.print("Enter array index (0-4): ");
            int idx = Integer.parseInt(sc.nextLine());
            System.out.println("Element: " + arr[idx]);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: Cannot divide by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Index out of range (0-4).");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Enter valid numbers only.");
        }
    }

    // Q5. Using finally
    static void q5() {
        try {
            System.out.print("Enter numerator: ");
            int a = Integer.parseInt(sc.nextLine());
            System.out.print("Enter denominator: ");
            int b = Integer.parseInt(sc.nextLine());
            System.out.println("Result: " + (a / b));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Program execution completed.");
        }
    }

    // Q6. Using throw
    static void q6() {
        try {
            System.out.print("Enter student marks (0-100): ");
            int marks = Integer.parseInt(sc.nextLine());
            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException("Marks must be between 0 and 100.");
            }
            System.out.println("Valid marks: " + marks);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Q7. Using throws
    static void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new Exception("Access Denied: Age must be 18 or above.");
        }
        System.out.println("Access Granted: Eligible age.");
    }

    static void q7() {
        try {
            System.out.print("Enter age: ");
            int age = Integer.parseInt(sc.nextLine());
            checkAge(age);
        } catch (Exception e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }
    }

    // Q8. Nested try-catch
    static void q8() {
        int[] data = {100, 200, 300};
        try {
            System.out.print("Enter numerator: ");
            int a = Integer.parseInt(sc.nextLine());
            System.out.print("Enter denominator: ");
            int b = Integer.parseInt(sc.nextLine());
            System.out.println("Division: " + (a / b));

            try {
                System.out.print("Enter array index (0-2): ");
                int idx = Integer.parseInt(sc.nextLine());
                System.out.println("Array value: " + data[idx]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner Catch: Array index out of bounds.");
            }
        } catch (ArithmeticException e) {
            System.out.println("Outer Catch: Cannot divide by zero.");
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Enter valid integers.");
        }
    }

    // Q9. Exception Propagation
    static void method3() {
        int x = 10 / 0; // Generates ArithmeticException
    }
    static void method2() { method3(); }
    static void method1() { method2(); }

    static void q9() {
        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Exception propagated from method3() and caught in main/q9(): " + e.getMessage());
        }
    }

    // Q10. User-Defined Exception
    static void q10() {
        try {
            System.out.print("Enter marks (0-100): ");
            int marks = Integer.parseInt(sc.nextLine());
            if (marks < 0 || marks > 100) {
                throw new InvalidMarksException("Marks outside valid range (0-100).");
            }
            System.out.println("Valid Marks Recorded: " + marks);
        } catch (InvalidMarksException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Enter numeric marks.");
        }
    }

    // Q11. Bank Withdrawal System
    static void q11() {
        try {
            System.out.print("Enter account balance: ");
            double balance = Double.parseDouble(sc.nextLine());
            System.out.print("Enter withdrawal amount: ");
            double amount = Double.parseDouble(sc.nextLine());

            if (amount < 0) {
                throw new IllegalArgumentException("Withdrawal amount cannot be negative.");
            }
            if (amount > balance) {
                throw new InsufficientBalanceException("Withdrawal amount exceeds available balance.");
            }
            balance -= amount;
            System.out.println("Withdrawal successful! Remaining balance: " + balance);
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Enter valid numeric amounts.");
        } catch (InsufficientBalanceException | IllegalArgumentException e) {
            System.out.println("Transaction Error: " + e.getMessage());
        } finally {
            System.out.println("Bank transaction completed.");
        }
    }

    // Q12. Hospital Patient Age Validation
    static void q12() {
        try {
            System.out.print("Enter patient name: ");
            String name = sc.nextLine();
            System.out.print("Enter patient age: ");
            int age = Integer.parseInt(sc.nextLine());

            if (age < 0 || age > 120) {
                throw new InvalidPatientAgeException("Age must be between 0 and 120.");
            }
            System.out.println("Patient Registered: " + name + " (Age: " + age + ")");
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Age must be numeric.");
        } catch (InvalidPatientAgeException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }

    // Q13. Drug Dosage Validation
    static void q13() {
        try {
            System.out.print("Enter patient name: ");
            String patient = sc.nextLine();
            System.out.print("Enter drug name: ");
            String drug = sc.nextLine();
            System.out.print("Enter dosage (mg): ");
            double dosage = Double.parseDouble(sc.nextLine());

            if (dosage <= 0 || dosage > 1000) {
                throw new InvalidDosageException("Dosage must be between 1 mg and 1000 mg.");
            }
            System.out.println("Approved: " + dosage + " mg of " + drug + " for " + patient);
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Enter numeric dosage.");
        } catch (InvalidDosageException e) {
            System.out.println("Dosage Error: " + e.getMessage());
        } finally {
            System.out.println("Dosage validation is completed.");
        }
    }

    // Q14. Online Examination System
    static void q14() {
        try {
            System.out.print("Enter exam marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            if (marks < 0 || marks > 100) {
                throw new InvalidExamMarksException("Marks must be between 0 and 100.");
            }
            System.out.println(marks >= 40 ? "Result: PASS" : "Result: FAIL");
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Enter numeric marks.");
        } catch (InvalidExamMarksException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } finally {
            System.out.println("Exam evaluation completed.");
        }
    }

    // Q15. Pharmacy Inventory System
    static void q15() {
        try {
            System.out.print("Enter medicine name: ");
            String med = sc.nextLine();
            System.out.print("Enter available quantity: ");
            int avail = Integer.parseInt(sc.nextLine());
            System.out.print("Enter required quantity: ");
            int req = Integer.parseInt(sc.nextLine());

            if (avail < 0 || req < 0) {
                throw new InvalidQuantityException("Quantities cannot be negative.");
            }
            if (req > avail) {
                throw new InsufficientMedicineStockException("Insufficient stock for " + med + ".");
            }
            System.out.println("Dispensed " + req + " units of " + med + ". Remaining: " + (avail - req));
        } catch (NumberFormatException e) {
            System.out.println("Input Error: Quantities must be valid integers.");
        } catch (InvalidQuantityException e) {
            System.out.println("Quantity Error: " + e.getMessage());
        } catch (InsufficientMedicineStockException e) {
            System.out.println("Stock Error: " + e.getMessage());
        } finally {
            System.out.println("Inventory transaction is completed.");
        }
    }
}