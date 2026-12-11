import java.util.Map;

public class NotificationCentre {

    private Map<NotificationChannel, NotificationSender> senders = Map.of(
        NotificationChannel.SMS, new SMSService(),
        NotificationChannel.EMAIL, new EmailService(),
        NotificationChannel.PUSH_NOTIFICATION, new PushService()
    );

    public DeliveryResult sendNotification(Notification notification) {
        NotificationChannel channel = notification.getChannel();

        NotificationSender sender = senders.get(channel);

        return sender.send(notification);
    }
}
