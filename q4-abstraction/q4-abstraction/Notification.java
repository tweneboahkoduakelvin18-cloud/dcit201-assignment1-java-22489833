// NAME:KELVIN TWENEBOAH KODUA AYIMADU
// ID:22489833
// QUESTION:4 Abstraction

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
public abstract String getChannel();
public abstract boolean isValidRecipient();
public abstract double getCost();

public final String send() {
    if (!isValidRecipient()) {
        return "Invalid recipient";
    }
    String displayMessage = getMessage();
    if (displayMessage.length() > 30) {
        displayMessage = displayMessage.substring(0, 30) + "...";
    }
    return "Channel: " + getChannel() + ", Recipient: " + getRecipient() + ", Message: " + displayMessage + ", Cost: GHS " + getCost();
}




}
