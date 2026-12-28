/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 4: Abstraction (Student Notification Service)
 */
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    // Valid: an @ with at least one character before it and a . somewhere after it
    // (with something between the @ and the dot, and something after the dot).
    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int at = r.indexOf('@');
        int dot = r.lastIndexOf('.');
        return at > 0 && dot > at + 1 && dot < r.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
