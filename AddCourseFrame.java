package student_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.*;
import java.util.List;

public class AddCourseFrame extends JFrame {
    private JTextField codeField;
    private JTextField titleField;
    private JTextField creditsField;
    private JComboBox<String> instructorCombo;
    private JLabel messageLabel;

    public AddCourseFrame() {
        setTitle("Add Course");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel codeLabel = new JLabel("Course Code:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(codeLabel, gbc);
        codeField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(codeField, gbc);

        JLabel titleLabel = new JLabel("Title:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(titleLabel, gbc);
        titleField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(titleField, gbc);

        JLabel creditsLabel = new JLabel("Credits:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(creditsLabel, gbc);
        creditsField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(creditsField, gbc);

        JLabel instructorLabel = new JLabel("Instructor:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(instructorLabel, gbc);
        instructorCombo = new JComboBox<>();
        populateInstructorCombo();
        gbc.gridx = 1;
        gbc.gridy = 3;
        add(instructorCombo, gbc);

        JButton saveButton = new JButton("Save");
        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        add(saveButton, gbc);

        messageLabel = new JLabel(" ");
        messageLabel.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        add(messageLabel, gbc);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveCourse();
            }
        });
        setVisible(true);
    }

    private void populateInstructorCombo() {
        List<String> entries = new ArrayList<>();
        File instructorFile = new File("instructors.txt");
        if (instructorFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(instructorFile))) {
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
            entries.add("None Available");
        }
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(entries.toArray(new String[0]));
        instructorCombo.setModel(model);
    }

    private void saveCourse() {
        String code = codeField.getText().trim();
        String title = titleField.getText().trim();
        String creditsStr = creditsField.getText().trim();
        if (code.isEmpty() || title.isEmpty() || creditsStr.isEmpty()) {
            messageLabel.setText("Course code, title and credits are required.");
            return;
        }
        int credits;
        try {
            credits = Integer.parseInt(creditsStr);
            if (credits <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            messageLabel.setText("Credits must be a positive integer.");
            return;
        }
        String selectedInstructor = (String) instructorCombo.getSelectedItem();
        String instructorId = "";
        if (selectedInstructor != null && selectedInstructor.contains(" - ")) {
            instructorId = selectedInstructor.split(" - ")[0].trim();
        }
        try {
            try (PrintWriter pw = new PrintWriter(new FileWriter("courses.txt", true))) {
                pw.println(code + "," + title + "," + credits + "," + instructorId);
            }
            JOptionPane.showMessageDialog(this, "Course added successfully.");
            dispose();
        } catch (IOException ex) {
            messageLabel.setText("Error saving course.");
        }
    }
}