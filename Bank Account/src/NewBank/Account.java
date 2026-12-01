package NewBank;

public class Account {
    private String name;
    private int accountNumber;
    private int balance;
    private String pin;

    public Account(String name, int accountNumber, String pin, int balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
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
        this.pin = pin;
    }

    public boolean validatePin(String pin) {
        return this.pin != null && this.pin.equals(pin);
    }

    public void changePin(String oldPin, String newPin) {
        if (validatePin(oldPin)) {
            this.pin = newPin;
        }
    }

    public String getPin() {
        return pin;
    }
}
