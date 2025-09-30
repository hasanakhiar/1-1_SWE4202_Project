package student_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;


public class EnrollStudentFrame extends JFrame {
    private JComboBox<String> studentCombo;
    private JComboBox<String> courseCombo;
    private JTextField semesterField;
    private JLabel messageLabel;

    public EnrollStudentFrame() {
        setTitle("Enroll Student");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel studentLabel = new JLabel("Student:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(studentLabel, gbc);
        studentCombo = new JComboBox<>();
        populateStudents();
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(studentCombo, gbc);

        JLabel courseLabel = new JLabel("Course:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(courseLabel, gbc);
        courseCombo = new JComboBox<>();
        populateCourses();
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(courseCombo, gbc);

        JLabel semesterLabel = new JLabel("Semester:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(semesterLabel, gbc);
        semesterField = new JTextField();
        semesterField.setToolTipText("e.g., Fall2025 or Spring2024");
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(semesterField, gbc);

        JButton saveButton = new JButton("Enroll");
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        add(saveButton, gbc);

        messageLabel = new JLabel(" ");
        messageLabel.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        add(messageLabel, gbc);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                enrollStudent();
            }
        });
        setVisible(true);
    }

    
    private void populateStudents() {
        List<String> entries = new ArrayList<>();
        File studentFile = new File("students.txt");
        if (studentFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(studentFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        String id = parts[0].trim();
                        String name = parts[1].trim();
                        entries.add(id + " - " + name);
                    }
                }
            } catch (IOException e) {
            }
        }
        if (entries.isEmpty()) {
            entries.add("No students available");
        }
        studentCombo.setModel(new DefaultComboBoxModel<>(entries.toArray(new String[0])));
    }

    
    private void populateCourses() {
        List<String> entries = new ArrayList<>();
        File courseFile = new File("courses.txt");
        if (courseFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(courseFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 4) {
                        String code = parts[0].trim();
                        String title = parts[1].trim();
                        entries.add(code + " - " + title);
                    }
                }
            } catch (IOException e) {
            }
        }
        if (entries.isEmpty()) {
            entries.add("No courses available");
        }
        courseCombo.setModel(new DefaultComboBoxModel<>(entries.toArray(new String[0])));
    }

    
    private void enrollStudent() {
        String selectedStudent = (String) studentCombo.getSelectedItem();
        String selectedCourse = (String) courseCombo.getSelectedItem();
        String semester = semesterField.getText().trim();
        if (selectedStudent == null || selectedCourse == null || semester.isEmpty()) {
            messageLabel.setText("Please select student, course and enter semester.");
            return;
        }
        String studentId = selectedStudent.contains(" - ") ? selectedStudent.split(" - ")[0].trim() : "";
        String courseCode = selectedCourse.contains(" - ") ? selectedCourse.split(" - ")[0].trim() : "";
        
        if (studentId.isEmpty() || courseCode.isEmpty()) {
            messageLabel.setText("Invalid student or course selection.");
            return;
        }
        try {
            try (PrintWriter pw = new PrintWriter(new FileWriter("enrollments.txt", true))) {
                pw.println(studentId + "," + courseCode + "," + semester + ",");
            }
            JOptionPane.showMessageDialog(this, "Student enrolled successfully.");
            dispose();
        } catch (IOException ex) {
            messageLabel.setText("Error saving enrollment.");
        }
    }
}