public class Main {
    public static void main(String[] args) {
        OrderProcessor emailOrder = new OrderProcessor(new EmailChannel());
        emailOrder.completeOrder("101", "youremail");

        OrderProcessor smsOrder = new OrderProcessor(new SmsChannel());
        smsOrder.completeOrder("102", "+1-555-0199");
    }
}