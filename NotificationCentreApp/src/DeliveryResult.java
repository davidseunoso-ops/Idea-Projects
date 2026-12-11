public class DeliveryResult {

    private DeliveryStatus status;
    private String feedback;

    public DeliveryResult(DeliveryStatus status, String feedback) {
        this.status = status;
        this.feedback = feedback;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public String getFeedback() {
        return feedback;
    }
}

