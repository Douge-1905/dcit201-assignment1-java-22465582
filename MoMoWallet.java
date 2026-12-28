// Name: Opoku Sampene Douglas | Student ID: 22465582 | Question 1: Encapsulation

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    // All fields are private: they can only be changed through the methods below.
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // "0" followed by exactly 9 more digits = 10 digits starting with 0
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number: must be 10 digits starting with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("Invalid PIN: must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // Private helper: only this class needs to check PIN format.
    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false; // wrong PIN
        }
        if (amount <= 0) {
            return false; // invalid amount
        }
        if (amount > balance) {
            return false; // not enough money
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false; // would break the daily limit
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    // Uses withdraw() so the PIN, balance and daily limit rules all apply to transfers.
    // The sender's withdraw() counts one transaction for the sender, and the
    // receiver's deposit() counts one transaction for the receiver.
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount); // cannot fail: amount > 0 was already checked by withdraw()
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // Getters only. There is deliberately no setBalance() and no getPin().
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

    // 0241234567 -> 024****567
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}
