package com.student.ui;

// ===== IMPORT STATEMENTS =====
// Import class dari package sendiri
import com.student.dao.StudentDAO;                  // DAO untuk operasi database
import com.student.database.DatabaseConnection;     // Class untuk koneksi database
import com.student.model.Student;                   // Model class Student
import com.student.util.IconLoader;                 // ← UTILITY CLASS untuk load icon dari file

// Import JasperReports untuk generate PDF
import net.sf.jasperreports.engine.*;               // Engine JasperReports
import net.sf.jasperreports.view.JasperViewer;      // Viewer untuk preview PDF

// Import Swing components untuk GUI
import javax.swing.*;                                // Semua komponen Swing (JFrame, JButton, dll)
import javax.swing.table.DefaultTableModel;          // Model untuk manage data JTable
import javax.swing.table.JTableHeader;               // Header tabel

// Import AWT untuk layout, graphics, dan event handling
import java.awt.*;                                   // Layout managers, Color, Font, dll

// Import utility classes
import java.io.InputStream;                          // Untuk baca file dari resources
import java.sql.Connection;                          // JDBC Connection
import java.util.HashMap;                            // Map untuk parameter JasperReports
import java.util.List;                               // List interface
import java.util.Map;                                // Map interface

/**
 * MainFrame - GUI utama aplikasi dengan tampilan modern
 * Background: Gradient biru cyan
 * Menggunakan icon dari file eksternal
 *
 * @author Fakhri Akmal Purnama
 * @date 2025-10-24
 */
public class MainFrame extends JFrame {

    // ===== DEKLARASI ATRIBUT CLASS =====
    private StudentDAO studentDAO;              // Object DAO untuk operasi database CRUD
    private JTable studentTable;                // Tabel untuk menampilkan data mahasiswa
    private DefaultTableModel tableModel;       // Model untuk manage data di JTable
    private JTextField searchField;             // Text field untuk input keyword pencarian

    // Deklarasi semua tombol yang akan digunakan
    private JButton btnAdd;                     // Tombol untuk tambah mahasiswa baru
    private JButton btnUpdate;                  // Tombol untuk update data mahasiswa
    private JButton btnDelete;                  // Tombol untuk hapus mahasiswa
    private JButton btnRefresh;                 // Tombol untuk refresh/reload data
    private JButton btnReport;                  // Tombol untuk generate laporan PDF
    private JButton btnSearch;                  // Tombol untuk search mahasiswa

    /**
     * Constructor MainFrame
     * Dipanggil saat object MainFrame dibuat (new MainFrame())
     */
    public MainFrame() {
        // Inisialisasi StudentDAO untuk akses database
        studentDAO = new StudentDAO();

        // Debug: check icon paths
        IconLoader.debugIconPaths();
        // Setup semua komponen GUI (window, panels, buttons, table)
        initComponents();

        // Set icon untuk window (logo di taskbar dan title bar)
        setWindowIcon();

        // Load data mahasiswa dari database ke tabel
        loadStudentData();
    }

    /**
     * Set icon untuk window (taskbar icon dan title bar icon)
     * Icon di-load dari file logo.png di folder resources/images/
     */
    private void setWindowIcon() {
        // ===== LOAD WINDOW ICON DARI FILE =====
        // IconLoader.loadWindowIcon() akan mencari file di /images/logo.png
        Image icon = IconLoader.loadWindowIcon("logo.png");

        // Check apakah icon berhasil di-load
        if (icon != null) {
            // Set icon untuk window (muncul di taskbar dan title bar)
            setIconImage(icon);

            // Print success message ke console untuk debugging
            System.out.println("✅ Window icon loaded successfully from file");
        } else {
            // Jika icon tidak ditemukan, gunakan default Java icon
            System.out.println("⚠️ Window icon not found, using default icon");
        }
    }

    /**
     * Method untuk inisialisasi semua komponen GUI
     * Method ini dipanggil dari constructor
     */
    private void initComponents() {
        // ===== SETUP JFRAME PROPERTIES =====
        setTitle("🎓 Student Management System - by Fakhri Akmal Purnama");  // Judul window
        setSize(1400, 750);                                          // Ukuran window: width=1400, height=750
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);              // Close aplikasi saat window ditutup
        setLocationRelativeTo(null);                                 // Posisi window di tengah layar

        // ===== BUAT MAIN PANEL DENGAN GRADIENT BACKGROUND =====
        // Anonymous inner class untuk override method paintComponent
        // Ini adalah cara untuk custom painting (menggambar gradient)
        JPanel mainPanel = new JPanel() {
            /**
             * Override method paintComponent untuk custom background
             * Method ini dipanggil setiap kali panel perlu di-render/refresh
             */
            @Override
            protected void paintComponent(Graphics g) {
                // Panggil method parent dulu (penting!)
                super.paintComponent(g);

                // Cast Graphics ke Graphics2D untuk fitur 2D advanced
                Graphics2D g2d = (Graphics2D) g;

                // Set rendering quality untuk hasil lebih smooth/halus
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                // ===== DEFINISIKAN WARNA GRADIENT =====
                // Gradient dari biru cyan (atas) ke cyan terang (bawah)
                Color color1 = new Color(0, 174, 239);      // RGB: biru cyan
                Color color2 = new Color(0, 210, 255);      // RGB: cyan terang

                // Buat GradientPaint object
                // Parameter: x1, y1, color1, x2, y2, color2
                // (0, 0) = koordinat kiri atas
                // (0, getHeight()) = koordinat kiri bawah
                // Artinya: gradient vertikal dari atas ke bawah
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);

                // Set paint dan gambar rectangle dengan gradient
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());  // Isi seluruh panel
            }
        };

        // Set layout untuk mainPanel
        // BorderLayout membagi area menjadi 5: NORTH, SOUTH, EAST, WEST, CENTER
        // Parameter: horizontal gap, vertical gap (dalam pixel)
        mainPanel.setLayout(new BorderLayout(10, 10));

        // ===== BUAT DAN TAMBAHKAN SUB-PANELS =====
        // Header Panel berisi title dan search box
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);  // Posisi di atas

        // Center Panel berisi tabel data mahasiswa
        JPanel centerPanel = createCenterPanel();
        mainPanel.add(centerPanel, BorderLayout.CENTER);  // Posisi di tengah

        // Button Panel berisi tombol-tombol CRUD
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);   // Posisi di bawah

        // Tambahkan mainPanel ke JFrame
        add(mainPanel);
    }

    /**
     * Method untuk membuat Header Panel
     * Berisi: Title aplikasi + Search box dengan icon
     * @return JPanel yang sudah di-styling
     */
    private JPanel createHeaderPanel() {
        // Buat panel baru
        JPanel panel = new JPanel();

        // setOpaque(false) membuat panel transparan
        // Sehingga gradient background dari parent terlihat
        panel.setOpaque(false);

        // Set layout BorderLayout
        panel.setLayout(new BorderLayout(10, 10));

        // Tambahkan padding/margin ke panel
        // createEmptyBorder(top, left, bottom, right) dalam pixel
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // ===== BUAT TITLE LABEL DENGAN ICON =====
        JLabel titleLabel = new JLabel("STUDENT MANAGEMENT SYSTEM", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));  // Font besar dan bold
        titleLabel.setForeground(Color.WHITE);                     // Text putih

        // ===== TAMBAHKAN ICON KE TITLE (OPTIONAL) =====
        // Load icon dari file logo.png dengan ukuran 40x40 pixel
        // IconLoader.loadIcon(namaFile, width, height)
        ImageIcon titleIcon = IconLoader.loadIcon("/images/logo.png", 40, 40);

        // Check apakah icon berhasil di-load
        if (titleIcon != null) {
            // Set icon ke label (icon akan muncul di sebelah kiri text)
            titleLabel.setIcon(titleIcon);
            System.out.println("✅ Title icon loaded");
        } else {
            System.out.println("⚠️ Title icon not found");
        }

        // Tambahkan title ke panel (posisi atas)
        panel.add(titleLabel, BorderLayout.NORTH);

        // ===== BUAT SEARCH PANEL =====
        // FlowLayout mengatur komponen dari kiri ke kanan
        // Parameter: alignment, horizontal gap, vertical gap
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        searchPanel.setOpaque(false);  // Transparan

        // === Label "Search" dengan Icon ===
        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setForeground(Color.WHITE);
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        // ===== LOAD ICON UNTUK SEARCH LABEL =====
        // Load icon search.png dengan ukuran 20x20
        ImageIcon searchIconLabel = IconLoader.loadIcon("search.png", 20, 20);

        // Jika icon berhasil di-load, set ke label
        if (searchIconLabel != null) {
            searchLabel.setIcon(searchIconLabel);
            System.out.println("✅ Search label icon loaded");
        }

        // === TextField untuk Input Pencarian ===
        searchField = new JTextField(30);  // Lebar 30 karakter
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        // Set border dengan compound border (border ganda)
        // Outer border: garis putih thickness 2px
        // Inner border: padding untuk text (top, left, bottom, right)
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),     // Border luar
                BorderFactory.createEmptyBorder(8, 10, 8, 10)       // Padding dalam
        ));

        // ===== BUTTON SEARCH DENGAN ICON DARI FILE =====
        // IconLoader.createIconButton() membuat button dengan icon dari file
        // Parameter: text button, nama file icon, background color
        btnSearch = IconLoader.createIconButton("Search", "search.png", new Color(76, 175, 80));

        // Tambahkan ActionListener untuk handle klik button
        // Lambda expression: e -> methodName() adalah shorthand untuk anonymous inner class
        btnSearch.addActionListener(e -> searchStudents());

        // ===== BUTTON CLEAR DENGAN ICON DARI FILE =====
        JButton btnClearSearch = IconLoader.createIconButton("Clear", "clear.png", new Color(158, 158, 158));

        // ActionListener untuk clear search
        btnClearSearch.addActionListener(e -> {
            searchField.setText("");      // Kosongkan text field
            loadStudentData();            // Reload semua data dari database
        });

        // === Tambahkan Semua Komponen ke Search Panel ===
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(btnSearch);
        searchPanel.add(btnClearSearch);

        // Tambahkan searchPanel ke panel utama (posisi tengah)
        panel.add(searchPanel, BorderLayout.CENTER);

        // Return panel yang sudah jadi
        return panel;
    }

    /**
     * Method untuk membuat Center Panel
     * Berisi: JTable untuk menampilkan data mahasiswa
     * @return JPanel dengan JTable
     */
    private JPanel createCenterPanel() {
        // Buat panel dengan BorderLayout
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);  // Transparan

        // Tambahkan padding
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // ===== DEFINISIKAN KOLOM TABEL =====
        // Array String untuk nama-nama kolom
        String[] columns = {"Student ID", "Name", "Email", "Phone", "Address", "Major", "Year"};

        // ===== BUAT TABLE MODEL =====
        // DefaultTableModel adalah model untuk manage data di JTable
        // Parameter: columns, initial row count
        tableModel = new DefaultTableModel(columns, 0) {
            /**
             * Override isCellEditable untuk disable editing langsung di tabel
             * Return false = semua cell tidak bisa diedit
             */
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // User tidak bisa edit langsung di tabel
            }
        };

        // ===== BUAT JTABLE =====
        // JTable untuk menampilkan data dalam bentuk tabel
        studentTable = new JTable(tableModel);

        // === Styling Table ===
        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));  // Font untuk isi tabel
        studentTable.setRowHeight(30);                                 // Tinggi setiap baris (pixel)
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);  // Hanya bisa select 1 baris

        // ===== STYLING TABLE HEADER =====
        // Dapatkan header object dari tabel
        JTableHeader header = studentTable.getTableHeader();

        header.setFont(new Font("Segoe UI", Font.BOLD, 16));              // Font bold untuk header
        header.setBackground(new Color(0, 120, 215));                     // Background biru tua
        header.setForeground(Color.WHITE);                                 // Text putih
        header.setPreferredSize(new Dimension(header.getWidth(), 45));    // Tinggi header 45px

        // ===== STYLING HEADER AGAR TEXT TIDAK TRANSPARAN =====
        // PENTING: Set opaque = true agar background benar-benar solid
        header.setOpaque(true);

        // Tidak bisa reorder kolom (drag & drop header)
        header.setReorderingAllowed(false);

        // Tidak bisa resize kolom width
        header.setResizingAllowed(true);

        // ===== CUSTOM HEADER RENDERER untuk Styling Lebih Detail =====
        // Renderer ini mengontrol bagaimana setiap cell header digambar
        header.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    javax.swing.JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {

                // Buat JLabel untuk header cell
                JLabel label = new JLabel(value.toString());

                // ===== STYLING LABEL =====
                label.setFont(new Font("Segoe UI", Font.BOLD, 15));
                label.setBackground(new Color(0, 120, 215));    // Background biru
                label.setForeground(Color.WHITE);                // Text putih
                label.setOpaque(true);                           // PENTING: agar background terlihat
                label.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 2, 1, new Color(200, 200, 200)),  // Border bawah & kanan
                        BorderFactory.createEmptyBorder(8, 10, 8, 10)  // Padding
                ));

                // Center alignment untuk semua header
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setVerticalAlignment(SwingConstants.CENTER);

                return label;
            }
        });

        // === Styling Selection (warna saat baris dipilih) ===
        studentTable.setSelectionBackground(new Color(0, 174, 239));  // Background biru cyan saat selected
        studentTable.setSelectionForeground(Color.WHITE);              // Text putih saat selected

        // === Styling Grid Lines ===
        studentTable.setGridColor(new Color(220, 220, 220));  // Warna garis grid abu-abu terang
        studentTable.setShowGrid(true);                        // Tampilkan garis grid
        studentTable.setIntercellSpacing(new Dimension(1, 1)); // Spacing antar cell

        // ===== ALTERNATING ROW COLORS (Zebra Striping) =====
        // Membuat warna baris bergantian untuk readability lebih baik
        studentTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                    javax.swing.JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {

                // Panggil renderer default dulu
                java.awt.Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    // Baris genap = putih, baris ganjil = abu sangat muda
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);               // Putih
                    } else {
                        c.setBackground(new Color(245, 245, 245));  // Abu sangat muda
                    }
                    c.setForeground(Color.BLACK);  // Text hitam
                } else {
                    // Saat selected, gunakan warna selection default
                    c.setBackground(table.getSelectionBackground());
                    c.setForeground(table.getSelectionForeground());
                }

                // Padding untuk text di dalam cell
                if (c instanceof JLabel) {
                    ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                }

                return c;
            }
        });


        // ===== BUAT SCROLL PANE =====
        // JScrollPane membuat tabel bisa di-scroll jika data terlalu banyak
        JScrollPane scrollPane = new JScrollPane(studentTable);

        // Set border putih dengan thickness 3px
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.WHITE, 3));

        // Set background viewport (area di belakang tabel) putih
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Tambahkan scrollPane ke panel (posisi CENTER = mengisi seluruh area)
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Method untuk membuat Button Panel
     * Berisi: Tombol-tombol CRUD dengan icon dari file
     * @return JPanel dengan buttons
     */
    private JPanel createButtonPanel() {
        // FlowLayout = komponen diatur dari kiri ke kanan, auto wrap
        // Parameter: alignment, horizontal gap, vertical gap
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panel.setOpaque(false);  // Transparan

        // Tambahkan padding
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        // ===== BUAT BUTTONS DENGAN ICON DARI FILE =====

        // === BUTTON ADD ===
        // IconLoader.createIconButton(text, iconFileName, backgroundColor)
        // Icon add.png akan di-load dari resources/images/icons/add.png
        btnAdd = IconLoader.createIconButton("Add Student", "add.png", new Color(76, 175, 80));
        // Jika add.png tidak ditemukan, akan menggunakan emoji "➕" sebagai fallback

        // === BUTTON UPDATE ===
        // Icon edit.png dari resources/images/icons/edit.png
        btnUpdate = IconLoader.createIconButton("Update Student", "edit.png", new Color(33, 150, 243));

        // === BUTTON DELETE ===
        // Icon delete.png dari resources/images/icons/delete.png
        btnDelete = IconLoader.createIconButton("Delete Student", "delete.png", new Color(244, 67, 54));

        // === BUTTON REFRESH ===
        // Icon refresh.png dari resources/images/icons/refresh.png
        btnRefresh = IconLoader.createIconButton("Refresh", "refresh.png", new Color(158, 158, 158));

        // === BUTTON REPORT ===
        // Icon report.png dari resources/images/icons/report.png
        btnReport = IconLoader.createIconButton("Generate Report", "report.png", new Color(156, 39, 176));

        // ===== TAMBAHKAN ACTION LISTENERS =====
        // Action Listener = event handler yang dijalankan saat button diklik
        // Lambda expression: e -> methodName() adalah shorthand syntax

        btnAdd.addActionListener(e -> showAddDialog());        // Buka dialog Add Student
        btnUpdate.addActionListener(e -> showUpdateDialog());  // Buka dialog Update Student
        btnDelete.addActionListener(e -> deleteStudent());     // Hapus mahasiswa yang dipilih
        btnRefresh.addActionListener(e -> loadStudentData());  // Reload data dari database
        btnReport.addActionListener(e -> showReportDialog());  // Buka dialog Generate Report

        // === Tambahkan Semua Button ke Panel ===
        panel.add(btnAdd);
        panel.add(btnUpdate);
        panel.add(btnDelete);
        panel.add(btnRefresh);
        panel.add(btnReport);

        return panel;
    }

    /**
     * Method untuk load data mahasiswa dari database ke tabel
     * Dipanggil saat:
     * - Aplikasi pertama kali dibuka (dari constructor)
     * - Setelah operasi CRUD (add, update, delete)
     * - Saat button Refresh diklik
     */
    private void loadStudentData() {
        // === Kosongkan Tabel Terlebih Dahulu ===
        // setRowCount(0) menghapus semua baris dari tableModel
        tableModel.setRowCount(0);

        // === Ambil Data dari Database ===
        // getAllStudents() return List<Student> dari database
        List<Student> students = studentDAO.getAllStudents();

        // === Loop untuk Setiap Student dan Tambahkan ke Tabel ===
        // Enhanced for loop: for (Type variable : collection)
        for (Student student : students) {
            // Buat array Object untuk 1 baris data
            // Urutan harus sesuai dengan urutan kolom tabel
            Object[] row = {
                    student.getStudentId(),        // Kolom 0: Student ID
                    student.getName(),             // Kolom 1: Name
                    student.getEmail(),            // Kolom 2: Email
                    student.getPhone(),            // Kolom 3: Phone
                    student.getAddress(),          // Kolom 4: Address
                    student.getMajor(),            // Kolom 5: Major
                    student.getEnrollmentYear()    // Kolom 6: Year
            };

            // Tambahkan baris ke tableModel
            // tableModel akan otomatis update JTable
            tableModel.addRow(row);
        }
    }

    /**
     * Method untuk search mahasiswa berdasarkan keyword
     * Search dilakukan di kolom Student ID dan Name
     * Dipanggil saat button Search diklik
     */
    private void searchStudents() {
        // === Ambil Keyword dari Search Field ===
        // getText() mengambil text dari JTextField
        // trim() menghilangkan spasi di awal dan akhir
        String keyword = searchField.getText().trim();

        // === Validasi: Check apakah keyword kosong ===
        if (keyword.isEmpty()) {
            // Tampilkan warning dialog jika keyword kosong
            JOptionPane.showMessageDialog(this,
                    "Please enter search keyword!",      // Message
                    "Warning",                            // Title
                    JOptionPane.WARNING_MESSAGE);         // Icon type
            return;  // Keluar dari method (tidak lanjut search)
        }

        // === Kosongkan Tabel ===
        tableModel.setRowCount(0);

        // === Search Mahasiswa di Database ===
        // searchStudents() di DAO akan cari berdasarkan ID atau Name
        // Query SQL: SELECT * FROM students WHERE student_id LIKE '%keyword%' OR name LIKE '%keyword%'
        List<Student> students = studentDAO.searchStudents(keyword);

        // === Check Apakah Hasil Search Kosong ===
        if (students.isEmpty()) {
            // Tampilkan info dialog jika tidak ada hasil
            JOptionPane.showMessageDialog(this,
                    "No students found!",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);

            // Reload semua data (tampilkan semua mahasiswa)
            loadStudentData();
            return;
        }

        // === Tampilkan Hasil Search di Tabel ===
        // Loop untuk setiap student hasil search
        for (Student student : students) {
            Object[] row = {
                    student.getStudentId(),
                    student.getName(),
                    student.getEmail(),
                    student.getPhone(),
                    student.getAddress(),
                    student.getMajor(),
                    student.getEnrollmentYear()
            };
            tableModel.addRow(row);
        }
    }

    /**
     * Method untuk menampilkan dialog Add Student
     * Dipanggil saat button Add diklik
     */
    private void showAddDialog() {
        // Buat instance AddStudentDialog
        // Parameter: parent frame (this)
        AddStudentDialog dialog = new AddStudentDialog(this);

        // Tampilkan dialog sebagai modal window
        // Modal = user harus tutup dialog ini dulu sebelum bisa akses parent window
        dialog.setVisible(true);

        // Setelah dialog ditutup (setelah save atau cancel),
        // reload data untuk menampilkan mahasiswa baru (jika ada yang ditambahkan)
        loadStudentData();
    }

    /**
     * Method untuk menampilkan dialog Update Student
     * Dipanggil saat button Update diklik
     */
    private void showUpdateDialog() {
        // === Dapatkan Baris yang Dipilih di Tabel ===
        // getSelectedRow() return index baris yang dipilih
        // Return -1 jika tidak ada baris yang dipilih
        int selectedRow = studentTable.getSelectedRow();

        // === Validasi: Check apakah ada baris yang dipilih ===
        if (selectedRow == -1) {
            // Tampilkan warning jika tidak ada baris yang dipilih
            JOptionPane.showMessageDialog(this,
                    "Please select a student to update!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;  // Keluar dari method
        }

        // === Ambil Student ID dari Baris yang Dipilih ===
        // getValueAt(row, column) mengambil nilai cell di tabel
        // Kolom 0 = Student ID
        // Cast ke String karena getValueAt return Object
        String studentId = (String) tableModel.getValueAt(selectedRow, 0);

        // === Ambil Data Lengkap Mahasiswa dari Database ===
        // getStudentById() return object Student berdasarkan ID
        Student student = studentDAO.getStudentById(studentId);

        // === Check Apakah Mahasiswa Ditemukan ===
        if (student != null) {
            // Buat dan tampilkan UpdateStudentDialog
            // Parameter: parent frame, object Student
            UpdateStudentDialog dialog = new UpdateStudentDialog(this, student);
            dialog.setVisible(true);

            // Reload data setelah update
            loadStudentData();
        }
    }

    /**
     * Method untuk menghapus mahasiswa
     * Dipanggil saat button Delete diklik
     */
    private void deleteStudent() {
        // === Dapatkan Baris yang Dipilih ===
        int selectedRow = studentTable.getSelectedRow();

        // === Validasi: Check apakah ada baris yang dipilih ===
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a student to delete!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // === Ambil Student ID dan Name dari Baris yang Dipilih ===
        String studentId = (String) tableModel.getValueAt(selectedRow, 0);  // Kolom 0: Student ID
        String studentName = (String) tableModel.getValueAt(selectedRow, 1); // Kolom 1: Name

        // === Tampilkan Confirmation Dialog ===
        // showConfirmDialog() menampilkan dialog dengan tombol YES dan NO
        // Return value: YES_OPTION, NO_OPTION, atau CANCEL_OPTION
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete student:\n" + studentId + " - " + studentName + "?",
                "Confirm Delete",                    // Title
                JOptionPane.YES_NO_OPTION,           // Button options
                JOptionPane.WARNING_MESSAGE);        // Icon type

        // === Check Apakah User Klik YES ===
        if (confirm == JOptionPane.YES_OPTION) {
            // Hapus mahasiswa dari database
            // deleteStudent() return true jika berhasil
            if (studentDAO.deleteStudent(studentId)) {
                // Tampilkan success message
                JOptionPane.showMessageDialog(this,
                        "✅ Student deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                // Reload data untuk update tabel
                loadStudentData();
            } else {
                // Tampilkan error message jika gagal
                JOptionPane.showMessageDialog(this,
                        "❌ Failed to delete student!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
        // Jika user klik NO, tidak ada yang terjadi (method selesai)
    }

    /**
     * Method untuk menampilkan dialog input parameter report
     * Dipanggil saat button Generate Report diklik
     */
    private void showReportDialog() {
        // === Buat JDialog untuk Input Parameter Report ===
        // Parameter: parent, title, modal (true = block parent)
        JDialog reportDialog = new JDialog(this, "Generate Student Report", true);
        reportDialog.setSize(500, 320);                // Ukuran dialog
        reportDialog.setLocationRelativeTo(this);      // Posisi di tengah parent
        reportDialog.setLayout(new BorderLayout(10, 10));

        // === Panel Utama dengan Gradient Background Ungu ===
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                // Gradient ungu
                Color color1 = new Color(156, 39, 176);   // Ungu tua
                Color color2 = new Color(103, 58, 183);   // Ungu kebiruan
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);

                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // === Title dengan Icon ===
        JLabel title = new JLabel("Student Report Generator", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        // ===== LOAD ICON UNTUK TITLE =====
        // Load icon report.png dengan ukuran 30x30
        ImageIcon reportIcon = IconLoader.loadIcon("report.png", 30, 30);

        // Jika icon berhasil di-load, set ke title label
        if (reportIcon != null) {
            title.setIcon(reportIcon);
            System.out.println("✅ Report dialog icon loaded");
        }

        mainPanel.add(title, BorderLayout.NORTH);

        // === Input Panel untuk From dan To Student ID ===
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        inputPanel.setOpaque(false);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Label dan TextField untuk From Student ID
        JLabel lblFrom = new JLabel("From Student ID:");
        lblFrom.setForeground(Color.WHITE);
        lblFrom.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JTextField txtFrom = new JTextField();
        txtFrom.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        // SET BACKGROUND DAN FOREGROUND AGAR TEXT TERLIHAT
        txtFrom.setBackground(Color.WHITE);           // ← Background PUTIH
        txtFrom.setForeground(Color.BLACK);           // ← Text HITAM (agar terlihat)
        txtFrom.setCaretColor(Color.BLACK);           // ← Cursor HITAM
        txtFrom.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));

        // Opaque agar background benar-benar solid
        txtFrom.setOpaque(true);

        // Label dan TextField untuk To Student ID
        JLabel lblTo = new JLabel("To Student ID:");
        lblTo.setForeground(Color.WHITE);
        lblTo.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JTextField txtTo = new JTextField();
        txtTo.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtTo.setBackground(Color.WHITE);             // ← Background PUTIH
        txtTo.setForeground(Color.BLACK);             // ← Text HITAM
        txtTo.setCaretColor(Color.BLACK);             // ← Cursor HITAM
        txtTo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 2),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        txtTo.setOpaque(true);

        // Tambahkan ke input panel
        inputPanel.add(lblFrom);
        inputPanel.add(txtFrom);
        inputPanel.add(lblTo);
        inputPanel.add(txtTo);
        mainPanel.add(inputPanel, BorderLayout.CENTER);

        // === Button Panel ===
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setOpaque(false);

        // ===== BUTTON GENERATE DAN CANCEL DENGAN ICON =====
        // Button generate dengan icon report.png
        JButton btnGenerate = IconLoader.createIconButton("Generate PDF", "report.png", new Color(76, 175, 80));

        // Button cancel dengan icon clear.png
        JButton btnCancel = IconLoader.createIconButton("Cancel", "clear.png", new Color(244, 67, 54));

        // Action Listener untuk button Generate
        btnGenerate.addActionListener(e -> {
            // Ambil input dari text fields
            String fromId = txtFrom.getText().trim();
            String toId = txtTo.getText().trim();

            // Validasi: check apakah kedua field sudah diisi
            if (fromId.isEmpty() || toId.isEmpty()) {
                JOptionPane.showMessageDialog(reportDialog,
                        "Please fill both Student ID fields!",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Generate report dengan parameter fromId dan toId
            generateReport(fromId, toId);

            // Tutup dialog
            reportDialog.dispose();
        });

        // Action Listener untuk button Cancel
        btnCancel.addActionListener(e -> reportDialog.dispose());

        buttonPanel.add(btnGenerate);
        buttonPanel.add(btnCancel);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        reportDialog.add(mainPanel);
        reportDialog.setVisible(true);
    }

    /**
     * Method untuk generate PDF report menggunakan JasperReports
     * @param fromId Student ID awal (range awal)
     * @param toId Student ID akhir (range akhir)
     */
    private void generateReport(String fromId, String toId) {
        try {
            // ===== LOAD TEMPLATE JASPER REPORT =====
            // getResourceAsStream() load file dari folder resources
            // Path: /reports/student_report.jrxml
            InputStream reportStream = getClass().getResourceAsStream("/reports/student_report.jrxml");

            // Validasi: check apakah file template ditemukan
            if (reportStream == null) {
                JOptionPane.showMessageDialog(this,
                        "Report template not found!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // ===== COMPILE JRXML KE JASPER FORMAT =====
            // .jrxml = XML template (human-readable)
            // JasperReport = compiled binary format (machine-readable)
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            // ===== SETUP PARAMETERS =====
            // Parameters adalah variabel yang dikirim ke report template
            // Di report template, diakses dengan $P{nama_parameter}
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("fromStudentId", fromId);  // Parameter untuk WHERE clause
            parameters.put("toStudentId", toId);

            // ===== FILL REPORT DENGAN DATA =====
            // Ambil koneksi database
            Connection conn = DatabaseConnection.getConnection();

            // Fill report: gabungkan template + parameters + data dari database
            // Return JasperPrint = report yang sudah diisi data, siap export
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);

            // ===== EXPORT KE FILE PDF =====
            // Buat nama file dengan timestamp agar unique
            // System.currentTimeMillis() return current time dalam milliseconds
            String outputPath = "StudentReport_" + System.currentTimeMillis() + ".pdf";

            // Export JasperPrint ke file PDF
            JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath);

            // Tampilkan success message dengan nama file
            JOptionPane.showMessageDialog(this,
                    "✅ Report generated successfully!\nSaved as: " + outputPath,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            // ===== TAMPILKAN PREVIEW PDF =====
            // JasperViewer = built-in viewer untuk preview report
            // Parameter false = tidak exit aplikasi saat viewer ditutup
            JasperViewer.viewReport(jasperPrint, false);

        } catch (Exception e) {
            // Tangkap semua error yang mungkin terjadi
            e.printStackTrace();  // Print stack trace ke console untuk debugging

            // Tampilkan error message ke user
            JOptionPane.showMessageDialog(this,
                    "❌ Error generating report: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Getter untuk StudentDAO
     * Digunakan oleh dialog lain (AddStudentDialog, UpdateStudentDialog)
     * untuk akses DAO tanpa perlu buat instance baru
     *
     * @return StudentDAO instance
     */
    public StudentDAO getStudentDAO() {
        return studentDAO;
    }
}