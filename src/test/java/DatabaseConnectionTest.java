import com.student.database.DatabaseConnection;
import java.sql.Connection;

public class DatabaseConnectionTest {

    public static void main(String[] args) {
        System.out.println("=== Database Connection Test ===\n");

        // Test 1: Get Connection
        System.out.println("Test 1: Get Connection");
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connection successful!\n");
        } else {
            System.out.println("❌ Connection failed!\n");
            return;
        }

        // Test 2: Test Connection Method
        System.out.println("Test 2: Test Connection Method");
        boolean isConnected = DatabaseConnection.testConnection();
        System.out.println("Connection status: " + (isConnected ? "✅ OK" : "❌ FAILED") + "\n");

        // Test 3: Close Connection
        System.out.println("Test 3: Close Connection");
        DatabaseConnection.closeConnection();
        System.out.println("✅ Connection closed\n");

        System.out.println("=== All tests completed ===");
    }
}