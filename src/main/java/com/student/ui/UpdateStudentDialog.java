package com.student.ui;

import com.student.model.Student;
import com.student.util.IconLoader;  // ← IMPORT ICON LOADER
import javax.swing.*;
import java.awt.*;

/**
 * Dialog untuk mengupdate mahasiswa yang sudah ada
 * Background: Gradient oranye
 * @author Fakhri Akmal Purnama
 */
public class UpdateStudentDialog extends JDialog {

    private JTextField txtStudentId, txtName, txtEmail, txtPhone, txtAddress, txtMajor, txtYear;
    private MainFrame parent;
    private Student student;

    public UpdateStudentDialog(MainFrame parent, Student student) {
        super(parent, "Update Student", true);
        this.parent = parent;
        this.student = student;
        initComponents();
        setDialogIcon();  // ← SET WINDOW ICON
        loadStudentData();
    }

    /**
     * Set icon untuk dialog window (title bar icon)
     */
    private void setDialogIcon() {
        // Load icon edit.png untuk window title bar
        Image icon = IconLoader.loadWindowIcon("/images/icons/edit.png");

        if (icon != null) {
            setIconImage(icon);
            System.out.println("✅ Update dialog icon loaded");
        } else {
            System.out.println("⚠️ Update dialog icon not found, using default");
        }
    }

    private void initComponents() {
        setSize(550, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        // ===== MAIN PANEL DENGAN GRADIENT ORANYE =====
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                // Gradient oranye cerah ke oranye tua
                Color color1 = new Color(255, 152, 0);      // Oranye cerah
                Color color2 = new Color(245, 124, 0);      // Oranye tua
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);

                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ===== TITLE DENGAN ICON =====
        JLabel titleLabel = new JLabel("Update Student Information", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);

        // ===== TAMBAHKAN ICON KE TITLE =====
        ImageIcon titleIcon = IconLoader.loadIcon("/images/icons/edit.png", 32, 32);
        if (titleIcon != null) {
            titleLabel.setIcon(titleIcon);
            titleLabel.setIconTextGap(15);  // Gap antara icon dan text
        }

        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 12, 12));
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Initialize text fields
        txtStudentId = new JTextField();
        txtStudentId.setEditable(false);  // Student ID tidak bisa diubah
        txtStudentId.setBackground(new Color(240, 240, 240));

        txtName = new JTextField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();
        txtAddress = new JTextField();
        txtMajor = new JTextField();
        txtYear = new JTextField();

        // Add form fields
        addFormField(formPanel, "Student ID:", txtStudentId);
        addFormField(formPanel, "Name:", txtName);
        addFormField(formPanel, "Email:", txtEmail);
        addFormField(formPanel, "Phone:", txtPhone);
        addFormField(formPanel, "Address:", txtAddress);
        addFormField(formPanel, "Major:", txtMajor);
        addFormField(formPanel, "Enrollment Year:", txtYear);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // ===== BUTTON PANEL DENGAN ICON =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        // ===== BUTTON UPDATE DENGAN ICON =====
        JButton btnUpdate = createIconButton("Update", "/images/icons/edit.png", new Color(33, 150, 243));

        // ===== BUTTON CANCEL DENGAN ICON =====
        JButton btnCancel = createIconButton("Cancel", "/images/icons/clear.png", new Color(244, 67, 54));

        // Action listeners
        btnUpdate.addActionListener(e -> updateStudent());
        btnCancel.addActionListener(e -> dispose());

        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnCancel);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);
    }

    /**
     * Helper method untuk menambahkan form field (label + textfield)
     */
    private void addFormField(JPanel panel, String labelText, JTextField textField) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(Color.WHITE);

        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        panel.add(label);
        panel.add(textField);
    }

    /**
     * Helper method untuk membuat button dengan icon
     * @param text Text button
     * @param iconPath Path icon
     * @param bgColor Background color
     * @return JButton dengan icon
     */
    private JButton createIconButton(String text, String iconPath, Color bgColor) {
        // Load icon dari file
        ImageIcon icon = IconLoader.loadIcon(iconPath, 20, 20);

        // Buat button dengan icon
        JButton button;
        if (icon != null) {
            button = new JButton(text, icon);
        } else {
            button = new JButton(text);
        }

        // Styling button
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(160, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = bgColor;

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(originalColor);
            }
        });

        return button;
    }

    /**
     * Load data mahasiswa existing ke form fields
     */
    private void loadStudentData() {
        txtStudentId.setText(student.getStudentId());
        txtName.setText(student.getName());
        txtEmail.setText(student.getEmail());
        txtPhone.setText(student.getPhone());
        txtAddress.setText(student.getAddress());
        txtMajor.setText(student.getMajor());
        txtYear.setText(String.valueOf(student.getEnrollmentYear()));
    }

    /**
     * Method untuk update data mahasiswa ke database
     */
    private void updateStudent() {
        try {
            // Validasi input
            if (txtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Name is required!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Update object Student
            student.setName(txtName.getText().trim());
            student.setEmail(txtEmail.getText().trim());
            student.setPhone(txtPhone.getText().trim());
            student.setAddress(txtAddress.getText().trim());
            student.setMajor(txtMajor.getText().trim());
            student.setEnrollmentYear(Integer.parseInt(txtYear.getText().trim()));

            // Update di database
            if (parent.getStudentDAO().updateStudent(student)) {
                JOptionPane.showMessageDialog(this,
                        "Student updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to update student!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enrollment Year must be a valid number!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}