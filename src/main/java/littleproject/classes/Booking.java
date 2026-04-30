package littleproject.classes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    private int bookingId;
    private Member member;
    private Activity activity;
    private LocalDateTime dateTime;

    public Booking(int bookingId, Member member, Activity activity) {
        this.bookingId = bookingId;
        this.member = member;
        this.activity = activity;
        this.dateTime = LocalDateTime.now();
    }

    public Booking(int bookingId, Member member, Activity activity, String dateTime) {
        this.bookingId = bookingId;
        this.member = member;
        this.activity = activity;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.dateTime = LocalDateTime.parse(dateTime, formatter);
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return dateTime.format(formatter);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Booking ID: %d | Member: %s | Activity: %s | Date: %s",
                bookingId, member.getName(), activity.getActName(), dateTime.format(formatter));
    }

    public Member getMember() { return member; }
    public Activity getActivity() { return activity; }
}