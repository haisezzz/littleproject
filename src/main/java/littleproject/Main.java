package littleproject;

import littleproject.classes.*;
import littleproject.classes.activities.*;
import littleproject.database.ActivityDAO;
import littleproject.database.BookingDAO;
import littleproject.database.DatabaseManager;
import littleproject.database.MemberDAO;
import littleproject.exceptions.ActivityFullException;
import java.util.*;

public class Main {
    private static Repository<Member> memberRepo = new Repository<>();
    private static Repository<Activity> activityRepo = new Repository<>();
    private static Repository<Booking> bookingRepo = new Repository<>();
    
    private static Scanner scanner = new Scanner(System.in);
    private static int bookingCounter = 1;

    public static void main(String[] args) {
        DatabaseManager.initialize();
        loadData();

        boolean running = true;

        while (running) {
            System.out.println("\n--- LEISURE CENTER MANAGEMENT SYSTEM ---");
            System.out.println("1. Register Member");
            System.out.println("2. Create Activity");
            System.out.println("3. View All Members");
            System.out.println("4. View All Activities");
            System.out.println("5. Delete Activity");
            System.out.println("6. Create New Booking");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Search (Members/Activities)");
            System.out.println("9. Exit");
            System.out.print("Action: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1: createMember(); break;
                case 2: createActivity(); break;
                case 3: showMembers(); break;
                case 4: showActivities(); break;
                case 5: deleteActivity(); break;
                case 6: createBooking(); break;
                case 7: cancelBooking(); break;
                case 8: search(); break;
                case 9: running = false; break;
                default: System.out.println("Option not recognized.");
            }
        }
        System.out.println("System closed. Have a nice day!");
    }

    private static void createMember() {
        System.out.println("\n--- Registering New Member ---");

        String name = "";
        while (name.isEmpty()) {
            System.out.print("Name: ");
            String input = scanner.nextLine();
            if (isValidName(input)) {
                name = input;
            } else {
                System.out.println(">> INVALID: Name can only contain letters, spaces, hyphens and apostrophes.");
            }
        }

        String email = "";
        while (email.isEmpty()) {
            System.out.print("Email: ");
            String input = scanner.nextLine();
            if (isValidEmail(input)) {
                email = input;
            } else {
                System.out.println(">> INVALID: Please enter a valid email (e.g. john@example.com).");
            }
        }

        int age = -1;
        while (age == -1) {
            try {
                System.out.print("Enter Age: ");
                int tempAge = Integer.parseInt(scanner.nextLine());
                if (tempAge <= 0 || tempAge > 120) {
                    System.out.println(">> INVALID DATA: Age must be between 1 and 120.");
                } else {
                    age = tempAge; 
                }
            } catch (NumberFormatException e) {
                System.out.println(">> ERROR: Age must be a number.");
            }
        }

        Member newMember = new Member(name, email, age);
        memberRepo.add(newMember);
        MemberDAO.save(newMember);
        System.out.println("\nSUCCESS: " + name + " registered with ID " + newMember.getId() + "!");
    }

    private static void createActivity() {
        System.out.println("\n--- Create New Activity ---");

        String yogaDesc = new YogaAct(0, "Yoga", 0, "").getDescription();
        String swimDesc = new SwimmingAct(0, "Swimming", 0, "").getDescription();
        String climbDesc = new ClimbingAct(0, "Climbing", 0, "").getDescription();

        double yogaPrice = new YogaAct(0, "Yoga", 0, "").getPrice();
        double swimPrice = new SwimmingAct(0, "Swimming", 0, "").getPrice();
        double climbPrice = new ClimbingAct(0, "Climbing", 0, "").getPrice();

        System.out.println("1. Yoga     | " + yogaPrice + " DKK | " + yogaDesc);
        System.out.println("2. Swimming | " + swimPrice + " DKK | " + swimDesc);
        System.out.println("3. Climbing | " + climbPrice + " DKK | " + climbDesc);

        int type = -1;
        while (type == -1) {
            System.out.print("\nSelect Category: ");
            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input >= 1 && input <= 3) {
                    type = input;
                } else {
                    System.out.println(">> INVALID: Please select 1, 2 or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println(">> ERROR: Please enter a number.");
            }
        }

        String date = "";
        while (date.isEmpty()) {
            System.out.print("Enter Date/Time (dd-mm-yyyy): ");
            String input = scanner.nextLine();
            if (isValidDate(input)) {
                date = input;
            } else {
                System.out.println(">> INVALID: Please use the format dd-mm-yyyy (e.g. 15-06-2025).");
            }
        }

        int max = -1;
        while (max == -1) {
            System.out.print("Max Capacity: ");
            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input > 0) {
                    max = input;
                } else {
                System.out.println(">> INVALID: Capacity must be greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println(">> ERROR: Please enter a number.");
            }
        }

        int id = activityRepo.getCount() + 1;

        Activity newActivity = null;
        if (type == 1) newActivity = new YogaAct(id, "Yoga", max, date);
        else if (type == 2) newActivity = new SwimmingAct(id, "Swimming", max, date);
        else if (type == 3) newActivity = new ClimbingAct(id, "Climbing", max, date);

        activityRepo.add(newActivity);
        ActivityDAO.save(newActivity);
        System.out.println("SUCCESS: Activity scheduled!");
    }

    private static void showMembers() {
        List<Member> members = memberRepo.getAll();
        if (members.isEmpty()) System.out.println("No members found.");
        for (Member m : members) System.out.println(m);
    }

    private static void showActivities() {
        List<Activity> activities = activityRepo.getAll();
        if (activities.isEmpty()) System.out.println("No activities available.");
        for (Activity a : activities) {
            a.displayBasicInfo();
        }
    }

    private static void deleteActivity() {
        List<Activity> activities = activityRepo.getAll();
        if (activities.isEmpty()) {
            System.out.println("No activities to delete.");
            return;
        }

        for (Activity a : activities) a.displayBasicInfo();

        System.out.print("Enter Activity ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        Activity toDelete = findActivityById(id);

        if (toDelete == null) {
            System.out.println("Activity ID not found.");
            return;
        }

        if (!toDelete.getParticipants().isEmpty()) {
            System.out.println("WARNING: This activity has " + toDelete.getParticipants().size() + " participant(s) booked. Deleting will cancel their bookings.");
            System.out.print("Are you sure? (yes/no): ");
            String confirm = scanner.nextLine();
            if (!confirm.equalsIgnoreCase("yes") && !confirm.equalsIgnoreCase("y")) {
                System.out.println("Deletion cancelled.");
                return;
            }
        }

        BookingDAO.deleteByActivityId(id);
        bookingRepo.getAll().removeIf(b -> b.getActivity().getId() == id);
        activities.remove(toDelete);
        ActivityDAO.delete(id);
        System.out.println("Activity deleted and all associated bookings cancelled.");
    }


    private static void createBooking() {
        if (memberRepo.getCount() == 0 || activityRepo.getCount() == 0) {
            System.out.println("Error: Register members and activities first.");
            return;
        }
    
        try {
            System.out.print("Member ID: ");
            String mid = scanner.nextLine();
            System.out.print("Activity ID: ");
            int aid = Integer.parseInt(scanner.nextLine());

            Member m = findMemberById(mid);
            Activity a = findActivityById(aid);

            if (m != null && a != null) {
                a.bookMember(m);
                Booking newBooking = new Booking(bookingCounter++, m, a);
                bookingRepo.add(newBooking);
                BookingDAO.save(newBooking);
                System.out.println("Booking confirmed!");
            } else {
                System.out.println("Error: Matching ID not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Please enter numeric IDs.");
        } catch (ActivityFullException e) {
            System.out.println("BOOKING FAILED: " + e.getMessage());
        }
    }

    private static void cancelBooking() {
        List<Booking> bookings = bookingRepo.getAll();
        if (bookings.isEmpty()) {
            System.out.println("No bookings to cancel.");
            return;
        }
        for (Booking b : bookings) System.out.println(b);

        System.out.print("Enter Booking ID to remove: ");
        int id = Integer.parseInt(scanner.nextLine());

        Booking toCancel = null;
        for (Booking b : bookings) {
            if (b.getBookingId() == id) {
                toCancel = b;
                break;
            }
        }

        if (toCancel != null) {
            toCancel.getActivity().cancelMember(toCancel.getMember());
            bookings.remove(toCancel);
            BookingDAO.delete(toCancel.getBookingId());
            System.out.println("Booking " + id + " has been cancelled.");
        } else {
            System.out.println("Booking ID not found.");
        }
    }

    private static void search() {
        System.out.print("Search for name: ");
        String query = scanner.nextLine().toLowerCase();
        
        System.out.println("\nResults in Members:");
        for (Member m : memberRepo.getAll()) {
            if (m.getName().toLowerCase().contains(query)) System.out.println(" - " + m);
        }
        
        System.out.println("\nResults in Activities:");
        for (Activity a : activityRepo.getAll()) {
            if (a.getActName().toLowerCase().contains(query)) System.out.println(" - " + a);
        }
    }

    private static Member findMemberById(String id) {
        for (Member m : memberRepo.getAll()) if (m.getId().equals(id)) return m;
        return null;
    }

    private static Activity findActivityById(int id) {
        for (Activity a : activityRepo.getAll()) if (a.getId() == id) return a;
        return null;
    }

    private static boolean isValidEmail(String email) {
    return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    private static boolean isValidName(String name) {
    return name.matches("^[a-zA-Z\\s'-]+$");
    }

    private static boolean isValidDate(String date) {
    return date.matches("^(0[1-9]|[12]\\d|3[01])-(0[1-9]|1[0-2])-\\d{4}$");
    }

    private static void loadData() {
        List<Member> members = MemberDAO.loadAll();
        List<Activity> activities = ActivityDAO.loadAll();
        List<Booking> bookings = BookingDAO.loadAll(members, activities);

        members.forEach(memberRepo::add);
        activities.forEach(activityRepo::add);
        bookings.forEach(bookingRepo::add);
    }
}