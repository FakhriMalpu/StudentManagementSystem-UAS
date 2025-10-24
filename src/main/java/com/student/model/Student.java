package com.student.model;

import java.time.Year;

/**
 * Class Model untuk merepresentasikan data Mahasiswa
 * Menggunakan konsep Encapsulation (private fields + public getters/setters)
 * @author Fakhri Akmal Purnama
 * @date 2025-10-20
 */
public class Student {
    // Atribut-atribut private untuk encapsulation
    // Setiap atribut merepresentasikan kolom di database
    private String studentId;        // ID Mahasiswa (Primary Key)
    private String name;              // Nama lengkap mahasiswa
    private String email;             // Email mahasiswa
    private String phone;             // Nomor telepon
    private String address;           // Alamat lengkap
    private String major;             // Jurusan/Program studi
    private Year enrollmentYear;       // Tahun masuk kuliah

    // Constructor tanpa parameter (Default Constructor)
    // Digunakan saat membuat object baru tanpa langsung mengisi data
    public Student() {
    }

    // Constructor dengan parameter (Parameterized Constructor)
    // Digunakan saat membuat object dan langsung mengisi semua data
    public Student(String studentId, String name, String email, String phone,
                   String address, String major, int enrollmentYear) {
        this.studentId = studentId;           // 'this' merujuk ke atribut class
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.major = major;
        this.enrollmentYear = Year.of(enrollmentYear);  // ← Konversi int ke Year
    }

    // ===== GETTER METHODS =====
    // Getter digunakan untuk mengambil/membaca nilai atribut private

    /**
     * Mendapatkan Student ID
     * @return String studentId
     */
    public String getStudentId() {
        return studentId;
    }

    /**
     * Mendapatkan nama mahasiswa
     * @return String name
     */
    public String getName() {
        return name;
    }

    /**
     * Mendapatkan email mahasiswa
     * @return String email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Mendapatkan nomor telepon
     * @return String phone
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Mendapatkan alamat lengkap
     * @return String address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Mendapatkan jurusan/major
     * @return String major
     */
    public String getMajor() {
        return major;
    }

    /**
     * Mendapatkan tahun masuk
     * @return int enrollmentYear
     */
    public int getEnrollmentYear() {
        return enrollmentYear.getValue();  // ← Konversi Year ke int
    }

    // ===== SETTER METHODS =====
    // Setter digunakan untuk mengubah/menulis nilai atribut private

    /**
     * Set Student ID
     * @param studentId ID mahasiswa yang baru
     */
    public void setStudentId(String studentId) {
        this.studentId = studentId;  // 'this.studentId' = atribut, 'studentId' = parameter
    }

    /**
     * Set nama mahasiswa
     * @param name Nama baru
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Set email mahasiswa
     * @param email Email baru
     */
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email tidak valid");
        }
        this.email = email;
    }


    /**
     * Set nomor telepon
     * @param phone Nomor telepon baru
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Set alamat
     * @param address Alamat baru
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Set jurusan
     * @param major Jurusan baru
     */
    public void setMajor(String major) {
        this.major = major;
    }

    /**
     * Set tahun masuk
     * @param enrollmentYear Tahun masuk baru
     */
    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = Year.of(enrollmentYear);  // ← Konversi int ke Year
    }

    /**
     * Override method toString() dari class Object
     * Digunakan untuk menampilkan informasi object dalam bentuk String
     * @return String representasi dari object Student
     */
    @Override
    public String toString() {
        return "student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", major='" + major + '\'' +
                ", enrollmentYear=" + enrollmentYear.getValue() +  // ← Konversi Year ke int
                '}';
    }
}