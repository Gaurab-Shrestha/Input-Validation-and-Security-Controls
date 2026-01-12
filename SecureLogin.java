import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * SecureLogin is a Java class that demonstrates how to safely query a database 
 * to retrieve student records based on their EMPLID and email address, 
 * using prepared statements to prevent SQL injection attacks.
 * @author Gaurab Shrestha
 * @version CYOP 460 7380 Date: 12/09/2024
 */
public class SecureLogin {
    
    /**
     * The main method where the execution starts.
     * It establishes a database connection, executes a parameterized SQL query,
     * and prints the student details from the database.
     *
     * @param args Command-line arguments.
     */
    public static void main(String[] args) {
        
        // Sample user input. In a real application, these values would be collected 
        // from user input.
        String emplid = "1234"; // Example input for EMPLID (employee ID or student ID)
        String email = "jack@student.umgc.edu"; // Example input for the student's email address

        // Example Database connection details
        String url = "jdbc:mysql://localhost:3306/yourDatabase"; // JDBC URL for MySQL connection
        String username = "root"; // MySQL username
        String password = "yourPassword"; // MySQL password

        // SQL query with placeholders for parameters. The '?' marks indicate where user input will be inserted.
        // This is a parameterized query, which helps prevent SQL injection.
        String query = "SELECT * FROM Students WHERE EMPLID = ? AND EMAIL = ?";

        // Establish a connection to the database, prepare the SQL query, and handle exceptions
        try (Connection conn = DriverManager.getConnection(url, username, password);
             // Prepare the SQL query using the connection. This prevents direct concatenation of user input into the query.
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Set parameters safely to avoid SQL injection. These values will replace the '?' placeholders in the query.
            // The setString method escapes the user input, making it safe for use in the SQL query.
            stmt.setString(1, emplid);  // Set the first parameter (EMPLID) to the value provided by the user
            stmt.setString(2, email);   // Set the second parameter (EMAIL) to the value provided by the user

            // Execute the query and obtain the result set
            ResultSet rs = stmt.executeQuery();

            // Iterate over the result set to process the retrieved student records
            while (rs.next()) {
                // Retrieve and print the EMPLID and EMAIL from the result set.
                // The column names ("EMPLID", "EMAIL") should match the actual column names in the database.
                System.out.println("Student ID: " + rs.getInt("EMPLID"));  // Print the student ID
                System.out.println("Student Email: " + rs.getString("EMAIL")); // Print the student's email address
            }

        } catch (SQLException e) {
            // Handle SQL exceptions, such as database connection errors or query execution errors.
            e.printStackTrace();
        }
    }
}
