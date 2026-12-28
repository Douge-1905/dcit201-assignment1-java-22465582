// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {
    public static final int CHARS_PER_SMS = 160;
    public static final double COST_PER_SMS = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    // 10 digits starting with 0
    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    // GHS 0.05 for every 160 characters or part of 160.
    // (length + 159) / 160 rounds up with integer division: 160 -> 1, 161 -> 2.
    @Override
    public double getCost() {
        int parts = (getMessage().length() + CHARS_PER_SMS - 1) / CHARS_PER_SMS;
        return parts * COST_PER_SMS;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
