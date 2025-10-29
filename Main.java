import java.awt.*;
import java.sql.*;
import javax.swing.*;

// ================== MAIN LOGIN ==================
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}

// ================== LOGIN FRAME ==================
class LoginFrame extends JFrame {
    JTextField userField;
    JPasswordField passField;

    public LoginFrame() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(60, 50, 100, 25);
        add(userLbl);

        userField = new JTextField();
        userField.setBounds(150, 50, 180, 25);
        add(userField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(60, 90, 100, 25);
        add(passLbl);

        passField = new JPasswordField();
        passField.setBounds(150, 90, 180, 25);
        add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 140, 100, 30);
        add(loginBtn);

        loginBtn.addActionListener(e -> checkLogin());

        setVisible(true);
    }

    private void checkLogin() {
        String user = userField.getText().trim();
        String pass = new String(passField.getPassword());
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter all fields!");
            return;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM user WHERE username=? AND password=?")) {
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                dispose();
                new DetailsWindow();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}

// ================== DETAILS MENU ==================
class DetailsWindow extends JFrame {
    public DetailsWindow() {
        setTitle("Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLayout(new GridLayout(3, 1, 20, 20));
        setLocationRelativeTo(null);

        JButton studentBtn = new JButton("Student Details");
        JButton staffBtn = new JButton("Teaching Staff");
        JButton facultyBtn = new JButton("Non-Teaching Staff");

        studentBtn.addActionListener(e -> new StudentDetailsWindow());
        staffBtn.addActionListener(e -> new StaffTeachingWindow());
        facultyBtn.addActionListener(e -> new StaffNonTeachingWindow());

        add(studentBtn);
        add(staffBtn);
        add(facultyBtn);

        setVisible(true);
    }
}

// ================== STUDENT DETAILS ==================
class StudentDetailsWindow extends JFrame {
    JTextField[] f = new JTextField[12];
    JTextField searchField;

    public StudentDetailsWindow() {
        setTitle("Student Details");
        setSize(600, 600);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel searchLbl = new JLabel("Search Admin No:");
        searchLbl.setBounds(40, 20, 120, 25);
        add(searchLbl);

        searchField = new JTextField();
        searchField.setBounds(170, 20, 200, 25);
        add(searchField);

        searchField.addActionListener(e -> new StudentHelper(f).searchStudent(searchField.getText()));

        String[] labels = {
                "Admin No", "Name", "Age", "Gender", "DOB", "Department",
                "Year", "Semester", "Email", "Phone", "Address", "Blood Group"
        };

        for (int i = 0; i < 12; i++) {
            JLabel l = new JLabel(labels[i]);
            l.setBounds(40, 60 + i * 35, 100, 25);
            add(l);
            f[i] = new JTextField();
            f[i].setBounds(150, 60 + i * 35, 200, 25);
            add(f[i]);
        }

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(150, 500, 80, 30);
        add(addBtn);

        JButton delBtn = new JButton("Delete");
        delBtn.setBounds(250, 500, 80, 30);
        add(delBtn);

        addBtn.addActionListener(e -> new StudentHelper(f).addStudent());
        delBtn.addActionListener(e -> new StudentHelper(f).deleteStudent());

        setVisible(true);
    }
}

// ================== STAFF (TEACHING) ==================
class StaffTeachingWindow extends JFrame {
    JTextField[] f = new JTextField[6];
    JTextField searchField;

    public StaffTeachingWindow() {
        setTitle("Teaching Staff");
        setSize(500, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel searchLbl = new JLabel("Search ID:");
        searchLbl.setBounds(40, 20, 100, 25);
        add(searchLbl);

        searchField = new JTextField();
        searchField.setBounds(120, 20, 200, 25);
        add(searchField);
        searchField.addActionListener(e -> new StaffTeachingHelper(f).searchStaff(searchField.getText()));

        String[] labels = {"ID", "Name", "Age", "Gender", "Subject", "Qualification"};
        for (int i = 0; i < 6; i++) {
            JLabel l = new JLabel(labels[i]);
            l.setBounds(40, 60 + i * 35, 100, 25);
            add(l);
            f[i] = new JTextField();
            f[i].setBounds(150, 60 + i * 35, 200, 25);
            add(f[i]);
        }

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(150, 300, 80, 30);
        add(addBtn);
        JButton delBtn = new JButton("Delete");
        delBtn.setBounds(250, 300, 80, 30);
        add(delBtn);

        addBtn.addActionListener(e -> new StaffTeachingHelper(f).addStaff());
        delBtn.addActionListener(e -> new StaffTeachingHelper(f).deleteStaff());

        setVisible(true);
    }
}

// ================== STAFF (NON-TEACHING) ==================
class StaffNonTeachingWindow extends JFrame {
    JTextField[] f = new JTextField[6];
    JTextField searchField;

    public StaffNonTeachingWindow() {
        setTitle("Non-Teaching Staff");
        setSize(500, 500);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel searchLbl = new JLabel("Search ID:");
        searchLbl.setBounds(40, 20, 100, 25);
        add(searchLbl);

        searchField = new JTextField();
        searchField.setBounds(120, 20, 200, 25);
        add(searchField);
        searchField.addActionListener(e -> new StaffNonTeachingHelper(f).searchStaff(searchField.getText()));

        String[] labels = {"ID", "Name", "Age", "Gender", "Department", "Role"};
        for (int i = 0; i < 6; i++) {
            JLabel l = new JLabel(labels[i]);
            l.setBounds(40, 60 + i * 35, 100, 25);
            add(l);
            f[i] = new JTextField();
            f[i].setBounds(150, 60 + i * 35, 200, 25);
            add(f[i]);
        }

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(150, 300, 80, 30);
        add(addBtn);
        JButton delBtn = new JButton("Delete");
        delBtn.setBounds(250, 300, 80, 30);
        add(delBtn);

        addBtn.addActionListener(e -> new StaffNonTeachingHelper(f).addStaff());
        delBtn.addActionListener(e -> new StaffNonTeachingHelper(f).deleteStaff());

        setVisible(true);
    }
}

// ================== DB CONNECTION ==================
class DBConnection {
    static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/ashwath", "root", "Hoverz.7");
    }
}

// ================== STUDENT HELPER ==================
class StudentHelper {
    JTextField[] f;
    StudentHelper(JTextField[] f) { this.f = f; }

    void searchStudent(String adminNo) {
        if (adminNo.isEmpty()) return;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE admn_no=?")) {
            ps.setString(1, adminNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                for (int i = 0; i < 12; i++) f[i].setText(rs.getString(i + 1));
            } else JOptionPane.showMessageDialog(null, "No student found!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }

    void addStudent() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO student VALUES (?,?,?,?,?,?,?,?,?,?,?,?)")) {
            for (int i = 0; i < 12; i++) ps.setString(i + 1, f[i].getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Added!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }

    void deleteStudent() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE admn_no=?")) {
            ps.setString(1, f[0].getText());
            int r = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, r > 0 ? "Deleted!" : "Not found!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
}

// ================== TEACHING STAFF HELPER ==================
class StaffTeachingHelper {
    JTextField[] f;
    StaffTeachingHelper(JTextField[] f) { this.f = f; }

    void searchStaff(String id) {
        if (id.isEmpty()) return;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM staff_teaching WHERE id=?")) {
            ps.setInt(1, Integer.parseInt(id));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) for (int i = 0; i < 6; i++) f[i].setText(rs.getString(i + 1));
            else JOptionPane.showMessageDialog(null, "No record found!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }

    void addStaff() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO staff_teaching VALUES (?,?,?,?,?,?)")) {
            for (int i = 0; i < 6; i++) ps.setString(i + 1, f[i].getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Added!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }

    void deleteStaff() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM staff_teaching WHERE id=?")) {
            ps.setInt(1, Integer.parseInt(f[0].getText()));
            int r = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, r > 0 ? "Deleted!" : "Not found!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
}

// ================== NON-TEACHING STAFF HELPER ==================
class StaffNonTeachingHelper {
    JTextField[] f;
    StaffNonTeachingHelper(JTextField[] f) { this.f = f; }

    void searchStaff(String id) {
        if (id.isEmpty()) return;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM staff_non_teaching WHERE id=?")) {
            ps.setInt(1, Integer.parseInt(id));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) for (int i = 0; i < 6; i++) f[i].setText(rs.getString(i + 1));
            else JOptionPane.showMessageDialog(null, "No record found!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }

    void addStaff() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO staff_non_teaching VALUES (?,?,?,?,?,?)")) {
            for (int i = 0; i < 6; i++) ps.setString(i + 1, f[i].getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Added!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }

    void deleteStaff() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM staff_non_teaching WHERE id=?")) {
            ps.setInt(1, Integer.parseInt(f[0].getText()));
            int r = ps.executeUpdate();
            JOptionPane.showMessageDialog(null, r > 0 ? "Deleted!" : "Not found!");
        } catch (Exception e) { JOptionPane.showMessageDialog(null, e.getMessage()); }
    }
}
