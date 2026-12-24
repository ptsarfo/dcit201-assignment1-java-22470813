/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 4: Abstraction - Notification
 */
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
            return "FAILED (" + getChannel() + "): Invalid recipient " + getRecipient();
        }

        String preview = getMessage();
        if (getMessage().length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return getChannel() + " to " + getRecipient() + ": " + preview + " | cost GHS " + getCost();
    }
}
