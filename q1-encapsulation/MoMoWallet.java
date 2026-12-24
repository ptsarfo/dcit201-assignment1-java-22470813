/*
 * Name: Prince Theophilus Sarfo
 * Student ID: 22470813
 * Question 1: Encapsulation - MoMoWallet
 */
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("Phone number must be 10 digits and must start with a 0");
        }
        for (int i = 0; i < phoneNumber.length(); i++) {
            if (!Character.isDigit(phoneNumber.charAt(i))) {
                throw new IllegalArgumentException("Phone number must contain only digits");
            }
        }
        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("Pin's length must be exactly four digits");
        }
        for (int i = 0; i < pin.length(); i++) {
            if (!Character.isDigit(pin.charAt(i))) {
                throw new IllegalArgumentException("Pin must contain only digits");
            }
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;

    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        } else {
            balance = amount + balance;
            transactionCount = transactionCount + 1;
            return true;
        }
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        } else {
            balance = balance - amount;
            withdrawnToday = withdrawnToday + amount;
            transactionCount = transactionCount + 1;
            return true;
        }
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }

        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin) || newPin == null || newPin.length() != 4) {
            return false;
        }
        for (int i = 0; i < newPin.length(); i++) {
            if (!Character.isDigit(newPin.charAt(i))) {
                return false;
            }
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }

}
