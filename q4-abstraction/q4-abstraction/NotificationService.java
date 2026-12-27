// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:4 Abstraction


import java.util.ArrayList;
import java.util.List;


public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();


    public NotificationService() {
        this.notifications = new ArrayList<>();
    }

    public void addNotification(Notification notification) {
        notifications.add(notification);
    }

    public void sendAll() {
        for (Notification notification : notifications) {
            System.out.println(notification.send());
            System.out.println("----------------------------------------------------------------------------------------------------------");
        }
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification instanceof Schedulable) {
                Schedulable scheduled = (Schedulable) notification;
                System.out.println(scheduled.schedule(dateTime));
            }
        
        }



    }
      
}
