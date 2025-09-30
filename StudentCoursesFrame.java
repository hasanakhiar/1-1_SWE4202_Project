package student_management_system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class StudentCoursesFrame extends JFrame {
    public StudentCoursesFrame(String studentId) {
        setTitle("Enrolled Courses");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("Courses for student ID: " + studentId);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(heading, BorderLayout.NORTH);

        String[] columns = {"Course Code", "Title", "Credits", "Semester", "Grade"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        
        Map<String, String[]> courseMap = new HashMap<>();
        File courseFile = new File("courses.txt");
        if (courseFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(courseFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 4) {
                        String code = parts[0].trim();
                        String title = parts[1].trim();
                        String credits = parts[2].trim();
                        courseMap.put(code, new String[]{title, credits});
                    }
                }
            } catch (IOException e) {
                
            }
        }
        
        boolean found = false;
        File enrollFile = new File("enrollments.txt");
        if (enrollFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(enrollFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",", -1);
                    if (parts.length >= 4) {
                        String sId = parts[0].trim();
                        if (sId.equals(studentId)) {
                            found = true;
                            String courseCode = parts[1].trim();
                            String semester = parts[2].trim();
                            String grade = parts[3].trim();
                            String[] courseInfo = courseMap.getOrDefault(courseCode, new String[]{"Unknown", ""});
                            String title = courseInfo[0];
                            String credits = courseInfo[1];
                            model.addRow(new Object[]{courseCode, title, credits, semester, grade});
                        }
                    }
                }
            } catch (IOException e) {
                
            }
        }
        if (!found) {
            model.addRow(new Object[]{"No courses enrolled", "", "", "", ""});
        }
        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }
}