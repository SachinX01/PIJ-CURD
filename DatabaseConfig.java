import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Database configuration and connection management
 * Handles database connections with modern best practices
 */
public class DatabaseConfig {
    private static final String DEFAULT_DB_URL = "jdbc:mysql://localhost:3306/ticketing_system";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";
    
    private String dbUrl;
    private String username;
    private String password;
    
    /**
     * Creates database config with default values
     */
    public DatabaseConfig() {
        this.dbUrl = DEFAULT_DB_URL;
        this.username = DEFAULT_USER;
        this.password = DEFAULT_PASSWORD;
    }
    
    /**
     * Creates database config with custom values
     */
    public DatabaseConfig(String dbUrl, String username, String password) {
        this.dbUrl = dbUrl;
        this.username = username;
        this.password = password;
    }
    
    /**
     * Loads database configuration from credentials.txt file
     * Format: dbUrl=..., username=..., password=...
     */
    public static DatabaseConfig loadFromFile(String filename) {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(filename)) {
            props.load(fis);
            String dbUrl = props.getProperty("dbUrl", DEFAULT_DB_URL);
            String username = props.getProperty("username", DEFAULT_USER);
            String password = props.getProperty("password", DEFAULT_PASSWORD);
            return new DatabaseConfig(dbUrl, username, password);
        } catch (IOException e) {
            System.out.println("Could not load credentials file, using defaults: " + e.getMessage());
            return new DatabaseConfig();
        }
    }
    
    /**
     * Gets a database connection using try-with-resources pattern
     * Connection MUST be closed by caller
     */
    public Connection getConnection() throws SQLException {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(dbUrl, username, password);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found", e);
        }
    }
    
    /**
     * Test database connection
     */
    public boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return false;
        }
    }
}
