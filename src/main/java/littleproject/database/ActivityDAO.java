package littleproject.database;

import littleproject.classes.Activity;
import littleproject.classes.activities.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActivityDAO {

    public static void save(Activity activity) {
        String sql = "INSERT OR IGNORE INTO activities (id, type, name, maxPpl, price, date) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, activity.getId());
            stmt.setString(2, activity.getClass().getSimpleName());
            stmt.setString(3, activity.getActName());
            stmt.setInt(4, activity.getMaxPpl());
            stmt.setDouble(5, activity.getPrice());
            stmt.setString(6, activity.getDate());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR saving activity: " + e.getMessage());
        }
    }

    public static List<Activity> loadAll() {
        List<Activity> activities = new ArrayList<>();
        String sql = "SELECT * FROM activities";
        try (Connection conn = DatabaseManager.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String type = rs.getString("type");
                String name = rs.getString("name");
                int maxPpl = rs.getInt("maxPpl");
                String date = rs.getString("date");

                Activity a = switch (type) {
                    case "YogaAct" -> new YogaAct(id, name, maxPpl, date);
                    case "SwimmingAct" -> new SwimmingAct(id, name, maxPpl, date);
                    case "ClimbingAct" -> new ClimbingAct(id, name, maxPpl, date);
                    default -> null;
                };

                if (a != null) activities.add(a);
            }
        } catch (SQLException e) {
            System.out.println("ERROR loading activities: " + e.getMessage());
        }
        return activities;
    }

    public static void delete(int id) {
        String sql = "DELETE FROM activities WHERE id = ?";
        try (Connection conn = DatabaseManager.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR deleting activity: " + e.getMessage());
        }
    }
}