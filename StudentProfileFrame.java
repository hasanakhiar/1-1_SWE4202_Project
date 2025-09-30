package student_management_system;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class StudentProfileFrame extends JFrame {
    public StudentProfileFrame(String studentId) {
        setTitle("Student Profile");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel idLabel = new JLabel("ID: ");
        JLabel nameLabel = new JLabel("Name: ");
        JLabel deptLabel = new JLabel("Department: ");
        JLabel idValue = new JLabel();
        JLabel nameValue = new JLabel();
        JLabel deptValue = new JLabel();

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(idLabel, gbc);
        gbc.gridx = 1;
        add(idValue, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(nameLabel, gbc);
        gbc.gridx = 1;
        add(nameValue, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(deptLabel, gbc);
        gbc.gridx = 1;
        add(deptValue, gbc);

        boolean found = false;
        File studentFile = new File("students.txt");
        if (studentFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(studentFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        String id = parts[0].trim();
                        if (id.equals(studentId)) {
                            found = true;
                            idValue.setText(id);
                            nameValue.setText(parts[1].trim());
                            deptValue.setText(parts[2].trim());
                            break;
                        }
                    }
                }
            } catch (IOException e) {
                
            }
        }
        if (!found) {
            idValue.setText(studentId);
            nameValue.setText("Not found");
            deptValue.setText("Not found");
        }
        setVisible(true);
    }
}