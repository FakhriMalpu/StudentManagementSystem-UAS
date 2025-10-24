package com.student.ui;

import com.student.model.Student;
import com.student.util.IconLoader;  // ← IMPORT ICON LOADER
import javax.swing.*;
import java.awt.*;

/**
 * Dialog untuk menambahkan mahasiswa baru
 * Background: Gradient hijau
 * @author Fakhri Akmal Purnama
 */
public class AddStudentDialog extends JDialog {

    private JTextField txtStudentId, txtName, txtEmail, txtPhone, txtAddress, txtMajor, txtYear;
    private MainFrame parent;

    public AddStudentDialog(MainFrame parent) {
        super(parent, "Add New Student", true);
        this.parent = parent;
        initComponents();
        setDialogIcon();  // ← SET WINDOW ICON
    }

    /**
     * Set icon untuk dialog window (title bar icon)
     */
    private void setDialogIcon() {
        // Load icon add.png untuk window title bar
        Image icon = IconLoader.loadWindowIcon("/images/icons/add.png");

        if (icon != null) {
            setIconImage(icon);
            System.out.println("✅ Add dialog icon loaded");
        } else {
            System.out.println("⚠️ Add dialog icon not found, using default");
        }
    }

    private void initComponents() {
        setSize(550, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        // ===== MAIN PANEL DENGAN GRADIENT HIJAU =====
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                // Gradient hijau cerah ke hijau tua
                Color color1 = new Color(76, 175, 80);      // Hijau cerah
                Color color2 = new Color(56, 142, 60);      // Hijau tua
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);

                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ===== TITLE DENGAN ICON =====
        JLabel titleLabel = new JLabel("Add New Student", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);

        // ===== TAMBAHKAN ICON KE TITLE =====
        ImageIcon titleIcon = IconLoader.loadIcon("/images/icons/add.png", 32, 32);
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

        // ===== BUTTON SAVE DENGAN ICON =====
        // Buat button menggunakan IconLoader utility
        JButton btnSave = createIconButton("Save", "/images/icons/add.png", new Color(33, 150, 243));

        // ===== BUTTON CANCEL DENGAN ICON =====
        JButton btnCancel = createIconButton("Cancel", "/images/icons/clear.png", new Color(244, 67, 54));

        // Action listeners
        btnSave.addActionListener(e -> saveStudent());
        btnCancel.addActionListener(e -> dispose());

        buttonPanel.add(btnSave);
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
     * @param iconPath Path icon (contoh: "/images/icons/add.png")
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
            // Fallback tanpa icon jika tidak ditemukan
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
     * Method untuk menyimpan data mahasiswa ke database
     */
    private void saveStudent() {
        try {
            // Validasi input
            if (txtStudentId.getText().trim().isEmpty() ||
                    txtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Student ID and Name are required!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Buat object Student
            Student student = new Student();
            student.setStudentId(txtStudentId.getText().trim());
            student.setName(txtName.getText().trim());
            student.setEmail(txtEmail.getText().trim());
            student.setPhone(txtPhone.getText().trim());
            student.setAddress(txtAddress.getText().trim());
            student.setMajor(txtMajor.getText().trim());
            student.setEnrollmentYear(Integer.parseInt(txtYear.getText().trim()));

            // Save ke database
            if (parent.getStudentDAO().addStudent(student)) {
                JOptionPane.showMessageDialog(this,
                        "Student added successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to add student! Student ID might already exist.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enrollment Year must be a valid number!",
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}