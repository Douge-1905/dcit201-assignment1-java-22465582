// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 4: Abstraction

// Not Schedulable: push notifications can only be sent immediately.
public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    // Device token must start with tok_ and be at least 12 characters long
    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token != null && token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0; // push notifications are free
    }
}
