package BankService;

import NewBank.Bank;
import java.util.Scanner;

public class BankApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank();
        boolean running = true;

        String message = """
                1. Register
                2. Deposit
                3. Withdraw
                4. Check balance
                5. Delete Account
                6. Exit
                """;

        while (running) {
            System.out.println(message);
            System.out.print("Enter choice: ");
            int userInput = input.nextInt();
            input.nextLine();

            switch (userInput) {
                case 1:
                    System.out.print("Enter Your Name: ");
                    String userName = input.nextLine();

                    System.out.print("Enter Your Pin: ");
                    int userPin = input.nextInt();
                    input.nextLine();

                    int registeredAccountNumber = bank.registerAccount(userName, userPin);
                    System.out.println("Account created! Your account number is: " + registeredAccountNumber);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int depositAccount = input.nextInt();

                    System.out.print("Enter Amount to Deposit: ");
                    int depositAmount = input.nextInt();
                    input.nextLine();

                    System.out.println(bank.depositToAnAccount(depositAccount, depositAmount));
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int withdrawAccount = input.nextInt();

                    System.out.print("Enter Your Pin: ");
                    int withdrawPin = input.nextInt();

                    System.out.print("Enter Amount to Withdraw: ");
                    int withdrawAmount = input.nextInt();
                    input.nextLine();

                    System.out.println(bank.withdraw(withdrawAccount, withdrawPin, withdrawAmount));
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int balanceAccount = input.nextInt();

                    System.out.print("Enter Your Pin: ");
                    int balancePin = input.nextInt();
                    input.nextLine();

                    int balance = bank.checkBalance(balanceAccount, balancePin);
                    if (balance == -1) {
                        System.out.println("<<<< Invalid account number or PIN >>>>");
                    } else {
                        System.out.println("Current Balance: " + balance);
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number to Delete: ");
                    int deleteAccount = input.nextInt();
                    input.nextLine();

                    System.out.println(bank.deleteAccount(deleteAccount));
                    break;

                case 6:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }
    }
}
