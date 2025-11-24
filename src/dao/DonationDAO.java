package dao;

import model.Donation;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DonationDAO {
    private static final Logger logger = LogManager.getLogger(DonationDAO.class);

    public void addDonation(Donation donation) throws SQLException {
        String sql = "INSERT INTO donations (member_id, amount, months_covered, date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donation.getMemberId());
            ps.setDouble(2, donation.getAmount());
            ps.setDouble(3, donation.getMonthsCovered());
            ps.setString(4, donation.getDate());
            ps.executeUpdate();
            logger.info("Successfully added donation for member ID: " + donation.getMemberId());
        } catch (SQLException e) {
            logger.error("Error adding donation for member ID: " + donation.getMemberId(), e);
            throw e;
        }
    }

    public void updateDonation(Donation donation) throws SQLException {
        String sql = "UPDATE donations SET member_id=?, amount=?, months_covered=?, date=? WHERE transaction_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donation.getMemberId());
            ps.setDouble(2, donation.getAmount());
            ps.setDouble(3, donation.getMonthsCovered());
            ps.setString(4, donation.getDate());
            ps.setInt(5, donation.getId());
            ps.executeUpdate();
            logger.info("Successfully updated donation with ID: " + donation.getId());
        } catch (SQLException e) {
            logger.error("Error updating donation with ID: " + donation.getId(), e);
            throw e;
        }
    }

    public void deleteDonation(int donationId) throws SQLException {
        String sql = "DELETE FROM donations WHERE transaction_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donationId);
            ps.executeUpdate();
            logger.info("Successfully deleted donation with ID: " + donationId);
        } catch (SQLException e) {
            logger.error("Error deleting donation with ID: " + donationId, e);
            throw e;
        }
    }

    public List<Donation> getAllDonations() throws SQLException {
        List<Donation> donations = new ArrayList<>();
        String sql = "SELECT transaction_id, member_id, amount, months_covered, date FROM donations";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Donation donation = new Donation(
                        rs.getInt("transaction_id"),
                        rs.getInt("member_id"),
                        rs.getDouble("amount"),
                        rs.getDouble("months_covered"),
                        rs.getString("date")
                );
                donations.add(donation);
            }
            logger.info("Successfully retrieved all donations.");
        } catch (SQLException e) {
            logger.error("Error retrieving all donations.", e);
            throw e;
        }
        return donations;
    }
    
    public List<Donation> getDonationsByMemberId(int memberId) throws SQLException {
        List<Donation> donations = new ArrayList<>();
        String sql = "SELECT transaction_id, member_id, amount, months_covered, date FROM donations WHERE member_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, memberId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Donation donation = new Donation(
                        rs.getInt("transaction_id"),
                        rs.getInt("member_id"),
                        rs.getDouble("amount"),
                        rs.getDouble("months_covered"),
                        rs.getString("date")
                    );
                    donations.add(donation);
                }
            }
        }
        return donations;
    }
}