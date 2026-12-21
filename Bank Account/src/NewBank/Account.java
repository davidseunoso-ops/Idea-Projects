
package NewBank;

public class Account {

    private String name;
    private int accountNumber;
    private int balance;
    private String pin;

    public Account() {
        balance = 0;
    }

    public Account(String name, int accountNumber, String pin, int balance) {

        if (name == null || name.equals("")) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Invalid account number.");
        }

        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("PIN must be 4 characters.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Invalid balance.");
        }

        this.name = name;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public void deposit(int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException("Invalid deposit amount.");
        }

        balance += amount;
    }

    public void withdraw(int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount.");
        }

        if (amount <= balance) {
            balance -= amount;
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public void setPin(String pin) {

        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("PIN must be 4 characters.");
        }

        this.pin = pin;
    }

    public boolean validatePin(String pin) {
        return this.pin != null && this.pin.equals(pin);
    }

    public void changePin(String oldPin, String newPin) {

        if (validatePin(oldPin)) {
            setPin(newPin);
        }
    }

    public String getPin() {
        return pin;
    }
}
