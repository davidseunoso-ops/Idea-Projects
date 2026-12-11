public class Notification {

    private String recipient;
    private String message;
    private NotificationChannel channel;

    public Notification(String recipient, String message, NotificationChannel channel) {
        this.recipient = recipient;
        this.message = message;
        this.channel = channel;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public NotificationChannel getChannel() {
        return channel;
    }
}
