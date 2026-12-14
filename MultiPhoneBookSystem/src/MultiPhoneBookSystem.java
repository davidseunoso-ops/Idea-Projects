import java.util.Scanner;

public class MultiPhoneBookSystem {

    static Scanner input = new Scanner(System.in);

    static String[] usernames = {"ada", "chidi", null, null, null};
    static String[] passwords = {"ada123", "chidi123", null, null, null};

    static String[][] names = new String[5][10];
    static String[][] phoneNumbers = new String[5][10];
    static String[][] emails = new String[5][10];

    static int[] contactCount = new int[5];

    static int userCount = 2;

    public static void main(String[] args) {

        int choice;

        do {
            String menu = """
                    >>>>>>> MULTI PHONE BOOK SYSTEM <<<<<<<
                            1. Login
                            0. Exit
                    >>>>>>>>>>>>>>>>>>>><<<<<<<<<<<<<<<<<<<<<<<
                    """;

            System.out.println(menu);

            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1 -> {
                    int loggedInUser = login();

                    if (loggedInUser != -1) {
                        userMenu(loggedInUser);
                    }
                }

                case 0 -> System.out.println("Thank you for using the phone book system!");

                default -> System.out.println("Invalid option.");
            }

        } while (choice != 0);
    }

    public static int login() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        for (int userIndex = 0; userIndex < userCount; userIndex++) {

            if (usernames[userIndex].equals(username) && passwords[userIndex].equals(password)) {

                System.out.println("Login successful!");
                System.out.println("Welcome " + username);

                return userIndex;
            }
        }

        System.out.println("Invalid username or password.");

        return -1;
    }

    public static void userMenu(int loggedInUser) {

        int choice;

        do {
            String menu = """
                    >>>>>>> PHONE BOOK MENU <<<<<<<
                            1. View Contacts
                            2. View Contact Details
                            3. Add Contact
                            4. Search By Name
                            5. Search By Phone Number
                            6. Edit Contact
                            7. Delete Contact
                            8. Logout
                    >>>>>>>>>>>>>>>>>>>><<<<<<<<<<<<<<<<<<<<<<<
                    """;

            System.out.println(menu);

            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1 -> viewContacts(loggedInUser);
                case 2 -> viewContactDetails(loggedInUser);
                case 3 -> addContact(loggedInUser);
                case 4 -> searchByName(loggedInUser);
                case 5 -> searchByPhone(loggedInUser);
                case 6 -> editContact(loggedInUser);
                case 7 -> deleteContact(loggedInUser);
                case 8 -> System.out.println("Logged out successfully!");
                default -> System.out.println("Invalid option.");
            }

        } while (choice != 8);
    }

    public static void viewContacts(int loggedInUser) {

        System.out.println("\nCONTACT LIST");

        if (contactCount[loggedInUser] == 0) {
            System.out.println("No contacts available.");
            return;
        }

        for (int contactIndex = 0; contactIndex < contactCount[loggedInUser]; contactIndex++) {

            System.out.println((contactIndex + 1) + ". " + names[loggedInUser][contactIndex]);
        }
    }

    public static void viewContactDetails(int loggedInUser) {

        viewContacts(loggedInUser);

        if (contactCount[loggedInUser] == 0) {
            return;
        }

        System.out.print("\nEnter contact number: ");
        int position = input.nextInt();
        input.nextLine();

        if (position < 1 || position > contactCount[loggedInUser]) {
            System.out.println("Invalid contact number.");
            return;
        }

        int selectedContactIndex = position - 1;

        System.out.println("\nCONTACT DETAILS");
        System.out.println("Name: " + names[loggedInUser][selectedContactIndex]);
        System.out.println("Phone: " + phoneNumbers[loggedInUser][selectedContactIndex]);
        System.out.println("Email: " + emails[loggedInUser][selectedContactIndex]);
    }

    public static void addContact(int loggedInUser) {

        if (contactCount[loggedInUser] == 10) {
            System.out.println("Phone book is full.");
            return;
        }

        System.out.print("Enter full name: ");
        String name = input.nextLine();

        System.out.print("Enter phone number: ");
        String phone = input.nextLine();

        for (int contactIndex = 0; contactIndex < contactCount[loggedInUser]; contactIndex++) {

            if (phoneNumbers[loggedInUser][contactIndex].equals(phone)) {
                System.out.println("Phone number already exists.");
                return;
            }
        }

        System.out.print("Enter email address: ");
        String email = input.nextLine();

        int newContactIndex = contactCount[loggedInUser];

        names[loggedInUser][newContactIndex] = name;
        phoneNumbers[loggedInUser][newContactIndex] = phone;
        emails[loggedInUser][newContactIndex] = email;

        contactCount[loggedInUser]++;

        System.out.println("Contact added successfully!");
    }

    public static void searchByName(int loggedInUser) {

        System.out.print("Enter name to search: ");
        String name = input.nextLine();

        boolean found = false;

        for (int contactIndex = 0; contactIndex < contactCount[loggedInUser]; contactIndex++) {

            if (names[loggedInUser][contactIndex].toLowerCase().contains(name.toLowerCase())) {

                System.out.println("\nCONTACT FOUND!");
                System.out.println("Name: " + names[loggedInUser][contactIndex]);
                System.out.println("Phone: " + phoneNumbers[loggedInUser][contactIndex]);
                System.out.println("Email: " + emails[loggedInUser][contactIndex]);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }

    public static void searchByPhone(int loggedInUser) {

        System.out.print("Enter phone number: ");
        String phone = input.nextLine();

        boolean found = false;

        for (int contactIndex = 0; contactIndex < contactCount[loggedInUser]; contactIndex++) {

            if (phoneNumbers[loggedInUser][contactIndex].equals(phone)) {

                System.out.println("\nCONTACT FOUND!");
                System.out.println("Name: " + names[loggedInUser][contactIndex]);
                System.out.println("Phone: " + phoneNumbers[loggedInUser][contactIndex]);
                System.out.println("Email: " + emails[loggedInUser][contactIndex]);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }

    public static void editContact(int loggedInUser) {

        viewContacts(loggedInUser);

        if (contactCount[loggedInUser] == 0) {
            return;
        }

        System.out.print("\nEnter contact number to edit: ");
        int position = input.nextInt();
        input.nextLine();

        if (position < 1 || position > contactCount[loggedInUser]) {
            System.out.println("Invalid contact number.");
            return;
        }

        int selectedContactIndex = position - 1;

        String menu = """
                1. Change Name
                2. Change Phone Number
                3. Change Email Address
                4. Change All Details
                """;

        System.out.println(menu);

        System.out.print("Choose an option: ");
        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1 -> {
                System.out.print("Enter new name: ");
                names[loggedInUser][selectedContactIndex] = input.nextLine();

                System.out.println("Contact updated successfully!");
            }

            case 2 -> {
                System.out.print("Enter new phone number: ");
                String phone = input.nextLine();

                boolean duplicate = false;

                for (int contactIndex = 0; contactIndex < contactCount[loggedInUser]; contactIndex++) {

                    if (contactIndex != selectedContactIndex && phoneNumbers[loggedInUser][contactIndex].equals(phone)) {
                        duplicate = true;
                    }
                }

                if (duplicate) {
                    System.out.println("Phone number already exists.");
                } else {
                    phoneNumbers[loggedInUser][selectedContactIndex] = phone;
                    System.out.println("Contact updated successfully!");
                }
            }

            case 3 -> {
                System.out.print("Enter new email address: ");
                emails[loggedInUser][selectedContactIndex] = input.nextLine();

                System.out.println("Contact updated successfully!");
            }

            case 4 -> {
                System.out.print("Enter new name: ");
                String name = input.nextLine();

                System.out.print("Enter new phone number: ");
                String phone = input.nextLine();

                boolean duplicate = false;

                for (int contactIndex = 0; contactIndex < contactCount[loggedInUser]; contactIndex++) {

                    if (contactIndex != selectedContactIndex && phoneNumbers[loggedInUser][contactIndex].equals(phone)) {
                        duplicate = true;
                    }
                }

                if (duplicate) {
                    System.out.println("Phone number already exists.");
                } else {
                    System.out.print("Enter new email address: ");
                    String email = input.nextLine();

                    names[loggedInUser][selectedContactIndex] = name;
                    phoneNumbers[loggedInUser][selectedContactIndex] = phone;
                    emails[loggedInUser][selectedContactIndex] = email;

                    System.out.println("Contact updated successfully!");
                }
            }

            default -> System.out.println("Invalid option.");
        }
    }

    public static void deleteContact(int loggedInUser) {

        viewContacts(loggedInUser);

        if (contactCount[loggedInUser] == 0) {
            return;
        }

        System.out.print("\nEnter contact number to delete: ");
        int position = input.nextInt();
        input.nextLine();

        if (position < 1 || position > contactCount[loggedInUser]) {
            System.out.println("Invalid contact number.");
            return;
        }

        int selectedContactIndex = position - 1;

        System.out.println("\nCONTACT DETAILS");
        System.out.println("Name: " + names[loggedInUser][selectedContactIndex]);
        System.out.println("Phone: " + phoneNumbers[loggedInUser][selectedContactIndex]);
        System.out.println("Email: " + emails[loggedInUser][selectedContactIndex]);

        System.out.print("\nAre you sure you want to delete? (yes/no): ");
        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("yes")) {

            for (int contactIndex = selectedContactIndex; contactIndex < contactCount[loggedInUser] - 1; contactIndex++) {

                names[loggedInUser][contactIndex] = names[loggedInUser][contactIndex + 1];
                phoneNumbers[loggedInUser][contactIndex] = phoneNumbers[loggedInUser][contactIndex + 1];
                emails[loggedInUser][contactIndex] = emails[loggedInUser][contactIndex + 1];
            }

            contactCount[loggedInUser]--;

            int lastContactIndex = contactCount[loggedInUser];

            names[loggedInUser][lastContactIndex] = null;
            phoneNumbers[loggedInUser][lastContactIndex] = null;
            emails[loggedInUser][lastContactIndex] = null;

            System.out.println("Contact deleted successfully!");

        } else {
            System.out.println("Contact deletion cancelled.");
        }
    }
}