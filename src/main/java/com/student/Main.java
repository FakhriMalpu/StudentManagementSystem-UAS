package com.student;

import com.student.ui.MainFrame;  // Import MainFrame GUI
import javax.swing.*;              // Import Swing components

/**
 * Main class - Entry point aplikasi
 * Class ini berisi method main() yang dijalankan pertama kali
 * @author Fakhri Akmal Purnama
 * @date 2025-10-20
 */
public class Main {

    /**
     * Method main - Entry point aplikasi Java
     * Method ini otomatis dipanggil saat aplikasi dijalankan
     * @param args Command line arguments (tidak digunakan di aplikasi ini)
     */
    public static void main(String[] args) {

        // ===== SET LOOK AND FEEL =====
        // Look and Feel menentukan tampilan UI (button, window, etc)
        try {
            // getSystemLookAndFeelClassName() return nama LAF sesuai OS
            // Windows = Windows Look and Feel
            // Mac = Aqua Look and Feel
            // Linux = GTK+ Look and Feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // Alternatif LAF lain:
            // UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");  // Nimbus (modern)
            // UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());  // Metal (default Java)

        } catch (Exception e) {
            // Jika gagal set LAF, gunakan default Java LAF
            // printStackTrace() untuk debug jika ada error
            e.printStackTrace();
        }

        // ===== JALANKAN GUI DI EVENT DISPATCH THREAD =====
        // SwingUtilities.invokeLater() memastikan GUI dibuat di EDT (Event Dispatch Thread)
        // EDT adalah thread khusus untuk handle semua event dan update GUI
        // Ini adalah best practice untuk Swing application
        SwingUtilities.invokeLater(() -> {
            // Lambda expression untuk Runnable
            // Equivalent dengan:
            // SwingUtilities.invokeLater(new Runnable() {
            //     public void run() {
            //         MainFrame frame = new MainFrame();
            //         frame.setVisible(true);
            //     }
            // });

            // Buat instance MainFrame (window utama aplikasi)
            MainFrame frame = new MainFrame();

            // Tampilkan window
            // setVisible(true) membuat window muncul di layar
            frame.setVisible(true);
        });

        // ===== FLOW APLIKASI =====
        // 1. Method main() dijalankan
        // 2. Set Look and Feel sesuai OS
        // 3. Buat MainFrame di Event Dispatch Thread
        // 4. MainFrame constructor:
        //    - Inisialisasi StudentDAO
        //    - Setup semua komponen GUI (initComponents)
        //    - Load data dari database (loadStudentData)
        // 5. Tampilkan window (setVisible(true))
        // 6. Aplikasi siap digunakan, menunggu user interaction
    }
}