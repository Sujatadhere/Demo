import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        // DB connection parameters
        String url = "jdbc:postgresql://localhost:5432/UserData";
        String user = "postgres";
        String password = "Sujata123";  // Replace with your actual password

        // Data to insert
        String name = " Doe";
        String email = "john@example.com";

        // SQL query
        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";

        try {
            // Connect to PostgreSQL
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database!");

            // Insert data using PreparedStatement
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, email);

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("A new user was inserted successfully!");
            }

            // Close connection
            pstmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
