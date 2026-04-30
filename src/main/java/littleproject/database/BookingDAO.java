package littleproject.database;

import littleproject.classes.Activity;
import littleproject.classes.Booking;
import littleproject.classes.Member;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public static void save(Booking booking) {
        String sql = "INSERT OR IGNORE INTO bookings (bookingId, memberId, activityId, dateTime) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, booking.getBookingId());
            stmt.setString(2, booking.getMember().getId());
            stmt.setInt(3, booking.getActivity().getId());
            stmt.setString(4, booking.getDateTime());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR saving booking: " + e.getMessage());
        }
    }

    public static List<Booking> loadAll(List<Member> members, List<Activity> activities) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        try (Connection conn = DatabaseManager.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int bookingId = rs.getInt("bookingId");
                String memberId = rs.getString("memberId");
                int activityId = rs.getInt("activityId");
                String dateTime = rs.getString("dateTime");

                Member member = members.stream()
                        .filter(m -> m.getId().equals(memberId))
                        .findFirst().orElse(null);

                Activity activity = activities.stream()
                        .filter(a -> a.getId() == activityId)
                        .findFirst().orElse(null);

                if (member != null && activity != null) {
                    bookings.add(new Booking(bookingId, member, activity, dateTime));
                }
            }
        } catch (SQLException e) {
            System.out.println("ERROR loading bookings: " + e.getMessage());
        }
        return bookings;
    }

    public static void delete(int bookingId) {
        String sql = "DELETE FROM bookings WHERE bookingId = ?";
        try (Connection conn = DatabaseManager.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR deleting booking: " + e.getMessage());
        }
    }

    public static void deleteByActivityId(int activityId) {
        String sql = "DELETE FROM bookings WHERE activityId = ?";
        try (Connection conn = DatabaseManager.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, activityId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR deleting bookings for activity: " + e.getMessage());
        }
    }
}