package com.student.database;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Database Connection Manager dengan Singleton Pattern
 * Menggunakan config.properties untuk credentials
 * Thread-safe implementation
 *
 * @author Fakhri Akmal Purnama
 * @version 2.0
 */
public class DatabaseConnection {

    private static Connection connection = null;
    private static Properties dbConfig = new Properties();

    // Load configuration saat class di-load
    static {
        try (InputStream input = DatabaseConnection.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                System.err.println("Unable to find config.properties");
                throw new RuntimeException("config.properties not found");
            }

            dbConfig.load(input);
            System.out.println("Database configuration loaded successfully");

        } catch (IOException e) {
            System.err.println("Error loading database configuration");
            e.printStackTrace();
        }
    }

    /**
     * Mendapatkan koneksi database (Singleton, Thread-Safe)
     * @return Connection object atau null jika gagal
     */
    public static synchronized Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                String url = dbConfig.getProperty("db.url");
                String user = dbConfig.getProperty("db.user");
                String password = dbConfig.getProperty("db.password");

                // Validasi credentials
                if (url == null || user == null || password == null) {
                    throw new SQLException("Database credentials incomplete!");
                }

                connection = DriverManager.getConnection(url, user, password);
                System.out.println("✅ Database connected successfully!");
            }
        } catch (SQLException e) {
            System.err.println("❌ Connection failed: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
        return connection;
    }

    /**
     * Menutup koneksi database
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection");
            e.printStackTrace();
        }
    }

    /**
     * Test koneksi database
     */
    public static boolean testConnection() {
        Connection conn = getConnection();
        return conn != null;
    }
}
