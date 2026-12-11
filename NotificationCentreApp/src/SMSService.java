public class SMSService implements NotificationSender {

    @Override
    public DeliveryResult send(Notification notification) {

        DeliveryResult successfulResult = new DeliveryResult(
            DeliveryStatus.SUCCESS,
            "SMS sent successfully"
        );
        return successfulResult;
    }
}
