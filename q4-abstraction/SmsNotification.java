/*
* Name: Samuel Osei
 * Student ID: 22467897
 * Question 4: Abstraction (Student Notification Service)
 */
public class SmsNotification extends Notification implements Schedulable {

    private static final int CHARS_PER_SMS = 160;
    private static final double COST_PER_SMS = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Overridew
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    // GHS 0.05 for every 160 characters or part of 160 (an empty message still uses one SMS).
    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = length / CHARS_PER_SMS;
        if (length % CHARS_PER_SMS != 0) {
            parts++;
        }
        if (parts == 0) {
            parts = 1;
        }
        return parts * COST_PER_SMS;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
 