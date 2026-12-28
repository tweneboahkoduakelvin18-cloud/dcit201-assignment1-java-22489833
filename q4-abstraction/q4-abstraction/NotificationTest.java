// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:4 Abstraction


public class NotificationTest {
public static void main(String[] args) {

NotificationService service = new NotificationService();

service.addNotification(new SmsNotification( "0241234567", "Welcome to the University of Ghana."));

service.addNotification(new SmsNotification("0201234567","Welcome to the University of Ghana. " +"This is a longer notification message designed " +"to test the SMS charging system. Every 160 " + "characters or part thereof attracts a charge."));

service.addNotification(new SmsNotification("241234567","This SMS has an invalid recipient."));

service.addNotification(new EmailNotification("student@gmail.com","Your registration has been confirmed."));

service.addNotification(new PushNotification("tok_12345678","You have a new notification."));

System.out.println("===== SENDING NOTIFICATIONS =====");

service.sendAll();

System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

service.scheduleAll("2026-12-28 10:00");


}

}