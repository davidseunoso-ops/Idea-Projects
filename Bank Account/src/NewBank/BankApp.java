
package NewBank;

import java.util.Scanner;

public class BankApp {

    static Scanner input = new Scanner(System.in);
    static Bank bank = new Bank();

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 6) {

            String menu = """
                    >>>>>>>>> BANK APP <<<<<<<<<
                        1.  Create Account
                        2.  Deposit
                        3.  Withdraw
                        4.  Check Balance
                        5.  Change Pin
                        6.  Exit
                    """;
            System.out.println(menu);

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1 -> createAccount();

                case 2 -> depositMoney();

                case 3 -> withdrawMoney();

                case 4 -> checkBalance();

                case 5 -> changePin();

                case 6 -> System.out.println("Thank you for banking with us.");

                default -> System.out.println("Invalid choice.");
            }
        }
    }

    public static void createAccount() {

        try {
            input.nextLine();

            System.out.print("Enter your name: ");
            String name = input.nextLine();

            System.out.print("Enter account number: ");
            int accountNumber = input.nextInt();

            System.out.print("Create your PIN: ");
            String pin = input.next();

            bank.createAccount(name, accountNumber, pin);

            System.out.println("Account created successfully.");

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (java.util.InputMismatchException exception) {
            System.out.println("Invalid input.");
            input.nextLine();
        }
    }

    public static void depositMoney() {

        try {
            System.out.print("Enter account number: ");
            int accountNumber = input.nextInt();

            System.out.print("Enter amount to deposit: ");
            int amount = input.nextInt();

            bank.deposit(accountNumber, amount);

            System.out.println("Deposit successful.");

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (java.util.InputMismatchException exception) {
            System.out.println("Invalid input.");
            input.nextLine();
        }
    }

    public static void withdrawMoney() {

        try {
            System.out.print("Enter account number: ");
            int accountNumber = input.nextInt();

            System.out.print("Enter amount to withdraw: ");
            int amount = input.nextInt();

            bank.withdraw(accountNumber, amount);

            System.out.println("Withdrawal successful.");

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (java.util.InputMismatchException exception) {
            System.out.println("Invalid input.");
            input.nextLine();
        }
    }

    public static void checkBalance() {

        try {
            System.out.print("Enter account number: ");
            int accountNumber = input.nextInt();

            Account account = bank.findAccount(accountNumber);

            System.out.println("Account Name: " + account.getName());
            System.out.println("Account Balance: " + account.getBalance());

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (java.util.InputMismatchException exception) {
            System.out.println("Invalid input.");
            input.nextLine();
        }
    }

    public static void changePin() {

        try {
            System.out.print("Enter account number: ");
            int accountNumber = input.nextInt();

            Account account = bank.findAccount(accountNumber);

            System.out.print("Enter old PIN: ");
            String oldPin = input.next();

            System.out.print("Enter new PIN: ");
            String newPin = input.next();

            account.changePin(oldPin, newPin);

            System.out.println("PIN changed successfully.");

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (java.util.InputMismatchException exception) {
            System.out.println("Invalid input.");
            input.nextLine();
        }
    }
}
