// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        String longMessage = "Reminder: " + "Assignment 1 is due on Friday. ".repeat(6);

        NotificationService service = new NotificationService();

        // Valid notifications, one of each type
        service.add(new SmsNotification("0241234567", "Your DCIT 201 lecture has moved to room N2."));
        service.add(new SmsNotification("0201112222", longMessage)); // longer than 160 characters
        service.add(new EmailNotification("student@st.ug.edu.gh", "Exam timetable is now available on the portal."));
        service.add(new PushNotification("tok_abc123xyz789", "New grade posted for DCIT 201."));

        // Invalid recipients, one of each type
        service.add(new SmsNotification("12345", "Hello"));
        service.add(new EmailNotification("student.ug.edu.gh", "Hello"));
        service.add(new PushNotification("tok_short", "Hello"));

        System.out.println("Long SMS length: " + longMessage.length() + " characters");
        System.out.println();

        System.out.println("--- sendAll() ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        System.out.println();

        System.out.println("--- scheduleAll() ---");
        service.scheduleAll("2027-01-10 08:00");

        // Notification n = new Notification("0241234567", "Hi");
        // ^ Uncomment this line to see the compiler error: Notification is abstract.
    }
}
