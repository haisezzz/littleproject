package littleproject.classes;

import java.util.ArrayList;
import java.util.List;
import littleproject.exceptions.ActivityFullException;
import littleproject.interfaces.Bookable;

public abstract class Activity implements Bookable {
    private int id;
    private double price;
    private String name;
    private int maxPpl;
    private String date;
    private List<Member> participants = new ArrayList<>();

    public Activity(int id, String name, int maxPpl, double price, String date) {
        this.id = id;
        this.name = name;
        this.maxPpl = maxPpl;
        this.price = price;
        this.date = date; 
    }

    public abstract String getDescription();

    public void displayBasicInfo() {
    System.out.println("[" + id + "] " + name + " (" + date + ") - Price: " + price + " DKK | Capacity: " + participants.size() + "/" + maxPpl);
}


    public int getId() { return id; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getActName() { return name; }
    
    public String getDate() { return date; }
    public List<Member> getParticipants() { return participants; }

    public void setActName(String name) {
        if (name != null && name.length() >= 2) {
            this.name = name;
        } else {
            System.out.println("Error: Name too short.");
        }
    }

    public int getMaxPpl() { return maxPpl; }
    public void setMaxPpl(int maxPpl) { this.maxPpl = maxPpl; }

    public abstract void performActivity();

    public void addMember(Member member) {
        this.participants.add(member);
    }

    public boolean isFull() {
        return participants.size() >= maxPpl;
    }

    @Override
    public String toString() {
        return "Activity #" + id + ": " + name + " | Date: " + date + " | Price: " + price + " | Capacity: " + participants.size() + "/" + maxPpl;
    }

    @Override
    public boolean bookMember(Member member) throws ActivityFullException {
        if (participants.contains(member)) {
            throw new ActivityFullException("Member is already booked for this activity!");
        }
        if (participants.size() >= maxPpl) {
            throw new ActivityFullException("Activity is full!");
        }
        participants.add(member);
        return true;
    }

    @Override
    public boolean cancelMember(Member member) {
        return participants.remove(member);
    }
}