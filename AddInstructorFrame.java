package student_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class AddInstructorFrame extends JFrame {
    private JTextField idField;
    private JTextField nameField;
    private JTextField departmentField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel messageLabel;

    public AddInstructorFrame() {
        setTitle("Add Instructor");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel idLabel = new JLabel("Instructor ID:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(idLabel, gbc);
        idField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(idField, gbc);

        JLabel nameLabel = new JLabel("Name:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(nameLabel, gbc);
        nameField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(nameField, gbc);

        JLabel deptLabel = new JLabel("Department:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(deptLabel, gbc);
        departmentField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(departmentField, gbc);

        JLabel usernameLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(usernameLabel, gbc);
        usernameField = new JTextField();
        gbc.gridx = 1;
        gbc.gridy = 3;
        add(usernameField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 4;
        add(passwordLabel, gbc);
        passwordField = new JPasswordField();
        gbc.gridx = 1;
        gbc.gridy = 4;
        add(passwordField, gbc);

        JButton saveButton = new JButton("Save");
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        add(saveButton, gbc);

        messageLabel = new JLabel(" ");
        messageLabel.setForeground(Color.RED);
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        add(messageLabel, gbc);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveInstructor();
            }
        });
        setVisible(true);
    }

    private void saveInstructor() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String department = departmentField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        if (id.isEmpty() || name.isEmpty() || department.isEmpty() || username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("All fields are required.");
            return;
        }
        try {
            try (PrintWriter pw = new PrintWriter(new FileWriter("instructors.txt", true))) {
                pw.println(id + "," + name + "," + department);
            }
            try (PrintWriter pw = new PrintWriter(new FileWriter("login.txt", true))) {
                pw.println(username + "," + password + ",instructor," + id);
            }
            JOptionPane.showMessageDialog(this, "Instructor registered successfully.");
            dispose();
        } catch (IOException ex) {
            messageLabel.setText("Error saving instructor.");
        }
    }
}