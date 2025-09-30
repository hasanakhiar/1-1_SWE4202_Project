package student_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
import java.io.PrintWriter;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel messageLabel;

    public LoginFrame() {
        setTitle("Student Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel usernameLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(usernameLabel, gbc);
        usernameField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 0;
        panel.add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(passwordLabel, gbc);
        passwordField = new JPasswordField();
        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(passwordField, gbc);

        JButton loginButton = new JButton("Login");
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(loginButton, gbc);

        messageLabel = new JLabel(" ");
        messageLabel.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(messageLabel, gbc);

        add(panel);
        setVisible(true);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter username and password.");
            return;
        }
        File loginFile = new File("login.txt");
        if (!loginFile.exists()) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(loginFile))) {
                // Save the very first entered credentials as admin
                pw.println(username + "," + password + ",admin,0");
            } catch (IOException ex) {
                messageLabel.setText("Unable to create login.txt");
                return;
            }
            try {
                new File("students.txt").createNewFile();
                new File("instructors.txt").createNewFile();
                new File("courses.txt").createNewFile();
                new File("enrollments.txt").createNewFile();
            } catch (IOException ignored) {
            }
            JOptionPane.showMessageDialog(this, "System initialised. Admin account created.");
        }
        try (BufferedReader br = new BufferedReader(new FileReader(loginFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String fileUsername = parts[0].trim();
                    String filePassword = parts[1].trim();
                    String role = parts[2].trim().toLowerCase();
                    String userId = parts.length >= 4 ? parts[3].trim() : null;
                    if (username.equals(fileUsername) && password.equals(filePassword)) {
                        messageLabel.setText("Login successful!");
                        dispose();
                        switch (role) {
                            case "admin":
                                new AdminDashboard(username);
                                return;
                            case "instructor":
                                new InstructorDashboard(username, userId);
                                return;
                            case "student":
                                new StudentDashboard(username, userId);
                                return;
                            default:
                                JOptionPane.showMessageDialog(this, "Unknown role: " + role);
                                return;
                        }
                    }
                }
            }
            messageLabel.setText("Invalid username or password.");
        } catch (IOException ex) {
            messageLabel.setText("Error reading login.txt");
        }
    }
}
