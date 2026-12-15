public class OrderProcessorTest {
    static class MockNotificationChannel implements NotificationChannel {
        String lastRecipient;
        String lastMessage;
        int sendCount = 0;

        @Override
        public void send(String recipient, String message) {
            this.lastRecipient = recipient;
            this.lastMessage = message;
            this.sendCount++;
        }
    }

    public static void main(String[] args) {
        MockNotificationChannel mock = new MockNotificationChannel();
        OrderProcessor processor = new OrderProcessor(mock);

        processor.completeOrder("505", "test@example.com");

        if (mock.sendCount != 1) {
            throw new AssertionError("Expected 1 notification, got " + mock.sendCount);
        }
        if (!"test@example.com".equals(mock.lastRecipient)) {
            throw new AssertionError("Wrong recipient: " + mock.lastRecipient);
        }
        if (!"Order #505 has been confirmed.".equals(mock.lastMessage)) {
            throw new AssertionError("Wrong message: " + mock.lastMessage);
        }

        System.out.println("All tests passed!");
    }
}