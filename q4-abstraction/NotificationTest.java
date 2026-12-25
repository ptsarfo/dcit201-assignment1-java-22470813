
/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 4: Abstraction - NotificationTest
 */
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "DCIT 201 lab moved to Friday 2pm"));
        service.add(new EmailNotification("ama@ug.edu.gh", "Your DCIT 201 assignment grades are now on Sakai"));
        service.add(new PushNotification("tok_ab12cd34ef", "Exam timetable updated"));
        service.add(new EmailNotification("kofi.ug.edu", "Library books due on Monday"));
        service.add(new SmsNotification("0201234567", "Reminder: ".repeat(20)));
        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-10 08:00");
    }
}
