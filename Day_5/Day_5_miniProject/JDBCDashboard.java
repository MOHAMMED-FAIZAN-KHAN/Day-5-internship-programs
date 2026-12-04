package Day_5.Day_5_miniProject;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class JDBCDashboard extends JFrame {

    private final JTextArea output = new JTextArea(22, 72);

    public JDBCDashboard() {
        super("JDBC Programs Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 620);
        setLocationRelativeTo(null);

        output.setEditable(false);
        output.setFont(output.getFont().deriveFont(14f));

        JPanel buttons = new JPanel(new GridLayout(4, 2, 12, 12));
        buttons.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        addButton(buttons, "Test Connection", this::testConnection);
        addButton(buttons, "Insert Student", this::insertStudent);
        addButton(buttons, "Display Students", this::displayStudents);
        addButton(buttons, "Update Student", this::updateStudent);
        addButton(buttons, "Delete Student", this::deleteStudent);
        addButton(buttons, "Show Table Metadata", this::showMetadata);
        addButton(buttons, "Run Callable Procedure", this::runProcedure);
        addButton(buttons, "Open Mini Project", this::openMiniProject);

        add(buttons, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton clear = new JButton("Clear Output");
        clear.addActionListener(e -> output.setText(""));
        footer.add(clear);
        add(footer, BorderLayout.SOUTH);

        print("JDBC Dashboard ready.\nSelect a button to execute a database operation.");
    }

    private void addButton(JPanel panel, String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        panel.add(button);
    }

    private void print(String message) {
        output.append(message + "\n");
    }

    private void testConnection() {
        try (Connection con = DBConnection.getConnection()) {
            if (con.isValid(2)) {
                print("Database Connected Successfully!");
            } else {
                print("Connection failed: Unable to validate connection.");
            }
        } catch (SQLException e) {
            print("Connection failed: " + e.getMessage());
        }
    }

    private void insertStudent() {
        String name = JOptionPane.showInputDialog(this, "Student name:");
        if (name == null || name.trim().isEmpty()) return;
        String email = JOptionPane.showInputDialog(this, "Email:");
        if (email == null || email.trim().isEmpty()) return;
        String ageText = JOptionPane.showInputDialog(this, "Age:");
        String course = JOptionPane.showInputDialog(this, "Course:");
        String marksText = JOptionPane.showInputDialog(this, "Marks:");

        try {
            int age = Integer.parseInt(ageText);
            double marks = Double.parseDouble(marksText);
            String sql = "INSERT INTO students (name, email, age, course, marks) VALUES (?, ?, ?, ?, ?)";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name.trim());
                ps.setString(2, email.trim());
                ps.setInt(3, age);
                ps.setString(4, course == null ? "" : course.trim());
                ps.setDouble(5, marks);
                int rows = ps.executeUpdate();
                print("Record Inserted Successfully! Rows affected: " + rows);
            }
        } catch (NumberFormatException e) {
            print("Insert failed: Age and marks must be numbers.");
        } catch (SQLException e) {
            print("Insert failed: " + e.getMessage());
        }
    }

    private void displayStudents() {
        String sql = "SELECT id, name, email, age, course, marks FROM students";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            print("\n--- STUDENT RECORDS ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                print(rs.getInt("id") + " | " + rs.getString("name") + " | "
                    + rs.getString("email") + " | " + rs.getInt("age") + " | "
                    + rs.getString("course") + " | " + rs.getDouble("marks"));
            }
            if (!found) print("No student records found.");
        } catch (SQLException e) {
            print("Display failed: " + e.getMessage());
        }
    }

    private void updateStudent() {
        String idText = JOptionPane.showInputDialog(this, "Student ID to update:");
        String ageText = JOptionPane.showInputDialog(this, "New age:");
        if (idText == null || ageText == null) return;

        try {
            int id = Integer.parseInt(idText);
            int age = Integer.parseInt(ageText);
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(
                     "UPDATE students SET age = ? WHERE id = ?")) {
                ps.setInt(1, age);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                print(rows > 0
                    ? "Record Updated Successfully! ID: " + id
                    : "No student found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            print("Update failed: ID and age must be numbers.");
        } catch (SQLException e) {
            print("Update failed: " + e.getMessage());
        }
    }

    private void deleteStudent() {
        String idText = JOptionPane.showInputDialog(this, "Student ID to delete:");
        if (idText == null) return;

        try {
            int id = Integer.parseInt(idText);
            int confirm = JOptionPane.showConfirmDialog(this,
                "Delete student ID " + id + "?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                print("Deletion cancelled.");
                return;
            }

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM students WHERE id = ?")) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                print(rows > 0
                    ? "Record Deleted Successfully! ID: " + id
                    : "No student found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            print("Delete failed: ID must be a number.");
        } catch (SQLException e) {
            print("Delete failed: " + e.getMessage());
        }
    }

    private void showMetadata() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students WHERE 1 = 0")) {
            ResultSetMetaData md = rs.getMetaData();
            print("\n--- STUDENTS TABLE METADATA ---");
            for (int i = 1; i <= md.getColumnCount(); i++) {
                print(md.getColumnName(i) + " - " + md.getColumnTypeName(i));
            }
        } catch (SQLException e) {
            print("Metadata failed: " + e.getMessage());
        }
    }

    private void runProcedure() {
        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall("{CALL getStudent()}");
             ResultSet rs = cs.executeQuery()) {
            print("\n--- CALLABLE PROCEDURE: getStudent ---");
            while (rs.next()) {
                print(rs.getInt(1) + " " + rs.getString(2));
            }
        } catch (SQLException e) {
            print("Procedure failed: " + e.getMessage());
        }
    }

    private void openMiniProject() {
        String[] options = {"View Students", "Insert Student", "Update Age", "Delete Student", "Table Metadata"};
        int choice = JOptionPane.showOptionDialog(this,
            "Choose a mini-project operation",
            "Student Management Mini Project",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.PLAIN_MESSAGE,
            null,
            options,
            options[0]);

        switch (choice) {
            case 0 -> displayStudents();
            case 1 -> insertStudent();
            case 2 -> updateStudent();
            case 3 -> deleteStudent();
            case 4 -> showMetadata();
            default -> print("Mini-project selection cancelled.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JDBCDashboard().setVisible(true));
    }
}
