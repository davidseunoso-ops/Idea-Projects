package NewBank;

import java.util.ArrayList;
import java.util.Random;

public class Bank {
    private String name;
    private String branch;
    private ArrayList<Account> accounts = new ArrayList<>();
    private Random random = new Random();

    public int registerAccount(String accountName, int accountPin) {
        int number = random.nextInt(100000, 1000000);
        Account account = new Account(accountName, number, accountPin, 0);
        this.accounts.add(account);
        return number;
    }

    public String depositToAnAccount(int accountNumber, int amount) {
        if (amount <= 0) {
            return "<<<< Invalid amount >>>>";
        }

        Account account = findAccount(accountNumber);
        if (account != null) {
            account.accountDeposit(amount);
            return "<<<< successful >>>>";
        }
        return "<<<< unsuccessful >>>>";
    }

    public String withdraw(int accountNumber, int accountPin, int amount) {
        Account account = findAccount(accountNumber);
        if (account != null && account.getAccountPin() == accountPin) {
            account.withdraw(amount);
            return "<<<< successful >>>>";
        }
        return "<<<< unsuccessful >>>>";
    }

    public String deleteAccount(int accountNumber) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            accounts.remove(account);
            return "<<<< Account deleted successfully >>>>";
        }
        return "<<<< Account not found >>>>";
    }

    public int checkBalance(int accountNumber, int accountPin) {
        Account account = findAccount(accountNumber);
        if (account != null && account.getAccountPin() == accountPin) {
            return account.getBalance();
        }
        return -1;
    }

    private Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }
}
