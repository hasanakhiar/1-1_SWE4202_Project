package student_management_system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class InstructorCoursesFrame extends JFrame {
    public InstructorCoursesFrame(String instructorUsername, String instructorId) {
        setTitle("My Courses");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel heading = new JLabel("Courses taught by " + instructorUsername);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(heading, BorderLayout.NORTH);

        String[] columns = {"Course Code", "Title", "Credits"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        File courseFile = new File("courses.txt");
        boolean found = false;
        if (courseFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(courseFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 4) {
                        String code = parts[0].trim();
                        String title = parts[1].trim();
                        String credits = parts[2].trim();
                        String instructor = parts[3].trim();
                        if (instructorId != null && instructorId.equals(instructor)) {
                            model.addRow(new Object[]{code, title, credits});
                            found = true;
                        }
                    }
                }
            } catch (IOException e) {
            }
        }
        if (!found) {
            model.addRow(new Object[]{"No courses found", "", ""});
        }
        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }
}