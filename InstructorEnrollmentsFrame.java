package student_management_system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.*;


public class InstructorEnrollmentsFrame extends JFrame {
    private DefaultTableModel model;
    private JTable table;
    private boolean allowGradeEdit;
    private String instructorId;

    public InstructorEnrollmentsFrame(String instructorUsername, String instructorId, boolean allowGradeEdit) {
        this.allowGradeEdit = allowGradeEdit;
        this.instructorId = instructorId;
        setTitle(allowGradeEdit ? "Assign/Update Grades" : "Enrolled Students");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel heading = new JLabel((allowGradeEdit ? "Assign/Update Grades for " : "Students enrolled for ") + instructorUsername);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(heading, BorderLayout.NORTH);

        String[] columns = {"Student ID", "Student Name", "Course Code", "Course Title", "Semester", "Grade"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                
                return allowGradeEdit && column == 5;
            }
        };
        table = new JTable(model);
        loadEnrollments();
        add(new JScrollPane(table), BorderLayout.CENTER);

        if (allowGradeEdit) {
            JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            JLabel gradeLabel = new JLabel("Enter Grade (e.g., A, B, C, D, F):");
            JTextField gradeField = new JTextField(5);
            JButton updateButton = new JButton("Update Grade");
            bottomPanel.add(gradeLabel);
            bottomPanel.add(gradeField);
            bottomPanel.add(updateButton);
            add(bottomPanel, BorderLayout.SOUTH);

            updateButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updateGrade(gradeField.getText().trim());
                }
            });
        }
        setVisible(true);
    }

    
    private void loadEnrollments() {
        model.setRowCount(0);
        
        Map<String, String> instructorCourses = new HashMap<>();
        File courseFile = new File("courses.txt");
        if (courseFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(courseFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 4) {
                        String code = parts[0].trim();
                        String title = parts[1].trim();
                        String instructor = parts[3].trim();
                        if (this.instructorId != null && this.instructorId.equals(instructor)) {
                            instructorCourses.put(code, title);
                        }
                    }
                }
            } catch (IOException e) {
            }
        }
        if (instructorCourses.isEmpty()) {
            return;
        }
        
        Map<String, String> studentNames = new HashMap<>();
        File studentFile = new File("students.txt");
        if (studentFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(studentFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        String id = parts[0].trim();
                        String name = parts[1].trim();
                        studentNames.put(id, name);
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
                        String studentId = parts[0].trim();
                        String courseCode = parts[1].trim();
                        String semester = parts[2].trim();
                        String grade = parts[3].trim();
                        if (instructorCourses.containsKey(courseCode)) {
                            String studentName = studentNames.getOrDefault(studentId, "Unknown");
                            String courseTitle = instructorCourses.get(courseCode);
                            model.addRow(new Object[]{studentId, studentName, courseCode, courseTitle, semester, grade});
                        }
                    }
                }
            } catch (IOException e) {
            }
        }
    }

    
    private void updateGrade(String grade) {
        if (grade.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a grade.");
            return;
        }
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a row to update.");
            return;
        }
        String studentId = (String) model.getValueAt(selectedRow, 0);
        String courseCode = (String) model.getValueAt(selectedRow, 2);
        String semester = (String) model.getValueAt(selectedRow, 4);
        
        java.util.List<String[]> records = new ArrayList<>();
        File enrollFile = new File("enrollments.txt");
        if (enrollFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(enrollFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",", -1);
                    if (parts.length >= 4) {
                        String sId = parts[0].trim();
                        String cCode = parts[1].trim();
                        String sem = parts[2].trim();
                        String grd = parts[3].trim();
                        if (sId.equals(studentId) && cCode.equals(courseCode) && sem.equals(semester)) {
                            grd = grade;
                        }
                        records.add(new String[]{sId, cCode, sem, grd});
                    }
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error reading enrollments");
                return;
            }
        }
        
        try (PrintWriter pw = new PrintWriter(new FileWriter("enrollments.txt"))) {
            for (String[] r : records) {
                pw.println(String.join(",", r));
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing enrollments");
            return;
        }
        
        model.setValueAt(grade, selectedRow, 5);
        JOptionPane.showMessageDialog(this, "Grade updated.");
    }
}