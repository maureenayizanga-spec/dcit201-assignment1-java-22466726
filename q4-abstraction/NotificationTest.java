// Name: Ayizanga Maureen Anuwe
// Student ID: 22466726
// Question: 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume Monday."));
        service.add(new SmsNotification("0209876543", "Lectures resume Monday. ".repeat(10)));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "Quiz at 2pm today."));
        service.add(new EmailNotification("wrong-address", "Hello"));

service.add(new SmsNotification("12345", "Hello"));
service.add(new PushNotification("abc", "Hello"));
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}