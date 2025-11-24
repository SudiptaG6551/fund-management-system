package dao;

import model.Member;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MemberDAO {
    private static final Logger logger = LogManager.getLogger(MemberDAO.class);

    public void addMember(Member member) throws SQLException {
        String sql = "INSERT INTO members (name, contact, contribution) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, member.getName());
            ps.setString(2, member.getContact());
            ps.setDouble(3, member.getContribution());
            ps.executeUpdate();
            logger.info("Successfully added new member: " + member.getName());
        } catch (SQLException e) {
            logger.error("Error adding member: " + member.getName(), e);
            throw e;
        }
    }

    public void updateMember(Member member) throws SQLException {
        String sql = "UPDATE members SET name=?, contact=?, contribution=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, member.getName());
            ps.setString(2, member.getContact());
            ps.setDouble(3, member.getContribution());
            ps.setInt(4, member.getId());
            ps.executeUpdate();
            logger.info("Successfully updated member with ID: " + member.getId());
        } catch (SQLException e) {
            logger.error("Error updating member with ID: " + member.getId(), e);
            throw e;
        }
    }

    public void deleteMember(int id) throws SQLException {
        String sql = "DELETE FROM members WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            logger.info("Successfully deleted member with ID: " + id);
        } catch (SQLException e) {
            logger.error("Error deleting member with ID: " + id, e);
            throw e;
        }
    }

    public List<Member> getAllMembers() throws SQLException {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                members.add(new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("contact"),
                        rs.getDouble("contribution")
                ));
            }
            logger.info("Successfully retrieved all members from the database.");
        } catch (SQLException e) {
            logger.error("Error retrieving all members.", e);
            throw e;
        }
        return members;
    }
    
    // --- NEW: Method to get a member by ID ---
    public Member getMemberById(int id) throws SQLException {
        String sql = "SELECT * FROM members WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Member(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("contact"),
                        rs.getDouble("contribution")
                    );
                }
            }
        }
        return null; // Return null if member is not found
    }

    public List<Member> searchMembers(String name, double contribution) throws SQLException {
        List<Member> members = new ArrayList<>();
        
        StringBuilder sqlBuilder = new StringBuilder("SELECT * FROM members WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (!name.isEmpty()) {
            sqlBuilder.append(" AND name LIKE ?");
            params.add("%" + name + "%");
        }
        
        if (contribution != -1) {
            sqlBuilder.append(" AND contribution = ?");
            params.add(contribution);
        }
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlBuilder.toString())) {
            
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) {
                    ps.setString(i + 1, (String) param);
                } else if (param instanceof Double) {
                    ps.setDouble(i + 1, (Double) param);
                }
            }
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    members.add(new Member(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("contact"),
                            rs.getDouble("contribution")
                    ));
                }
            }
        }
        logger.info("Search query executed successfully.");
        return members;
    }
}