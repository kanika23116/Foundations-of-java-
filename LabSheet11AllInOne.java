import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;

public class LabSheet11AllInOne {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LabSheet11AllInOne::showMainMenu);
    }

    // Main Dashboard Launcher
    static void showMainMenu() {
        JFrame launcher = new JFrame("Java Lab Sheet 11 — GUI & Event Handling Launcher");
        launcher.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        launcher.setSize(520, 480);
        launcher.setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel("Select a Lab Sheet 11 GUI Program to Launch", SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.setBorder(BorderFactory.createEmptyBorder(12, 10, 8, 10));
        launcher.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(10, 1, 6, 6));
        grid.setBorder(BorderFactory.createEmptyBorder(5, 20, 15, 20));

        String[] titles = {
            "Q1. Student Registration Form (AWT)",
            "Q2. Simple Calculator (AWT)",
            "Q3. Student Login Form (Swing)",
            "Q4. Student Marksheet GUI (Swing)",
            "Q5. Course Selection Form (Swing)",
            "Q6. Employee Registration Form (AWT)",
            "Q7. Temperature Converter (Swing)",
            "Q8. Simple Notepad (Swing)",
            "Q9. Student Feedback Form (Swing)",
            "Q10. Mini Banking GUI Application (Swing)"
        };

        Runnable[] actions = {
            LabSheet11AllInOne::launchQ1,
            LabSheet11AllInOne::launchQ2,
            LabSheet11AllInOne::launchQ3,
            LabSheet11AllInOne::launchQ4,
            LabSheet11AllInOne::launchQ5,
            LabSheet11AllInOne::launchQ6,
            LabSheet11AllInOne::launchQ7,
            LabSheet11AllInOne::launchQ8,
            LabSheet11AllInOne::launchQ9,
            LabSheet11AllInOne::launchQ10
        };

        for (int i = 0; i < titles.length; i++) {
            JButton btn = new JButton(titles[i]);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            int idx = i;
            btn.addActionListener(e -> actions[idx].run());
            grid.add(btn);
        }

        launcher.add(grid, BorderLayout.CENTER);
        launcher.setLocationRelativeTo(null);
        launcher.setVisible(true);
    }

    // =========================================================================
    // Q1. Student Registration Form — AWT
    // =========================================================================
    static void launchQ1() {
        Frame f = new Frame("Q1 - Student Registration Form (AWT)");
        f.setSize(450, 420);
        f.setLayout(new GridLayout(7, 2, 10, 10));

        Label lblName = new Label("Student Name:");
        TextField tfName = new TextField();

        Label lblRoll = new Label("Roll Number:");
        TextField tfRoll = new TextField();

        Label lblCourse = new Label("Course:");
        TextField tfCourse = new TextField();

        Label lblGender = new Label("Gender:");
        Panel genderPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
        CheckboxGroup cbg = new CheckboxGroup();
        Checkbox cbMale = new Checkbox("Male", cbg, true);
        Checkbox cbFemale = new Checkbox("Female", cbg, false);
        genderPanel.add(cbMale);
        genderPanel.add(cbFemale);

        Label lblSem = new Label("Semester:");
        Choice chSem = new Choice();
        for (int i = 1; i <= 8; i++) chSem.add("Semester " + i);

        Button btnSubmit = new Button("Submit");
        Button btnReset = new Button("Reset");

        TextArea output = new TextArea(4, 30);
        output.setEditable(false);

        btnSubmit.addActionListener(e -> {
            Checkbox selectedGender = cbg.getSelectedCheckbox();
            String gender = (selectedGender != null) ? selectedGender.getLabel() : "Not Selected";
            output.setText(
                "Name: " + tfName.getText() + "\n" +
                "Roll No: " + tfRoll.getText() + "\n" +
                "Course: " + tfCourse.getText() + "\n" +
                "Gender: " + gender + " | " + chSem.getSelectedItem()
            );
        });

        btnReset.addActionListener(e -> {
            tfName.setText("");
            tfRoll.setText("");
            tfCourse.setText("");
            cbg.setSelectedCheckbox(cbMale);
            chSem.select(0);
            output.setText("");
        });

        f.add(lblName); f.add(tfName);
        f.add(lblRoll); f.add(tfRoll);
        f.add(lblCourse); f.add(tfCourse);
        f.add(lblGender); f.add(genderPanel);
        f.add(lblSem); f.add(chSem);
        f.add(btnSubmit); f.add(btnReset);
        f.add(new Label("Submitted Info:")); f.add(output);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { f.dispose(); }
        });
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q2. Simple Calculator — AWT
    // =========================================================================
    static void launchQ2() {
        Frame f = new Frame("Q2 - Simple Calculator (AWT)");
        f.setSize(400, 260);
        f.setLayout(new GridLayout(4, 2, 10, 10));

        TextField tf1 = new TextField();
        TextField tf2 = new TextField();
        TextField tfResult = new TextField();
        tfResult.setEditable(false);

        Panel btnPanel = new Panel(new FlowLayout());
        Button btnAdd = new Button("+");
        Button btnSub = new Button("-");
        Button btnMul = new Button("*");
        Button btnDiv = new Button("/");
        btnPanel.add(btnAdd);
        btnPanel.add(btnSub);
        btnPanel.add(btnMul);
        btnPanel.add(btnDiv);

        ActionListener calcListener = e -> {
            try {
                double n1 = Double.parseDouble(tf1.getText().trim());
                double n2 = Double.parseDouble(tf2.getText().trim());
                String cmd = e.getActionCommand();
                switch (cmd) {
                    case "+": tfResult.setText(String.valueOf(n1 + n2)); break;
                    case "-": tfResult.setText(String.valueOf(n1 - n2)); break;
                    case "*": tfResult.setText(String.valueOf(n1 * n2)); break;
                    case "/":
                        if (n2 == 0) {
                            tfResult.setText("Error: Division by zero!");
                        } else {
                            tfResult.setText(String.valueOf(n1 / n2));
                        }
                        break;
                }
            } catch (NumberFormatException ex) {
                tfResult.setText("Invalid numeric input!");
            }
        };

        btnAdd.addActionListener(calcListener);
        btnSub.addActionListener(calcListener);
        btnMul.addActionListener(calcListener);
        btnDiv.addActionListener(calcListener);

        f.add(new Label("First Number:")); f.add(tf1);
        f.add(new Label("Second Number:")); f.add(tf2);
        f.add(new Label("Operations:")); f.add(btnPanel);
        f.add(new Label("Result:")); f.add(tfResult);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { f.dispose(); }
        });
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q3. Student Login Form — Swing
    // =========================================================================
    static void launchQ3() {
        JFrame f = new JFrame("Q3 - Student Login Form (Swing)");
        f.setSize(380, 210);
        f.setLayout(new GridLayout(3, 2, 10, 10));
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField tfUser = new JTextField();
        JPasswordField pfPass = new JPasswordField();
        JButton btnLogin = new JButton("Login");
        JButton btnReset = new JButton("Reset");

        // Predefined credentials: admin / java123
        btnLogin.addActionListener(e -> {
            String user = tfUser.getText().trim();
            String pass = new String(pfPass.getPassword());
            if (user.equals("admin") && pass.equals("java123")) {
                JOptionPane.showMessageDialog(f, "Login Successful! Welcome, " + user + ".", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(f, "Invalid Username or Password!\n(Hint: admin / java123)", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnReset.addActionListener(e -> {
            tfUser.setText("");
            pfPass.setText("");
        });

        f.add(new JLabel("Username:")); f.add(tfUser);
        f.add(new JLabel("Password:")); f.add(pfPass);
        f.add(btnLogin); f.add(btnReset);

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q4. Student Marksheet GUI — Swing
    // =========================================================================
    static void launchQ4() {
        JFrame f = new JFrame("Q4 - Student Marksheet GUI (Swing)");
        f.setSize(420, 380);
        f.setLayout(new GridLayout(8, 2, 8, 8));
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField tfEng = new JTextField();
        JTextField tfMath = new JTextField();
        JTextField tfJava = new JTextField();
        JTextField tfDbms = new JTextField();
        JTextField tfCn = new JTextField();

        JButton btnCalc = new JButton("Calculate Result");
        JLabel lblOutput = new JLabel("Enter marks (0-100) and click Calculate");

        btnCalc.addActionListener(e -> {
            try {
                double m1 = Double.parseDouble(tfEng.getText().trim());
                double m2 = Double.parseDouble(tfMath.getText().trim());
                double m3 = Double.parseDouble(tfJava.getText().trim());
                double m4 = Double.parseDouble(tfDbms.getText().trim());
                double m5 = Double.parseDouble(tfCn.getText().trim());

                if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100 || m4 < 0 || m4 > 100 || m5 < 0 || m5 > 100) {
                    JOptionPane.showMessageDialog(f, "Marks must be between 0 and 100!", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                double total = m1 + m2 + m3 + m4 + m5;
                double pct = total / 5.0;
                boolean passedAll = (m1 >= 40 && m2 >= 40 && m3 >= 40 && m4 >= 40 && m5 >= 40);
                String status = passedAll ? "PASS" : "FAIL";
                String grade;
                if (!passedAll) grade = "F";
                else if (pct >= 90) grade = "A+";
                else if (pct >= 80) grade = "A";
                else if (pct >= 70) grade = "B";
                else if (pct >= 60) grade = "C";
                else grade = "D";

                lblOutput.setText(String.format("Total: %.1f/500 | %.2f%% | Grade: %s | %s", total, pct, grade, status));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Please enter valid numeric marks!", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        f.add(new JLabel("English:")); f.add(tfEng);
        f.add(new JLabel("Mathematics:")); f.add(tfMath);
        f.add(new JLabel("Java:")); f.add(tfJava);
        f.add(new JLabel("DBMS:")); f.add(tfDbms);
        f.add(new JLabel("Computer Networks:")); f.add(tfCn);
        f.add(btnCalc); f.add(new JLabel(""));
        f.add(new JLabel("Result:")); f.add(lblOutput);

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q5. Course Selection Form — Swing
    // =========================================================================
    static void launchQ5() {
        JFrame f = new JFrame("Q5 - Course Selection Form (Swing)");
        f.setSize(460, 340);
        f.setLayout(new GridLayout(5, 2, 10, 10));
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField tfName = new JTextField();
        JComboBox<String> cbCourse = new JComboBox<>(new String[]{"B.Tech CSE", "BCA", "MCA", "B.Sc IT"});

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JRadioButton rbMale = new JRadioButton("Male", true);
        JRadioButton rbFemale = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);

        JPanel subPanel = new JPanel(new GridLayout(2, 2));
        JCheckBox chkJava = new JCheckBox("Java");
        JCheckBox chkPython = new JCheckBox("Python");
        JCheckBox chkDbms = new JCheckBox("DBMS");
        JCheckBox chkWeb = new JCheckBox("Web Tech");
        subPanel.add(chkJava);
        subPanel.add(chkPython);
        subPanel.add(chkDbms);
        subPanel.add(chkWeb);

        JButton btnSubmit = new JButton("Submit");
        JButton btnReset = new JButton("Reset");

        btnSubmit.addActionListener(e -> {
            String gender = rbMale.isSelected() ? "Male" : "Female";
            ArrayList<String> subs = new ArrayList<>();
            if (chkJava.isSelected()) subs.add("Java");
            if (chkPython.isSelected()) subs.add("Python");
            if (chkDbms.isSelected()) subs.add("DBMS");
            if (chkWeb.isSelected()) subs.add("Web Tech");

            String msg = "Student Name: " + tfName.getText() +
                         "\nCourse: " + cbCourse.getSelectedItem() +
                         "\nGender: " + gender +
                         "\nSubjects: " + (subs.isEmpty() ? "None" : String.join(", ", subs));
            JOptionPane.showMessageDialog(f, msg, "Course Selection Details", JOptionPane.INFORMATION_MESSAGE);
        });

        btnReset.addActionListener(e -> {
            tfName.setText("");
            cbCourse.setSelectedIndex(0);
            rbMale.setSelected(true);
            chkJava.setSelected(false);
            chkPython.setSelected(false);
            chkDbms.setSelected(false);
            chkWeb.setSelected(false);
        });

        f.add(new JLabel("Student Name:")); f.add(tfName);
        f.add(new JLabel("Course:")); f.add(cbCourse);
        f.add(new JLabel("Gender:")); f.add(genderPanel);
        f.add(new JLabel("Subjects:")); f.add(subPanel);
        f.add(btnSubmit); f.add(btnReset);

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q6. Employee Registration Form — AWT
    // =========================================================================
    static void launchQ6() {
        Frame f = new Frame("Q6 - Employee Registration Form (AWT)");
        f.setSize(480, 480);
        f.setLayout(new GridLayout(8, 2, 8, 8));

        TextField tfId = new TextField();
        TextField tfName = new TextField();
        Choice chDept = new Choice();
        chDept.add("IT");
        chDept.add("HR");
        chDept.add("Finance");
        chDept.add("Operations");

        TextField tfDesig = new TextField();
        TextField tfSalary = new TextField();

        Panel genderPanel = new Panel(new FlowLayout(FlowLayout.LEFT));
        CheckboxGroup cbg = new CheckboxGroup();
        Checkbox cbM = new Checkbox("Male", cbg, true);
        Checkbox cbF = new Checkbox("Female", cbg, false);
        genderPanel.add(cbM);
        genderPanel.add(cbF);

        Button btnSubmit = new Button("Submit");
        Button btnClear = new Button("Clear");
        TextArea taDisplay = new TextArea(4, 30);
        taDisplay.setEditable(false);

        btnSubmit.addActionListener(e -> {
            String gender = (cbg.getSelectedCheckbox() != null) ? cbg.getSelectedCheckbox().getLabel() : "";
            taDisplay.setText(
                "Emp ID: " + tfId.getText() + " | Name: " + tfName.getText() + "\n" +
                "Department: " + chDept.getSelectedItem() + " | Designation: " + tfDesig.getText() + "\n" +
                "Salary: " + tfSalary.getText() + " | Gender: " + gender
            );
        });

        btnClear.addActionListener(e -> {
            tfId.setText("");
            tfName.setText("");
            chDept.select(0);
            tfDesig.setText("");
            tfSalary.setText("");
            cbg.setSelectedCheckbox(cbM);
            taDisplay.setText("");
        });

        f.add(new Label("Employee ID:")); f.add(tfId);
        f.add(new Label("Name:")); f.add(tfName);
        f.add(new Label("Department:")); f.add(chDept);
        f.add(new Label("Designation:")); f.add(tfDesig);
        f.add(new Label("Salary:")); f.add(tfSalary);
        f.add(new Label("Gender:")); f.add(genderPanel);
        f.add(btnSubmit); f.add(btnClear);
        f.add(new Label("Registered Details:")); f.add(taDisplay);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { f.dispose(); }
        });
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q7. Temperature Converter — Swing
    // =========================================================================
    static void launchQ7() {
        JFrame f = new JFrame("Q7 - Temperature Converter (Swing)");
        f.setSize(430, 240);
        f.setLayout(new GridLayout(4, 2, 10, 10));
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField tfTemp = new JTextField();
        JRadioButton rbCtoF = new JRadioButton("Celsius to Fahrenheit", true);
        JRadioButton rbFtoC = new JRadioButton("Fahrenheit to Celsius");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbCtoF);
        bg.add(rbFtoC);

        JPanel radioPanel = new JPanel(new GridLayout(2, 1));
        radioPanel.add(rbCtoF);
        radioPanel.add(rbFtoC);

        JButton btnConvert = new JButton("Convert");
        JButton btnClear = new JButton("Clear");
        JLabel lblResult = new JLabel("Result will appear here");

        btnConvert.addActionListener(e -> {
            try {
                double val = Double.parseDouble(tfTemp.getText().trim());
                if (rbCtoF.isSelected()) {
                    double res = (val * 9.0 / 5.0) + 32;
                    lblResult.setText(String.format("%.2f °C = %.2f °F", val, res));
                } else {
                    double res = (val - 32) * 5.0 / 9.0;
                    lblResult.setText(String.format("%.2f °F = %.2f °C", val, res));
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Invalid temperature! Please enter a numeric value.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnClear.addActionListener(e -> {
            tfTemp.setText("");
            lblResult.setText("Result will appear here");
        });

        f.add(new JLabel("Enter Temperature:")); f.add(tfTemp);
        f.add(new JLabel("Conversion Type:")); f.add(radioPanel);
        f.add(btnConvert); f.add(btnClear);
        f.add(new JLabel("Output:")); f.add(lblResult);

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q8. Simple Notepad — Swing
    // =========================================================================
    static void launchQ8() {
        JFrame f = new JFrame("Q8 - Simple Notepad (Swing)");
        f.setSize(600, 450);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextArea textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        f.add(new JScrollPane(textArea), BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemOpen = new JMenuItem("Open");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemExit = new JMenuItem("Exit");

        itemNew.addActionListener(e -> textArea.setText(""));

        itemOpen.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(f) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    textArea.read(br, null);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(f, "Error opening file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        itemSave.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(f) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                    textArea.write(bw);
                    JOptionPane.showMessageDialog(f, "File saved successfully!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(f, "Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        itemExit.addActionListener(e -> f.dispose());

        fileMenu.add(itemNew);
        fileMenu.add(itemOpen);
        fileMenu.add(itemSave);
        fileMenu.addSeparator();
        fileMenu.add(itemExit);
        menuBar.add(fileMenu);

        f.setJMenuBar(menuBar);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q9. Student Feedback Form — Swing
    // =========================================================================
    static void launchQ9() {
        JFrame f = new JFrame("Q9 - Student Feedback Form (Swing)");
        f.setSize(520, 460);
        f.setLayout(new GridLayout(7, 2, 8, 8));
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField tfName = new JTextField();
        JTextField tfRoll = new JTextField();
        JTextField tfCourse = new JTextField();

        JPanel ratingPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String[] ratings = {"Excellent", "Very Good", "Good", "Average", "Poor"};
        ButtonGroup bgRating = new ButtonGroup();
        JRadioButton[] rbRatings = new JRadioButton[ratings.length];
        for (int i = 0; i < ratings.length; i++) {
            rbRatings[i] = new JRadioButton(ratings[i], i == 0);
            bgRating.add(rbRatings[i]);
            ratingPanel.add(rbRatings[i]);
        }

        JPanel aspectPanel = new JPanel(new GridLayout(2, 2));
        JCheckBox cbTeach = new JCheckBox("Teaching");
        JCheckBox cbLab = new JCheckBox("Laboratory");
        JCheckBox cbMat = new JCheckBox("Course Material");
        JCheckBox cbAssign = new JCheckBox("Assignments");
        aspectPanel.add(cbTeach);
        aspectPanel.add(cbLab);
        aspectPanel.add(cbMat);
        aspectPanel.add(cbAssign);

        JTextArea taComments = new JTextArea(3, 20);
        JButton btnSubmit = new JButton("Submit");
        JButton btnReset = new JButton("Reset");

        btnSubmit.addActionListener(e -> {
            String selectedRating = "";
            for (JRadioButton rb : rbRatings) {
                if (rb.isSelected()) selectedRating = rb.getText();
            }
            ArrayList<String> liked = new ArrayList<>();
            if (cbTeach.isSelected()) liked.add("Teaching");
            if (cbLab.isSelected()) liked.add("Laboratory");
            if (cbMat.isSelected()) liked.add("Course Material");
            if (cbAssign.isSelected()) liked.add("Assignments");

            String summary = "Student: " + tfName.getText() + " (Roll: " + tfRoll.getText() + ")\n" +
                             "Course: " + tfCourse.getText() + "\n" +
                             "Overall Rating: " + selectedRating + "\n" +
                             "Appreciated Areas: " + (liked.isEmpty() ? "None" : String.join(", ", liked)) + "\n" +
                             "Comments: " + taComments.getText();
            JOptionPane.showMessageDialog(f, summary, "Feedback Submitted", JOptionPane.INFORMATION_MESSAGE);
        });

        btnReset.addActionListener(e -> {
            tfName.setText("");
            tfRoll.setText("");
            tfCourse.setText("");
            rbRatings[0].setSelected(true);
            cbTeach.setSelected(false);
            cbLab.setSelected(false);
            cbMat.setSelected(false);
            cbAssign.setSelected(false);
            taComments.setText("");
        });

        f.add(new JLabel("Student Name:")); f.add(tfName);
        f.add(new JLabel("Roll Number:")); f.add(tfRoll);
        f.add(new JLabel("Course:")); f.add(tfCourse);
        f.add(new JLabel("Rating:")); f.add(ratingPanel);
        f.add(new JLabel("Feedback Areas:")); f.add(aspectPanel);
        f.add(new JLabel("Comments:")); f.add(new JScrollPane(taComments));
        f.add(btnSubmit); f.add(btnReset);

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // =========================================================================
    // Q10. Mini Banking GUI Application — Swing
    // =========================================================================
    static void launchQ10() {
        JFrame f = new JFrame("Q10 - Mini Banking GUI Application (Swing)");
        f.setSize(450, 320);
        f.setLayout(new GridLayout(6, 2, 10, 10));
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JTextField tfAccNo = new JTextField("ACC1001");
        JTextField tfCustName = new JTextField("Aarav Sharma");
        JTextField tfBalance = new JTextField("5000.00");
        tfBalance.setEditable(false);
        JTextField tfAmount = new JTextField();

        JButton btnDeposit = new JButton("Deposit");
        JButton btnWithdraw = new JButton("Withdraw");
        JButton btnCheck = new JButton("Check Balance");
        JButton btnClear = new JButton("Clear");

        btnDeposit.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(tfAmount.getText().trim());
                if (amt <= 0) {
                    JOptionPane.showMessageDialog(f, "Deposit amount must be greater than zero!", "Invalid Amount", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                double bal = Double.parseDouble(tfBalance.getText());
                bal += amt;
                tfBalance.setText(String.format("%.2f", bal));
                JOptionPane.showMessageDialog(f, "Deposited Rs." + amt + "\nNew Balance: Rs." + String.format("%.2f", bal), "Deposit Successful", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Please enter a valid numeric amount!", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnWithdraw.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(tfAmount.getText().trim());
                double bal = Double.parseDouble(tfBalance.getText());
                if (amt <= 0) {
                    JOptionPane.showMessageDialog(f, "Withdrawal amount must be greater than zero!", "Invalid Amount", JOptionPane.WARNING_MESSAGE);
                } else if (amt > bal) {
                    JOptionPane.showMessageDialog(f, "Insufficient Balance! Available: Rs." + String.format("%.2f", bal), "Transaction Failed", JOptionPane.ERROR_MESSAGE);
                } else {
                    bal -= amt;
                    tfBalance.setText(String.format("%.2f", bal));
                    JOptionPane.showMessageDialog(f, "Withdrawn Rs." + amt + "\nRemaining Balance: Rs." + String.format("%.2f", bal), "Withdrawal Successful", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Please enter a valid numeric amount!", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnCheck.addActionListener(e -> {
            JOptionPane.showMessageDialog(f,
                "Account No: " + tfAccNo.getText() +
                "\nCustomer: " + tfCustName.getText() +
                "\nCurrent Balance: Rs." + tfBalance.getText(),
                "Balance Inquiry", JOptionPane.INFORMATION_MESSAGE);
        });

        btnClear.addActionListener(e -> {
            tfAccNo.setText("");
            tfCustName.setText("");
            tfAmount.setText("");
        });

        f.add(new JLabel("Account Number:")); f.add(tfAccNo);
        f.add(new JLabel("Customer Name:")); f.add(tfCustName);
        f.add(new JLabel("Current Balance (Rs.):")); f.add(tfBalance);
        f.add(new JLabel("Transaction Amount:")); f.add(tfAmount);
        f.add(btnDeposit); f.add(btnWithdraw);
        f.add(btnCheck); f.add(btnClear);

        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
