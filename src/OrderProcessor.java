public class OrderProcessor {
    private final NotificationChannel channel;

    public OrderProcessor(NotificationChannel channel) {
        this.channel = channel;
    }

    public void completeOrder(String orderId, String customerContact) {
        String message = "Order #" + orderId + " has been confirmed.";
        channel.send(customerContact, message);
    }
}