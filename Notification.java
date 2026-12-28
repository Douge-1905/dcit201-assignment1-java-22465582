// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel must say how these work. There is no body here.
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: every channel sends in exactly the same format; subclasses cannot change it.
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "] invalid recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return String.format("SENT [%s] to %s: \"%s\" (cost GHS %.2f)",
                getChannel(), recipient, preview, getCost());
    }
}
