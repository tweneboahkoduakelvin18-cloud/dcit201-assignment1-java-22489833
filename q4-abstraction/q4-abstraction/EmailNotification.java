// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:4 Abstraction

public class EmailNotification extends Notification implements Schedulable {
    
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
       int atposition = getRecipient().indexOf("@");
       int dotposition = getRecipient().lastIndexOf(".",atposition);
         return atposition > 0 && dotposition > atposition + 1 && dotposition < getRecipient().length() - 1;
    }

    @Override
    public double getCost() {
      return 0.00;
    }
    
    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
    
}
