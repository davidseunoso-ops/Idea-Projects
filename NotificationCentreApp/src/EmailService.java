public class EmailService implements NotificationSender {

    @Override
    public DeliveryResult send(Notification notification) {
            DeliveryResult successfulResult = new DeliveryResult(
                    DeliveryStatus.SUCCESS,
                    "EMAIL sent successfully"
            );
            return successfulResult;
    }
}
