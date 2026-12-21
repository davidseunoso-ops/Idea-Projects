import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NotificationTest {

    @Test
    public void testThatNotification_CanBeSentThroughSMS() {
        Notification notification = new Notification(
                "09161087333",
                "Hello, have a nice day!",
                NotificationChannel.SMS
        );
        Assertions.assertEquals(NotificationChannel.SMS, notification.getChannel());
    }

    @Test
    public void testThatNotification_CanBeSentThroughEMAIL() {
        Notification notification = new Notification(
                "davidseunoso@gmail.com",
                "Good evening, your goods has been delivered. Thanks for shopping with us",
                NotificationChannel.EMAIL
        );
        Assertions.assertEquals(NotificationChannel.EMAIL, notification.getChannel());
    }

    @Test
    public void testThatNotification_CanBeSentThroughPUSH_NOTIFICATION() {
        Notification notification = new Notification(
                "user_2234",
                "Good evening, see you soon",
                NotificationChannel.PUSH_NOTIFICATION
        );
        Assertions.assertEquals(NotificationChannel.PUSH_NOTIFICATION, notification.getChannel());
    }

    @Test
    public void testThatNotification_StoresRecipient() {
        Notification notification = new Notification(
                "09161087333",
                "Hello, have a nice day!",
                NotificationChannel.SMS
        );
        Assertions.assertEquals("09161087333", notification.getRecipient());
    }

    @Test
    public void testThatNotification_StoresMessage() {
        Notification notification = new Notification(
                "09161087333",
                "Good evening, your goods has been delivered. Thanks for shopping with us",
                NotificationChannel.EMAIL
        );
        Assertions.assertEquals("Good evening, your goods has been delivered. Thanks for shopping with us", notification.getMessage());
    }
}
