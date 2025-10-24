package com.student.dao;

import com.student.database.DatabaseConnection;  // Import class koneksi database
import com.student.model.Student;                // Import model Student
import java.sql.*;                                // Import semua class dari java.sql
import java.util.ArrayList;                       // Import ArrayList untuk menyimpan list
import java.util.List;                            // Import interface List

/**
 * DAO (Data Access Object) untuk operasi CRUD Student
 * DAO adalah design pattern untuk memisahkan logika bisnis dengan akses database
 * @author Fakhri Akmal Purnama
 */
public class StudentDAO {

    /**
     * CREATE - Menambahkan mahasiswa baru ke database
     * @param student Object Student yang akan ditambahkan
     * @return boolean true jika berhasil, false jika gagal
     */
    public boolean addStudent(Student student) {
        // Query SQL untuk INSERT data
        // Tanda '?' adalah placeholder untuk PreparedStatement (mencegah SQL Injection)
        String sql = "INSERT INTO students (student_id, name, email, phone, address, major, enrollment_year) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        // Try-with-resources: otomatis close connection dan statement setelah selesai
            try (Connection conn = DatabaseConnection.getConnection(); // Dapatkan koneksi
                 PreparedStatement pstmt = conn.prepareStatement(sql)) { // Siapkan statement

                if (conn == null) {
                    System.err.println("Database connection failed!");
                    return false;
                }
            // Set nilai untuk setiap placeholder (?)
            // Index dimulai dari 1, bukan 0
            pstmt.setString(1, student.getStudentId());        // Parameter ke-1 = student_id
            pstmt.setString(2, student.getName());             // Parameter ke-2 = name
            pstmt.setString(3, student.getEmail());            // Parameter ke-3 = email
            pstmt.setString(4, student.getPhone());            // Parameter ke-4 = phone
            pstmt.setString(5, student.getAddress());          // Parameter ke-5 = address
            pstmt.setString(6, student.getMajor());            // Parameter ke-6 = major
            pstmt.setInt(7, student.getEnrollmentYear());      // Parameter ke-7 = enrollment_year

            // Eksekusi query INSERT/UPDATE/DELETE menggunakan executeUpdate()
            // Return value = jumlah baris yang terpengaruh
            int rowsAffected = pstmt.executeUpdate();
                System.out.println("Student added: " + rowsAffected + " rows affected");
                return rowsAffected > 0;  // Return true jika minimal 1 baris terinsert

        } catch (SQLException e) {
            // Tangkap error jika terjadi kesalahan database
            System.err.println("Error adding student: " + e.getMessage());
            e.printStackTrace();
            return false;  // Return false jika gagal
        }
    }

    /**
     * READ - Mengambil semua data mahasiswa dari database
     * @return List<Student> berisi semua mahasiswa
     */
    public List<Student> getAllStudents() {
        // Buat ArrayList untuk menampung hasil query
        List<Student> students = new ArrayList<>();

        // Query SQL untuk SELECT semua data, diurutkan berdasarkan student_id
        String sql = "SELECT * FROM students ORDER BY student_id";

        // Try-with-resources untuk otomatis close resources
        try (Connection conn = DatabaseConnection.getConnection();      // Koneksi
             Statement stmt = conn.createStatement();                    // Statement biasa (tanpa parameter)
             ResultSet rs = stmt.executeQuery(sql)) {                  // Eksekusi query dan simpan hasil
            if (conn == null) {
                System.err.println("Database connection failed!");
                return students;
            }
            // Loop melalui setiap baris hasil query
            // rs.next() akan return false jika tidak ada baris lagi
            while (rs.next()) {
                // Buat object Student baru untuk setiap baris
                Student student = new Student();
                // Ambil nilai dari setiap kolom dan set ke object Student
                // rs.getString("nama_kolom") untuk tipe String
                // rs.getInt("nama_kolom") untuk tipe Integer
                student.setStudentId(rs.getString("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setAddress(rs.getString("address"));
                student.setMajor(rs.getString("major"));
                student.setEnrollmentYear(rs.getInt("enrollment_year"));
                students.add(student);
            }
            System.out.println("Fetched " + students.size() + " students");
        } catch (SQLException e) {
            // Handle error database
            System.err.println("Error fetching students: " + e.getMessage());
            e.printStackTrace();
        }

        // Return ArrayList (bisa kosong jika tidak ada data atau error)
        return students;
    }

    /**
     * READ - Mengambil data mahasiswa berdasarkan ID
     * @param studentId ID mahasiswa yang dicari
     * @return Student object jika ditemukan, null jika tidak ada
     */
    public Student getStudentById(String studentId) {
        // Query dengan WHERE clause untuk filter berdasarkan student_id
        String query = "SELECT * FROM students WHERE student_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            if (conn == null) {
                System.err.println("Database connection failed!");
                return null;
            }
            // Set parameter student_id
            pstmt.setString(1, studentId);

            // Eksekusi query SELECT menggunakan executeQuery()
            // Return ResultSet yang berisi hasil query
            ResultSet rs = pstmt.executeQuery();

            // Cek apakah ada hasil (rs.next() return true jika ada baris)
            if (rs.next()) {
                // Buat object Student dan isi dengan data dari ResultSet
                Student student = new Student();
                student.setStudentId(rs.getString("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setAddress(rs.getString("address"));
                student.setMajor(rs.getString("major"));
                student.setEnrollmentYear(rs.getInt("enrollment_year"));
                System.out.println("Student found: " + studentId);
                return student;  // Return object Student
            } else {
            System.out.println("Student not found: " + studentId);
        }

        } catch (SQLException e) {
            System.err.println("Error fetching student: " + e.getMessage());
            e.printStackTrace();
        }

        // Return null jika mahasiswa tidak ditemukan atau error
        return null;
    }

    /**
     * UPDATE - Mengupdate data mahasiswa yang sudah ada
     * @param student Object Student dengan data baru
     * @return boolean true jika berhasil, false jika gagal
     */
    public boolean updateStudent(Student student) {
        // Query UPDATE dengan WHERE clause
        // SET digunakan untuk menentukan kolom yang akan diupdate
        String query = "UPDATE students SET name=?, email=?, phone=?, address=?, major=?, enrollment_year=? " +
                "WHERE student_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            if (conn == null) {
                System.err.println("Database connection failed!");
                return false;
            }
            // Set parameter untuk kolom yang akan diupdate
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getPhone());
            pstmt.setString(4, student.getAddress());
            pstmt.setString(5, student.getMajor());
            pstmt.setInt(6, student.getEnrollmentYear());
            // Parameter terakhir adalah WHERE clause (student_id)
            pstmt.setString(7, student.getStudentId());

            // Eksekusi UPDATE
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Student updated: " + student.getStudentId());
                return true;
            } else {
                System.out.println("No student updated (ID not found): " + student.getStudentId());
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Error updating student: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * DELETE - Menghapus mahasiswa dari database
     * @param studentId ID mahasiswa yang akan dihapus
     * @return boolean true jika berhasil, false jika gagal
     */
    public boolean deleteStudent(String studentId) {
        // Query DELETE dengan WHERE clause
        String query = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            if (conn == null) {
                System.err.println("❌ Database connection failed!");
                return false;
            }
            // Set parameter student_id untuk WHERE clause
            pstmt.setString(1, studentId);

            // Eksekusi DELETE
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Student deleted: " + studentId);
                return true;
            } else {
                System.out.println("⚠️ No student deleted (ID not found): " + studentId);
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * SEARCH - Mencari mahasiswa berdasarkan keyword (ID atau Nama)
     * @param keyword Kata kunci pencarian
     * @return List<Student> hasil pencarian
     */
    public List<Student> searchStudents(String keyword) {
        List<Student> students = new ArrayList<>();

        // Query dengan LIKE operator untuk pencarian pattern matching
        // '%keyword%' artinya mencari yang mengandung keyword di mana saja
        String query = "SELECT * FROM students WHERE student_id LIKE ? OR name LIKE ? ORDER BY student_id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            if (conn == null) {
                System.err.println("❌ Database connection failed!");
                return students; // Return empty list
            }
            // Buat search pattern dengan wildcard %
            // Contoh: keyword "Ahmad" menjadi "%Ahmad%"
            String searchPattern = "%" + keyword + "%";

            // Set parameter untuk kedua LIKE operator (student_id dan name)
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);

            // Eksekusi query
            ResultSet rs = pstmt.executeQuery();

            // Loop hasil query dan tambahkan ke ArrayList
            while (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getString("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setAddress(rs.getString("address"));
                student.setMajor(rs.getString("major"));
                student.setEnrollmentYear(rs.getInt("enrollment_year"));
                students.add(student);
            }
            System.out.println("Search found " + students.size() + " students for keyword: " + keyword);

        } catch (SQLException e) {
            System.err.println("Error searching students: " + e.getMessage());
            e.printStackTrace();
        }

        return students;
    }
}