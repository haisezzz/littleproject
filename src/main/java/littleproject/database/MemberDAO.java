package littleproject.database;

import littleproject.classes.Member;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    public static void save(Member member) {
        String sql = "INSERT OR IGNORE INTO members (id, name, email, age) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, member.getId());
            stmt.setString(2, member.getName());
            stmt.setString(3, member.getEmail());
            stmt.setInt(4, member.getAge());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR saving member: " + e.getMessage());
        }
    }

    public static List<Member> loadAll() {
        List<Member> members = new ArrayList<>();
        String sql = "SELECT * FROM members";
        try (Connection conn = DatabaseManager.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                members.add(new Member(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age")
                ));
            }
        } catch (SQLException e) {
            System.out.println("ERROR loading members: " + e.getMessage());
        }
        return members;
    }

    public static void delete(String id) {
        String sql = "DELETE FROM members WHERE id = ?";
        try (Connection conn = DatabaseManager.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR deleting member: " + e.getMessage());
        }
    }
}