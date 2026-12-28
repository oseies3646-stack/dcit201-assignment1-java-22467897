/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 4: Abstraction (Student Notification Service)
 */
public class PushNotification extends Notification {

    private static final String TOKEN_PREFIX = "tok_";
    private static final int MIN_TOKEN_LENGTH = 12;

    public PushNotification(String deviceToken, String message) {
        super(deviceToken, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.startsWith(TOKEN_PREFIX) && r.length() >= MIN_TOKEN_LENGTH;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
