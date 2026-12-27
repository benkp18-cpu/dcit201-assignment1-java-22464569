// Name: Ben Kpodo
// Student ID: 22464569
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0241234567",
                "Your account has been credited successfully. Thank you for using our service."
        );

        Notification email = new EmailNotification(
                "student@example.com",
                "This is an email notification."
        );

        Notification push = new PushNotification(
                "tok_123456789",
                "You have received a new notification."
        );

        Notification invalidSms = new SmsNotification(
                "1234567890",
                "This message has an invalid recipient."
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

String longMessage = "This is a longer SMS message used to test "
        + "the notification system and its SMS charging mechanism "
        + "when the message exceeds one hundred and sixty characters. "
        + "Please check the details carefully before proceeding.";

        Notification longSms = new SmsNotification(
                "0201234567",
                longMessage
        );

        service.add(longSms);

        System.out.println("SENDING NOTIFICATIONS");
        System.out.println("--------------------------------");

        double totalCost = service.sendAll();

        System.out.println("--------------------------------");
        System.out.printf("Total Notification Cost: GHS %.2f%n", totalCost);

        System.out.println();
        System.out.println("SCHEDULING NOTIFICATIONS");
        System.out.println("--------------------------------");

        service.scheduleAll("2026-12-28 10:00");
    }
}
