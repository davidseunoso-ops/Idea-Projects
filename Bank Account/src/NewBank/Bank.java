
package NewBank;

import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

    public void createAccount(String name, int accountNumber, String pin) {

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                throw new IllegalArgumentException("Account already exists.");
            }
        }

        Account account = new Account(name, accountNumber, pin, 0);

        accounts.add(account);
    }

    public Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }

        throw new IllegalArgumentException("Account not found.");
    }

    public void deposit(int accountNumber, int amount) {

        Account account = findAccount(accountNumber);

        account.deposit(amount);
    }

    public void withdraw(int accountNumber, int amount) {

        Account account = findAccount(accountNumber);

        account.withdraw(amount);
    }

    public void deleteAccount(int accountNumber) {

        Account account = findAccount(accountNumber);

        accounts.remove(account);
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public boolean accountExists(int accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return true;
            }
        }

        return false;
    }
}
