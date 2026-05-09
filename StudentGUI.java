import javax.swing.*;
import java.awt.event.*;

public class StudentGUI {

    // Student Data
    static String name = "Aayush";
    static String course = "CSE";
    static int marks = 85;
    static int attended = 18;
    static int total = 20;

    public static void main(String[] args) {

        // LOGIN FRAME
        JFrame loginFrame = new JFrame("Login");
        loginFrame.setSize(300, 200);
        loginFrame.setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(20, 20, 80, 25);
        JTextField userField = new JTextField();
        userField.setBounds(100, 20, 150, 25);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(20, 60, 80, 25);
        JPasswordField passField = new JPasswordField();
        passField.setBounds(100, 60, 150, 25);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 100, 80, 25);

        loginFrame.add(userLabel);
        loginFrame.add(userField);
        loginFrame.add(passLabel);
        loginFrame.add(passField);
        loginFrame.add(loginBtn);

        loginFrame.setVisible(true);

        // LOGIN ACTION
        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String user = userField.getText();
                String pass = new String(passField.getPassword());

                if (user.equals("admin") && pass.equals("1234")) {
                    loginFrame.dispose();
                    showDashboard();
                } else {
                    JOptionPane.showMessageDialog(loginFrame, "Invalid Login");
                }
            }
        });
    }

    // DASHBOARD
    public static void showDashboard() {
        JFrame frame = new JFrame("Student Dashboard");
        frame.setSize(400, 400);
        frame.setLayout(null);

        JButton attBtn = new JButton("Attendance");
        JButton marksBtn = new JButton("Marks");
        JButton courseBtn = new JButton("Course");
        JButton timeBtn = new JButton("Timetable");

        attBtn.setBounds(120, 50, 150, 30);
        marksBtn.setBounds(120, 100, 150, 30);
        courseBtn.setBounds(120, 150, 150, 30);
        timeBtn.setBounds(120, 200, 150, 30);

        frame.add(attBtn);
        frame.add(marksBtn);
        frame.add(courseBtn);
        frame.add(timeBtn);

        frame.setVisible(true);

        // BUTTON ACTIONS
        attBtn.addActionListener(e -> {
            double percent = (attended * 100.0) / total;
            JOptionPane.showMessageDialog(frame, "Attendance: " + percent + "%");
        });

        marksBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Marks: " + marks);
        });

        courseBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Course: " + course);
        });

        timeBtn.addActionListener(e -> {
            String timetable =
                    "Monday: Java\n" +
                    "Tuesday: DBMS\n" +
                    "Wednesday: DSA\n" +
                    "Thursday: OS\n" +
                    "Friday: CN";
            JOptionPane.showMessageDialog(frame, timetable);
        });
    }
}