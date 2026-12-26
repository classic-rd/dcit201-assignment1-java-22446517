// Name: DJANGMATEY RAPHAEL KOFI | Student ID: 22446517 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543", "Reminder: ".repeat(20)));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "New notice from the faculty."));
        service.add(new EmailNotification("kofi.example.com", "This one should fail."));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-11 08:00");
    }
}