/*
 * Name: Samuel Osei
 * Student ID: 22467897
 * Question 4: Abstraction (Student Notification Service) - test program
 */
public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // One long SMS: 321 characters -> 3 parts -> GHS 0.15
        String longText = "Dear student, the end of semester examination timetable has been released. "
                + "Please check the faculty notice board and the student portal for your venues and times. "
                + "Remember to bring your student ID card and arrive at least thirty minutes early. "
                + "Late arrivals will not be given extra time. Good luck with your preparations.";

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));   // valid, short
        service.add(new SmsNotification("0551112222", longText));                        // valid, long
        service.add(new SmsNotification("12345", "This one has a bad number."));        // invalid
        service.add(new EmailNotification("student@ug.edu.gh", "Your results are ready."));
        service.add(new EmailNotification("student-at-ug", "Bad email address."));       // invalid
        service.add(new PushNotification("tok_abc123xyz789", "Class moved to Room 4."));
        service.add(new PushNotification("tok_short", "Token too short."));              // invalid

        System.out.println("Long SMS length: " + longText.length() + " characters");

        System.out.println("\n=== sendAll() ===");
        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", total);

        System.out.println("\n=== scheduleAll(\"2026-12-22 08:00\") ===");
        int scheduled = service.scheduleAll("2026-12-22 08:00");
        System.out.println("Scheduled: " + scheduled);
    }
}
