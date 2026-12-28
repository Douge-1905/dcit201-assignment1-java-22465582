// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

// This class only knows about Notification and Schedulable, never about
// SMS, email or push specifically. That is the point of abstraction.
public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    // Prints each result and returns the total cost of the valid notifications.
    public double sendAll() {
        double totalCost = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }
        return totalCost;
    }

    // Schedules only the valid notifications that are Schedulable.
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (!n.isValidRecipient()) {
                System.out.println("Skipped [" + n.getChannel() + "] " + n.getRecipient() + ": invalid recipient");
            } else if (n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            } else {
                System.out.println("Skipped [" + n.getChannel() + "] " + n.getRecipient() + ": cannot be scheduled");
            }
        }
    }
}
