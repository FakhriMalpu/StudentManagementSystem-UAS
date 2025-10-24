package com.student.util;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

/**
 * Utility class untuk load dan manage icons
 * @author Fakhri Akmal Purnama
 * @date 2025-10-24
 */
public class IconLoader {

    // ===== BASE PATH UNTUK ICON RESOURCES =====
    // Path untuk icon di folder icons/
    private static final String ICON_PATH = "/images/icons/";

    // Path untuk image umum (logo, dll)
    private static final String IMAGE_PATH = "/images/";

    /**
     * Load icon dari resources folder
     * @param iconName nama file icon (contoh: "add.png")
     * @param width lebar icon yang diinginkan
     * @param height tinggi icon yang diinginkan
     * @return ImageIcon yang sudah di-resize, atau null jika gagal
     */
    public static ImageIcon loadIcon(String iconName, int width, int height) {
        try {
            // ===== BANGUN PATH LENGKAP =====
            // Cek apakah iconName sudah include path atau tidak
            String fullPath;

            if (iconName.startsWith("/")) {
                // Jika sudah ada leading slash, gunakan langsung
                fullPath = iconName;
            } else if (iconName.contains("/")) {
                // Jika ada path separator, tambahkan leading slash
                fullPath = "/" + iconName;
            } else {
                // Jika hanya nama file, gunakan ICON_PATH default
                fullPath = ICON_PATH + iconName;
            }

            // Debug: print path yang dicoba
            System.out.println("🔍 Trying to load icon from: " + fullPath);

            // ===== LOAD RESOURCE =====
            URL iconURL = IconLoader.class.getResource(fullPath);

            // Cek apakah file ditemukan
            if (iconURL == null) {
                System.err.println("❌ Icon not found: " + fullPath);
                return null;
            }

            // Load image dari URL
            ImageIcon originalIcon = new ImageIcon(iconURL);

            // Cek apakah image berhasil di-load
            if (originalIcon.getIconWidth() <= 0) {
                System.err.println("❌ Icon loaded but invalid: " + fullPath);
                return null;
            }

            // Resize icon ke ukuran yang diinginkan
            Image scaledImage = originalIcon.getImage().getScaledInstance(
                    width, height, Image.SCALE_SMOOTH
            );

            System.out.println("✅ Icon loaded successfully: " + fullPath);
            return new ImageIcon(scaledImage);

        } catch (Exception e) {
            System.err.println("❌ Error loading icon: " + iconName);
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Load icon dengan ukuran default (32x32)
     * @param iconName nama file icon
     * @return ImageIcon ukuran 32x32
     */
    public static ImageIcon loadIcon(String iconName) {
        return loadIcon(iconName, 32, 32);
    }

    /**
     * Load window icon (logo aplikasi) dari folder /images/
     * Khusus untuk setIconImage() pada JFrame
     *
     * @param iconName nama file icon (contoh: "logo.png")
     * @return Image untuk setIconImage(), atau null jika gagal
     */
    public static Image loadWindowIcon(String iconName) {
        try {
            // ===== BANGUN PATH LENGKAP =====
            String fullPath;

            if (iconName.startsWith("/")) {
                // Jika sudah ada leading slash, gunakan langsung
                fullPath = iconName;
            } else {
                // Jika hanya nama file, gunakan IMAGE_PATH
                fullPath = IMAGE_PATH + iconName;
            }

            // Debug: print path yang dicoba
            System.out.println("🔍 Trying to load window icon from: " + fullPath);

            // ===== LOAD RESOURCE =====
            URL iconURL = IconLoader.class.getResource(fullPath);

            // Cek apakah file ditemukan
            if (iconURL == null) {
                System.err.println("❌ Window icon not found: " + fullPath);
                return null;
            }

            // Load dan return Image
            Image image = new ImageIcon(iconURL).getImage();
            System.out.println("✅ Window icon loaded successfully: " + fullPath);

            return image;

        } catch (Exception e) {
            System.err.println("❌ Error loading window icon: " + iconName);
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Buat button dengan icon dan text
     * @param text Text button
     * @param iconName nama file icon
     * @param bgColor background color
     * @return JButton dengan icon
     */
    public static JButton createIconButton(String text, String iconName, Color bgColor) {
        // ===== LOAD ICON DARI FILE =====
        // Load icon dengan ukuran 20x20 untuk button
        ImageIcon icon = loadIcon(iconName, 20, 20);

        // ===== BUAT BUTTON =====
        JButton button;

        if (icon != null) {
            // Jika icon berhasil di-load, buat button dengan icon
            button = new JButton(text, icon);
        } else {
            // Jika icon tidak ditemukan, gunakan emoji fallback
            String emoji = getEmojiForIcon(iconName);
            button = new JButton(emoji + " " + text);
            System.out.println("⚠️ Using emoji fallback for: " + iconName);
        }

        // ===== STYLING BUTTON =====
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(200, 45));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);

        // Set horizontal alignment agar icon di kiri
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setIconTextGap(10);  // Gap antara icon dan text

        // ===== HOVER EFFECT =====
        button.addMouseListener(new MouseAdapter() {
            Color originalColor = bgColor;

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(originalColor);
            }
        });

        return button;
    }

    /**
     * Emoji fallback jika icon file tidak ditemukan
     * Mapping nama file icon ke emoji yang sesuai
     *
     * @param iconName nama file icon
     * @return String emoji yang sesuai
     */
    private static String getEmojiForIcon(String iconName) {
        // Lowercase untuk case-insensitive matching
        String name = iconName.toLowerCase();

        // Mapping berdasarkan nama file
        if (name.contains("add")) return "➕";
        if (name.contains("edit") || name.contains("update")) return "✏️";
        if (name.contains("delete") || name.contains("trash")) return "🗑️";
        if (name.contains("refresh") || name.contains("reload")) return "🔄";
        if (name.contains("report") || name.contains("chart")) return "📊";
        if (name.contains("search") || name.contains("find")) return "🔍";
        if (name.contains("clear") || name.contains("close")) return "✖️";
        if (name.contains("logo")) return "🎓";

        // Default emoji jika tidak match
        return "📌";
    }

    /**
     * Check apakah icon file exists
     * Berguna untuk debugging
     *
     * @param iconName nama file icon
     * @return true jika file ditemukan
     */
    public static boolean iconExists(String iconName) {
        try {
            String fullPath = iconName.startsWith("/") ? iconName : ICON_PATH + iconName;
            URL iconURL = IconLoader.class.getResource(fullPath);
            return iconURL != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * List semua icon yang berhasil di-load
     * Untuk debugging saat development
     */
    public static void debugIconPaths() {
        System.out.println("\n===== ICON PATH DEBUG =====");
        System.out.println("ICON_PATH: " + ICON_PATH);
        System.out.println("IMAGE_PATH: " + IMAGE_PATH);

        String[] iconFiles = {
                "add.png", "edit.png", "delete.png",
                "refresh.png", "report.png", "search.png", "clear.png"
        };

        System.out.println("\nChecking icon files:");
        for (String icon : iconFiles) {
            boolean exists = iconExists(icon);
            System.out.println((exists ? "✅" : "❌") + " " + ICON_PATH + icon);
        }

        System.out.println("\nChecking logo file:");
        boolean logoExists = iconExists("/images/logo.png");
        System.out.println((logoExists ? "✅" : "❌") + " /images/logo.png");

        System.out.println("===========================\n");
    }
}