package util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DatabaseConnection {
    private static final Logger logger = LogManager.getLogger(DatabaseConnection.class);
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = DatabaseConnection.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                logger.error("❌ config.properties file not found!");
            } else {
                PROPERTIES.load(input);
                logger.info("✅ Database properties loaded successfully.");
            }
        } catch (Exception e) {
            logger.fatal("Error loading configuration file.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = PROPERTIES.getProperty("db.url");
        String user = PROPERTIES.getProperty("db.user");
        String password = PROPERTIES.getProperty("db.password");

        if (url == null || user == null || password == null) {
            logger.error("Database connection properties are null. Check config.properties file.");
            throw new SQLException("Database properties not loaded.");
        }

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            logger.info("✅ Database connected successfully!");
            return conn;
        } catch (SQLException e) {
            logger.error("❌ Database connection failed.", e);
            throw e;
        }
    }
}