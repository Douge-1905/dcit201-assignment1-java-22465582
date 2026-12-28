// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    // Must contain an @ with a . somewhere after it
    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        if (address == null) {
            return false;
        }
        int at = address.indexOf('@');
        return at != -1 && address.indexOf('.', at + 1) != -1;
    }

    @Override
    public double getCost() {
        return 0.0; // email is free
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
