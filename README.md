# 🎓 Student Management System

**Project UAS - Implementasi Pemrograman Berorientasi Obyek**

Aplikasi desktop untuk manajemen data mahasiswa dengan fitur CRUD lengkap, search, dan laporan PDF menggunakan JasperReports.

---

## 👨‍💻 Developer Info

**Nama:** Fakhri Akmal Purnama 2511510303 
**Mata Kuliah:** Implementasi Pemrograman Berorientasi Obyek  
**Tanggal:** 20 Oktober 2025

---

## ✨ Fitur Utama

### 🔧 CRUD Operations
- ➕ **Create** - Tambah data mahasiswa baru
- 📖 **Read** - Tampilkan semua data mahasiswa dalam tabel
- ✏️ **Update** - Edit data mahasiswa yang sudah ada
- 🗑️ **Delete** - Hapus data mahasiswa dengan konfirmasi

### 🔍 Search Feature
- Pencarian mahasiswa berdasarkan **Student ID** atau **Name**
- Real-time filtering

### 📊 Report Generation
- Generate laporan PDF dengan **JasperReports**
- Filter berdasarkan range Student ID (from-to)
- Include header, footer, dan page numbering
- Export to PDF format

### 🎨 Modern UI
- Gradient background berbeda untuk setiap dialog
- Icon dari file eksternal (PNG format)
- Hover effects pada tombol
- Color-coded buttons
- Alternating row colors pada tabel

---

## 🛠️ Teknologi yang Digunakan

| Teknologi | Versi | Fungsi |
|-----------|-------|--------|
| **Java** | 17 | Programming Language |
| **Swing** | Built-in | GUI Framework |
| **MySQL** | 8.0+ | Database |
| **XAMPP** | 8.2+ | Local Server |
| **Maven** | 3.8+ | Build Tool |
| **JasperReports** | 6.21.2 | PDF Generator |
| **IntelliJ IDEA** | Ultimate | IDE |

---

## 📦 Dependencies

```xml
<!-- MySQL Connector -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.2.0</version>
</dependency>

<!-- JasperReports -->
<dependency>
    <groupId>net.sf.jasperreports</groupId>
    <artifactId>jasperreports</artifactId>
    <version>6.21.2</version>
</dependency>
```

---

## 🚀 Setup & Installation

### Prerequisites
- ✅ JDK 17 atau lebih tinggi
- ✅ IntelliJ IDEA Ultimate
- ✅ XAMPP (MySQL)
- ✅ Maven

### 1️⃣ Setup Database

```sql
-- Buat database
CREATE DATABASE student_management;
USE student_management;

-- Buat tabel
CREATE TABLE students (
    student_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    address TEXT,
    major VARCHAR(50),
    enrollment_year INT
);

-- Sample data
INSERT INTO students VALUES 
('STD001', 'Ahmad Fakhri', 'fakhri@email.com', '081234567890', 'Jakarta', 'Teknik Informatika', 2023),
('STD002', 'Siti Nurhaliza', 'siti@email.com', '081234567891', 'Bandung', 'Sistem Informasi', 2023),
('STD003', 'Budi Santoso', 'budi@email.com', '081234567892', 'Surabaya', 'Teknik Informatika', 2022);
```

### 2️⃣ Clone & Run

```bash
# Clone repository
git clone https://github.com/FakhriMalpu/StudentManagementSystem.git

# Open di IntelliJ IDEA
# File → Open → Pilih folder project

# Run Main.java
# Klik kanan Main.java → Run 'Main.main()'
```

---

## 📁 Struktur Project

```
StudentManagementSystem/
├── src/main/
│   ├── java/com/student/
│   │   ├── dao/
│   │   │   └── StudentDAO.java           # Data Access Object
│   │   ├── database/
│   │   │   └── DatabaseConnection.java   # Database connection
│   │   ├── model/
│   │   │   └── Student.java              # Student model class
│   │   ├── ui/
│   │   │   ├── MainFrame.java            # Main window
│   │   │   ├── AddStudentDialog.java     # Add dialog
│   │   │   └── UpdateStudentDialog.java  # Update dialog
│   │   ├── util/
│   │   │   └── IconLoader.java           # Icon utility class
│   │   └── Main.java                     # Entry point
│   └── resources/
│       ├── images/
│       │   ├── icons/                    # Button icons
│       │   │   ├── add.png
│       │   │   ├── edit.png
│       │   │   ├── delete.png
│       │   │   ├── refresh.png
│       │   │   ├── report.png
│       │   │   ├── search.png
│       │   │   └── clear.png
│       │   └── logo.png                  # Window icon
│       └── reports/
│           └── student_report.jrxml      # Jasper template
├── captures/                             # Screenshots
├── pom.xml                               # Maven config
└── README.md                             # This file
```

---

## 📸 Screenshots

### Main Window
Tampilan utama dengan tabel data mahasiswa, search box, dan tombol CRUD.

![Main Screen](captures/01_main_screen.png)


### Add Student Dialog
Dialog untuk menambahkan mahasiswa baru dengan background gradient hijau.

![Add Student](captures/02_add_student.png)


### Update Student Dialog
Dialog untuk mengupdate data mahasiswa dengan background gradient oranye.

Before
![Update Student](captures/03_update_student_before.png)

After
![Update Student](captures/03_update_student_after.png)


### Delete Confirmation
Konfirmasi sebelum menghapus data mahasiswa.

![Delete](captures/04_delete_student.png)


### Search Feature
Pencarian mahasiswa berdasarkan ID atau nama.

![Search](captures/05_search_student.png)


### Generate Report Dialog
Input range Student ID untuk generate laporan PDF.

![Report Dialog](captures/06_report_dialog.png)


### PDF Report Output
Hasil laporan PDF dengan header, data, dan footer.

![PDF Report](captures/07_pdf_report.png)


---

## 🎨 UI Design

### Color Scheme

| Dialog/Element | Background Gradient | Purpose |
|----------------|---------------------|---------|
| **Main Window** | Cyan Blue (#00AEEF → #00D2FF) | Main interface |
| **Add Dialog** | Green (#4CAF50 → #388E3C) | Create new data |
| **Update Dialog** | Orange (#FF9800 → #F57C00) | Edit existing data |
| **Report Dialog** | Purple (#9C27B0 → #673AB7) | Generate report |

### Icon Sources
- Icons: PNG format 20x20 atau 24x24 px
- Logo: PNG format 64x64 px
- Location: `src/main/resources/images/`

---

## 🎯 Konsep OOP yang Diterapkan

### 1. **Encapsulation**
```java
// Private fields dengan public getter/setter
private String studentId;
public String getStudentId() { return studentId; }
```

### 2. **Inheritance**
```java
// Extends JFrame dan JDialog
public class MainFrame extends JFrame { }
public class AddStudentDialog extends JDialog { }
```

### 3. **Polymorphism**
```java
// Override method paintComponent
@Override
protected void paintComponent(Graphics g) { }
```

### 4. **Abstraction**
```java
// DAO Pattern memisahkan logika database dari UI
StudentDAO.getAllStudents();
```

---

## 🔧 Configuration

### Database Connection
Edit `DatabaseConnection.java` jika perlu:

```java
private static final String URL = "jdbc:mysql://localhost:3306/student_management";
private static final String USER = "root";
private static final String PASSWORD = "";  // Default XAMPP
```

---

## 📊 Database Schema

```sql
students
├── student_id (VARCHAR 20) PRIMARY KEY
├── name (VARCHAR 100) NOT NULL
├── email (VARCHAR 100)
├── phone (VARCHAR 20)
├── address (TEXT)
├── major (VARCHAR 50)
└── enrollment_year (INT)
```

---

## 🐛 Troubleshooting

### Error: "MySQL Driver not found"
**Solusi:**
```bash
mvn clean install
```

### Error: "Connection failed"
**Solusi:**
- Pastikan MySQL di XAMPP running
- Check username/password di `DatabaseConnection.java`

### Error: "Report template not found"
**Solusi:**
- Pastikan file `student_report.jrxml` ada di `src/main/resources/reports/`
- Rebuild project

### Icon tidak muncul
**Solusi:**
- Check file icon ada di `src/main/resources/images/icons/`
- Mark `resources` folder as Resources Root
- Rebuild project

---

## 📚 Cara Penggunaan

### 1. Tambah Mahasiswa
1. Klik tombol **"Add Student"**
2. Isi semua field (Student ID dan Name wajib)
3. Klik **"Save"**

### 2. Update Mahasiswa
1. **Pilih baris** mahasiswa di tabel
2. Klik tombol **"Update Student"**
3. Edit data yang diinginkan
4. Klik **"Update"**

### 3. Hapus Mahasiswa
1. **Pilih baris** mahasiswa di tabel
2. Klik tombol **"Delete Student"**
3. Konfirmasi dengan klik **"Yes"**

### 4. Cari Mahasiswa
1. Ketik keyword di search box
2. Klik **"Search"**
3. Klik **"Clear"** untuk reset

### 5. Generate Report
1. Klik tombol **"Generate Report"**
2. Input **From Student ID** (contoh: STD001)
3. Input **To Student ID** (contoh: STD010)
4. Klik **"Generate PDF"**

---

## 📝 Notes

- Icon menggunakan file PNG eksternal (fallback ke emoji jika tidak ada)
- Background gradient berbeda untuk setiap dialog
- Alternating row colors pada tabel untuk readability
- Support untuk re-authenticate dan auto-import

---

## 📄 License

MIT License - Free to use for educational purposes.

---

## 🙏 Acknowledgments

- **Dosen Pengampu: Rizky Tahara Shita, S.Kom., M.Kom** - Mata Kuliah Implementasi Pemrograman Berorientasi Obyek
- **Oracle** - Java documentation
- **JasperSoft** - JasperReports library

---

## 📞 Contact

**GitHub:** [@FakhriMalpu](https://github.com/FakhriMalpu)  
**Repository:** [StudentManagementSystem-UAS](https://github.com/FakhriMalpu/StudentManagementSystem-UAS)

---

**⭐ If this project helps you, please give it a star!**

---

**© 2025 Fakhri Akmal Purnama/Fakhri Malpu | Made with ☕ and ❤️**
