public class OrderNotifier {
    private final EmailNotifier email = new EmailNotification();

    public void sendConfirmation(Order order) {
        email.sendEmail("Order confirmed: " + order.getId());
    }
}
