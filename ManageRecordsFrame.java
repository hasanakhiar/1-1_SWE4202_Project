package student_management_system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ManageRecordsFrame extends JFrame {
    private JTabbedPane tabbedPane;

    public ManageRecordsFrame() {
        setTitle("Manage Records");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Students", createPanel("students.txt", new String[] { "ID", "Name", "Department" }));
        tabbedPane.addTab("Instructors", createPanel("instructors.txt", new String[] { "ID", "Name", "Department" }));
        tabbedPane.addTab("Courses",
                createPanel("courses.txt", new String[] { "Code", "Title", "Credits", "InstructorID" }));
        tabbedPane.addTab("Enrollments",
                createPanel("enrollments.txt", new String[] { "StudentID", "CourseCode", "Semester", "Grade" }));
        add(tabbedPane);
        setVisible(true);
    }

    private JPanel createPanel(String filename, String[] columnNames) {
        JPanel panel = new JPanel(new BorderLayout());
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);

        File file = new File(filename);
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",", -1);

                    String[] row = new String[columnNames.length];
                    for (int i = 0; i < columnNames.length; i++) {
                        if (i < parts.length) {
                            row[i] = parts[i].trim();
                        } else {
                            row[i] = "";
                        }
                    }
                    model.addRow(row);
                }
            } catch (IOException e) {
            }
        }
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        JButton deleteButton = new JButton("Delete Selected");
        panel.add(deleteButton, BorderLayout.SOUTH);

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] selectedRows = table.getSelectedRows();
                if (selectedRows.length == 0) {
                    JOptionPane.showMessageDialog(panel, "No row selected.");
                    return;
                }

                List<String[]> remaining = new ArrayList<>();
                for (int i = 0; i < model.getRowCount(); i++) {
                    boolean toRemove = false;
                    for (int sel : selectedRows) {
                        if (i == sel) {
                            toRemove = true;
                            break;
                        }
                    }
                    if (!toRemove) {
                        String[] row = new String[columnNames.length];
                        for (int j = 0; j < columnNames.length; j++) {
                            row[j] = (String) model.getValueAt(i, j);
                        }
                        remaining.add(row);
                    }
                }

                try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
                    for (String[] row : remaining) {
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < row.length; i++) {
                            sb.append(row[i]);
                            if (i != row.length - 1) {
                                sb.append(",");
                            }
                        }
                        pw.println(sb.toString());
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(panel, "Error writing file");
                    return;
                }

                for (int i = selectedRows.length - 1; i >= 0; i--) {
                    model.removeRow(selectedRows[i]);
                }
            }
        });
        return panel;
    }
}