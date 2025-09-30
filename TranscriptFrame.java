package student_management_system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;


public class TranscriptFrame extends JFrame {
    public TranscriptFrame(String studentId) {
        setTitle("Transcript");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("Transcript for Student ID: " + studentId);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(heading, BorderLayout.NORTH);

        String[] columns = {"Semester", "Total Credits", "GPA"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        Map<String, java.util.List<String[]>> semesterCourses = new HashMap<>();
        
        Map<String, Integer> courseCredits = new HashMap<>();
        
        File courseFile = new File("courses.txt");
        if (courseFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(courseFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        String code = parts[0].trim();
                        try {
                            int credits = Integer.parseInt(parts[2].trim());
                            courseCredits.put(code, credits);
                        } catch (NumberFormatException ignored) {
                        }
                    }
                }
            } catch (IOException e) {
                
            }
        }
        
        File enrollFile = new File("enrollments.txt");
        if (enrollFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(enrollFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",", -1);
                    if (parts.length >= 4) {
                        String sId = parts[0].trim();
                        if (sId.equals(studentId)) {
                            String courseCode = parts[1].trim();
                            String semester = parts[2].trim();
                            String grade = parts[3].trim();
                            semesterCourses.computeIfAbsent(semester, k -> new ArrayList<>())
                                    .add(new String[]{courseCode, grade});
                        }
                    }
                }
            } catch (IOException e) {
                
            }
        }
        double totalQualityPoints = 0;
        int totalCredits = 0;
        for (String semester : semesterCourses.keySet()) {
            java.util.List<String[]> courses = semesterCourses.get(semester);
            int semCredits = 0;
            double semQualityPoints = 0;
            for (String[] pair : courses) {
                String code = pair[0];
                String grade = pair[1];
                int credits = courseCredits.getOrDefault(code, 0);
                semCredits += credits;
                double gradePoint = mapGradeToPoint(grade);
                semQualityPoints += gradePoint * credits;
            }
            double gpa = semCredits > 0 ? semQualityPoints / semCredits : 0;
            model.addRow(new Object[]{semester, semCredits, String.format("%.2f", gpa)});
            totalCredits += semCredits;
            totalQualityPoints += semQualityPoints;
        }
        
        double cgpa = totalCredits > 0 ? totalQualityPoints / totalCredits : 0;
        JLabel cgpaLabel = new JLabel("Cumulative CGPA: " + String.format("%.2f", cgpa));
        cgpaLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(cgpaLabel, BorderLayout.SOUTH);
        setVisible(true);
    }

    
    private static double mapGradeToPoint(String grade) {
        if (grade == null) return 0;
        grade = grade.trim().toUpperCase();
        switch (grade) {
            case "A":
                return 4.0;
            case "B":
                return 3.0;
            case "C":
                return 2.0;
            case "D":
                return 1.0;
            case "F":
            default:
                return 0.0;
        }
    }
}