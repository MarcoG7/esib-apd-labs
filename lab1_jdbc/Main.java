import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        // 1. Connection details
        String url = "jdbc:postgresql://localhost:5432/marc_db";
        String user = "postgres";
        String password = System.getenv("DB_PASS");

        try (
            // 2. Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);
            // 3. Create a Statement to send queries
            Statement stmt = conn.createStatement()
        ) {
            System.out.println("Connected successfully");

            System.out.println("--- BEFORE ---");
            printUsers(stmt);

            // INSERT, UPDATE, and DELETE operations on the database
            int insert_val = stmt.executeUpdate("INSERT INTO users (username, email) VALUES ('new name', 'new.email@mail.com')");
            int update_val = stmt.executeUpdate("UPDATE users SET username = 'modified name' WHERE username = 'new name'");
            int delete_val = stmt.executeUpdate("DELETE FROM users WHERE username = 'Something'");

            System.out.println(insert_val + "  " + update_val + "  " + delete_val);

            System.out.println("--- AFTER ---");
            printUsers(stmt);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printUsers(Statement stmt) throws Exception {
        // 4. Execute query - returns a ResultSet
        // 5. Iterate over the ResultSet row by row
        ResultSet rs = stmt.executeQuery("SELECT * FROM users");
        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("username") + " | " +
                rs.getString("email")
            );
        }
    }
}
