package student_management_system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class InstructorDashboard extends JFrame {
    private String instructorUsername;
    private String instructorId;

    public InstructorDashboard(String username, String instructorId) {
        this.instructorUsername = username;
        this.instructorId = instructorId;
        setTitle("Instructor Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel welcomeLabel = new JLabel("Logged in as Instructor: " + instructorUsername);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton viewCoursesButton = new JButton("View My Courses");
        JButton viewStudentsButton = new JButton("View Enrolled Students");
        JButton assignGradesButton = new JButton("Assign/Update Grades");
        JButton logoutButton = new JButton("Logout");

        buttonPanel.add(viewCoursesButton);
        buttonPanel.add(viewStudentsButton);
        buttonPanel.add(assignGradesButton);
        buttonPanel.add(logoutButton);
        add(buttonPanel, BorderLayout.CENTER);

        viewCoursesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new InstructorCoursesFrame(instructorUsername, instructorId);
            }
        });
        viewStudentsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new InstructorEnrollmentsFrame(instructorUsername, instructorId, false);
            }
        });
        assignGradesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new InstructorEnrollmentsFrame(instructorUsername, instructorId, true);
            }
        });
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginFrame();
            }
        });

        setVisible(true);
    }
}