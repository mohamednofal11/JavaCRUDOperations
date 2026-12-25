package javaapplication7;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private DefaultTableModel model;
    private JButton addNewButton;
    private JButton editButton;
    private JButton deleteButton;
    private int nextId = 1;
    private final File dataFile = new File("students.ser");

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        setContentPane(mainPanel);

        String[] columnNames = {"ID", "Name", "Age", "Email", "Phone"};
        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable.setModel(model);

        loadStudents();
        setupActions();
        setVisible(true);
    }

    @SuppressWarnings("unchecked")
    private void loadStudents() {
        model.setRowCount(0);
        int maxId = 0;

        if (!dataFile.exists()) {
            for (int i = 0; i < 21; i++) {
                int id = ++maxId;
                model.addRow(new Object[]{id, "Abdallah", "23", "asdad@gmail.com", "12456789"});
            }
            nextId = maxId + 1;
            saveStudents();
            return;
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(dataFile))) {
            List<Object[]> rows = (List<Object[]>) in.readObject();
            for (Object[] r : rows) {
                model.addRow(r);
                try {
                    maxId = Math.max(maxId, Integer.parseInt(String.valueOf(r[0]).trim()));
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Load error: " + ex.getMessage());
        }
        nextId = maxId + 1;
    }

    private void saveStudents() {
        List<Object[]> rows = new ArrayList<>();
        for (int i = 0; i < model.getRowCount(); i++) {
            rows.add(new Object[]{
                model.getValueAt(i, 0),
                model.getValueAt(i, 1),
                model.getValueAt(i, 2),
                model.getValueAt(i, 3),
                model.getValueAt(i, 4)
            });
        }
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(dataFile))) {
            out.writeObject(rows);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Save error: " + ex.getMessage());
        }
    }

    private void setupActions() {
        // 1. Add New
        addNewButton.addActionListener(e -> {
            JTextField nameField = new JTextField();
            JTextField ageField = new JTextField();
            JTextField emailField = new JTextField();
            JTextField phoneField = new JTextField();

            Object[] fields = {
                "Name:", nameField,
                "Age:", ageField,
                "Email:", emailField,
                "Phone:", phoneField
            };

            int result = JOptionPane.showConfirmDialog(this, fields, "Add Student", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                model.addRow(new Object[]{
                    nextId++,
                    nameField.getText().trim(),
                    ageField.getText().trim(),
                    emailField.getText().trim(),
                    phoneField.getText().trim()
                });
                saveStudents();
            }
        });

        // 2. Edit
        editButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first.");
                return;
            }

            JTextField idField = new JTextField(String.valueOf(model.getValueAt(row, 0)));
            idField.setEditable(false);

            JTextField nameField = new JTextField(String.valueOf(model.getValueAt(row, 1)));
            JTextField ageField = new JTextField(String.valueOf(model.getValueAt(row, 2)));
            JTextField emailField = new JTextField(String.valueOf(model.getValueAt(row, 3)));
            JTextField phoneField = new JTextField(String.valueOf(model.getValueAt(row, 4)));

            Object[] fields = {
                "ID:", idField,
                "Name:", nameField,
                "Age:", ageField,
                "Email:", emailField,
                "Phone:", phoneField
            };

            int result = JOptionPane.showConfirmDialog(this, fields, "Edit Student", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                model.setValueAt(nameField.getText().trim(), row, 1);
                model.setValueAt(ageField.getText().trim(), row, 2);
                model.setValueAt(emailField.getText().trim(), row, 3);
                model.setValueAt(phoneField.getText().trim(), row, 4);
                saveStudents();
            }
        });

        // 3. Delete
        deleteButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Delete selected row?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                model.removeRow(row);
                saveStudents();
            }
        });
    }

    private void initComponents() {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel welcomeLabel = new JLabel("Welcome, Abdallah");
        welcomeLabel.setFont(new Font("SansSerif", Font.PLAIN, 22));

        JLabel titleLabel = new JLabel("Student CRUD System");
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 22));

        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.EAST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        studentTable = new JTable();
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel(new GridLayout(1, 3, 10, 0));

        addNewButton = new JButton("Add New");
        addNewButton.setBackground(new Color(0x1E6B7B));
        addNewButton.setForeground(Color.WHITE);
        addNewButton.setFocusPainted(false);

        editButton = new JButton("Edit");
        editButton.setBackground(new Color(0x19B599));
        editButton.setForeground(Color.WHITE);
        editButton.setFocusPainted(false);

        deleteButton = new JButton("Delete");
        deleteButton.setBackground(new Color(0xE40E4D));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);

        buttonsPanel.add(addNewButton);
        buttonsPanel.add(editButton);
        buttonsPanel.add(deleteButton);
        mainPanel.add(buttonsPanel, BorderLayout.SOUTH);
    }
}