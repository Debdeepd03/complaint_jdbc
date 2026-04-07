package com.example.ui;
import com.example.entity.Complaint;
import com.example.service.ComplaintService;
import com.example.service.impl.ComplaintServiceImpl;

import javax.swing.*;
import java.awt.*;
import java.util.List;

    public class ComplaintDashboard extends JFrame {

        private final ComplaintService service = new ComplaintServiceImpl();

        private JTextField idField, nameField, descField, statusField;
        private JTextArea displayArea;

        public ComplaintDashboard() {

            setTitle("Complaint Management System");
            setSize(700, 500);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new BorderLayout());

            // ===== FORM PANEL =====
            JPanel panel = new JPanel(new GridLayout(5, 2));

            panel.add(new JLabel("ID:"));
            idField = new JTextField();
            panel.add(idField);

            panel.add(new JLabel("Name:"));
            nameField = new JTextField();
            panel.add(nameField);

            panel.add(new JLabel("Description:"));
            descField = new JTextField();
            panel.add(descField);

            panel.add(new JLabel("Status:"));
            statusField = new JTextField();
            panel.add(statusField);

            add(panel, BorderLayout.NORTH);

            // ===== DISPLAY =====
            displayArea = new JTextArea();
            add(new JScrollPane(displayArea), BorderLayout.CENTER);

            // ===== BUTTONS =====
            JPanel btnPanel = new JPanel();

            JButton addBtn = new JButton("Add");
            JButton viewBtn = new JButton("View");
            JButton updateBtn = new JButton("Update");
            JButton deleteBtn = new JButton("Delete");

            btnPanel.add(addBtn);
            btnPanel.add(viewBtn);
            btnPanel.add(updateBtn);
            btnPanel.add(deleteBtn);

            add(btnPanel, BorderLayout.SOUTH);

            // ===== EVENTS =====

            // ADD
            addBtn.addActionListener(e -> {
                service.addComplaint(
                        new Complaint(
                                nameField.getText(),
                                descField.getText(),
                                statusField.getText()
                        )
                );
                showMessage("Added!");
            });

            // VIEW
            viewBtn.addActionListener(e -> {
                List<Complaint> list = service.getAllComplaints();
                displayArea.setText("");

                for (Complaint c : list) {
                    displayArea.append(
                            c.getId() + " | " +
                                    c.getName() + " | " +
                                    c.getDescription() + " | " +
                                    c.getStatus() + "\n"
                    );
                }
            });

            // UPDATE
            updateBtn.addActionListener(e -> {
                try {
                    int id = Integer.parseInt(idField.getText());
                    service.updateComplaint(id, statusField.getText());
                    showMessage("Updated!");
                } catch (Exception ex) {
                    showMessage(ex.getMessage());
                }
            });

            // DELETE
            deleteBtn.addActionListener(e -> {
                try {
                    int id = Integer.parseInt(idField.getText());
                    service.deleteComplaint(id);
                    showMessage("Deleted!");
                } catch (Exception ex) {
                    showMessage(ex.getMessage());
                }
            });

            // Dummy Data
            loadDummy();
        }

        private void loadDummy() {
            service.addComplaint(new Complaint("Sony", "TV issue", "OPEN"));
            service.addComplaint(new Complaint("One Plus", "Heating Issue", "OPEN"));
        }

        private void showMessage(String msg) {
            JOptionPane.showMessageDialog(this, msg);
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() ->
                    new ComplaintDashboard().setVisible(true)
            );
        }
    }

