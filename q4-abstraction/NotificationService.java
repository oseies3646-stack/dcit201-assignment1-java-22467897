/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 4: Abstraction (Student Notification Service)
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NotificationService {

    // Depends only on the general idea of a Notification, not on any channel.
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        if (n != null) {
            notifications.add(n);
        }
    }

    /** Prints each result and returns the total cost of the valid notifications. */
    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    /** Schedules only valid notifications that are Schedulable. Returns how many were scheduled. */
    public int scheduleAll(String dateTime) {
        int count = 0;
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
                count++;
            } else {
                System.out.println("Skipped " + n.getChannel() + " to " + n.getRecipient()
                        + (n.isValidRecipient() ? " (not schedulable)" : " (invalid recipient)"));
            }
        }
        return count;
    }
}
