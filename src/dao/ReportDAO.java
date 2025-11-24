// File: src/dao/ReportDAO.java

package dao;

import util.DatabaseConnection;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ReportDAO {
    private static final Logger logger = LogManager.getLogger(ReportDAO.class);

    public double getTotalContribution() throws SQLException {
        // --- CORRECTED SQL QUERY ---
        String sql = "SELECT SUM(amount) FROM donations";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                logger.info("Successfully fetched total contribution.");
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            logger.error("Error fetching total contribution.", e);
            throw e;
        }
        return 0;
    }

    public Map<String, Double> getMemberContributions() throws SQLException {
        Map<String, Double> contributions = new HashMap<>();
        String sql = "SELECT m.name, SUM(d.amount) FROM donations d JOIN members m ON d.member_id = m.id GROUP BY m.name";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                contributions.put(rs.getString(1), rs.getDouble(2));
            }
            logger.info("Successfully fetched member contributions.");
        } catch (SQLException e) {
            logger.error("Error fetching member contributions.", e);
            throw e;
        }
        return contributions;
    }

    public Map<String, Double> getDailyCollections() throws SQLException {
        Map<String, Double> dailyCollections = new HashMap<>();
        String sql = "SELECT date, SUM(amount) AS total_amount FROM donations GROUP BY date ORDER BY date";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                dailyCollections.put(rs.getString("date"), rs.getDouble("total_amount"));
            }
            logger.info("Successfully fetched daily collections.");
        } catch (SQLException e) {
            logger.error("Error fetching daily collections.", e);
            throw e;
        }
        return dailyCollections;
    }
}