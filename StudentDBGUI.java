import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class StudentDBGUI {

    static Connection con;

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "1234"   // 🔴 your mysql password
            );
        } catch (Exception e) {
            System.out.println(e);
        }

        JFrame login = new JFrame("Login");
        login.setSize(300, 200);
        login.setLayout(null);

        JTextField user = new JTextField();
        user.setBounds(100, 20, 150, 25);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(100, 60, 150, 25);

        JButton btn = new JButton("Login");
        btn.setBounds(100, 100, 80, 25);

        login.add(new JLabel("Username")).setBounds(20, 20, 80, 25);
        login.add(user);
        login.add(new JLabel("Password")).setBounds(20, 60, 80, 25);
        login.add(pass);
        login.add(btn);

        login.setVisible(true);

        btn.addActionListener(e -> {
            try {
                String u = user.getText();
                String p = new String(pass.getPassword());

                String q = "SELECT * FROM students WHERE username=? AND password=?";
                PreparedStatement ps = con.prepareStatement(q);
                ps.setString(1, u);
                ps.setString(2, p);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    login.dispose();

                    String name = rs.getString("name");
                    String course = rs.getString("course");
                    int marks = rs.getInt("marks");
                    int attended = rs.getInt("attended");
                    int total = rs.getInt("total");

                    showDashboard(name, course, marks, attended, total);

                } else {
                    JOptionPane.showMessageDialog(login, "Invalid Login");
                }

            } catch (Exception ex) {
                System.out.println(ex);
            }
        });
    }

    public static void showDashboard(String name, String course, int marks, int attended, int total) {

        JFrame frame = new JFrame("Dashboard");
        frame.setSize(400, 400);
        frame.setLayout(null);

        JLabel welcome = new JLabel("Welcome " + name);
        welcome.setBounds(120, 10, 200, 30);

        JButton att = new JButton("Attendance");
        JButton mk = new JButton("Marks");
        JButton cr = new JButton("Course");
        JButton tt = new JButton("Timetable");

        att.setBounds(120, 50, 150, 30);
        mk.setBounds(120, 100, 150, 30);
        cr.setBounds(120, 150, 150, 30);
        tt.setBounds(120, 200, 150, 30);

        frame.add(welcome);
        frame.add(att);
        frame.add(mk);
        frame.add(cr);
        frame.add(tt);

        frame.setVisible(true);

        att.addActionListener(e -> {
            double percent = (attended * 100.0) / total;
            JOptionPane.showMessageDialog(frame, "Attendance: " + percent + "%");
        });

        mk.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Marks: " + marks);
        });

        cr.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Course: " + course);
        });

        tt.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                    "Mon: Java\nTue: DBMS\nWed: DSA\nThu: OS\nFri: CN");
        });
    }
}