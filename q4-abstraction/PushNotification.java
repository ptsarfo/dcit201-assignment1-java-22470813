/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 4: Abstraction - PushNotification
 */
public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_") && getRecipient().length() >= 12;
    }
}
