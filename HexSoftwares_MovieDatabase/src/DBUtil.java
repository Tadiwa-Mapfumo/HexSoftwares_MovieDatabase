import java.sql.*; // Importing all SQL classes for JDBC (Java Database Connectivity)

/**
 * Utility class to manage database connection to the MySQL MovieDB.
 */
public class DBUtil {

    // JDBC URL pointing to the MySQL database "MovieDB" on localhost
    private static final String URL = "jdbc:mysql://localhost:3306/MovieDB";

    // MySQL database username
    private static final String USER = "root";

    // MySQL database password (update if yours is different or secure with env vars)
    private static final String PASSWORD = "0813";

    /**
     * Establishes and returns a connection to the MovieDB MySQL database.
     * 
     * @return Connection object to interact with the database
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        // Uses DriverManager to get a connection using the URL, user, and password
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
