public class PushService implements NotificationSender {

    @Override
    public DeliveryResult send(Notification notification) {
        DeliveryResult successfulResult = new DeliveryResult(
                DeliveryStatus.SUCCESS,
                "Push Notification sent successfully"
        );
        return successfulResult;
    }
}