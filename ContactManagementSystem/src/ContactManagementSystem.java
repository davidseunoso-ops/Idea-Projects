import java.util.Scanner;

public class ContactManagementSystem {

    static Scanner input = new Scanner(System.in);

    static String[] names = new String[100];
    static String[] phoneNumbers = new String[100];
    static String[] emails = new String[100];

    static int contactCount = 3;

    public static void main(String[] args) {

        createContacts();

        int choice;

        do {
            String menu = """
                    >>>>>>> CONTACT MANAGEMENT SYSTEM <<<<<<<
                            Option[select]
                            1.  View Contacts
                            2.  View Contact Details
                            3.  Add Contact
                            4.  Search By Name
                            5.  Search By Phone Number
                            6.  Edit Contact
                            7.  Delete Contact
                            8.  Contact Statistics
                            9.  Sort Contacts
                            10. Exit
                    >>>>>>>>>>>>>>>>>>>><<<<<<<<<<<<<<<<<<<<<<<
                    """;

            System.out.println(menu);

            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> displayContacts();
                case 2 -> viewContactDetails();
                case 3 -> addContact();
                case 4 -> searchByName();
                case 5 -> searchByPhone();
                case 6 -> editContact();
                case 7 -> deleteContact();
                case 8 -> contactStatistics();
                case 9 -> sortContacts();
                case 10 -> System.out.println("Thank you for using our contact system!");
                default -> System.out.println("Invalid option.");
            }

        } while (choice != 10);
    }

    public static void createContacts() {

        names[0] = "Ada Okafor";
        phoneNumbers[0] = "08031234567";
        emails[0] = "ada@example.com";

        names[1] = "Chidi Eze";
        phoneNumbers[1] = "08059876543";
        emails[1] = "chidi@example.com";

        names[2] = "Amaka Bello";
        phoneNumbers[2] = "08123456789";
        emails[2] = "amaka@example.com";
    }

    public static void displayContacts() {

        System.out.println("\nCONTACT LIST");

        if (contactCount == 0) {
            System.out.println("No contacts available.");
            return;
        }

        for (int contactIndex = 0; contactIndex < contactCount; contactIndex++) {
            System.out.println((contactIndex + 1) + ". " + names[contactIndex]);
        }
    }

    public static void viewContactDetails() {

        displayContacts();

        if (contactCount == 0) {
            return;
        }

        System.out.print("\nEnter contact number: ");
        int position = input.nextInt();
        input.nextLine();

        if (position < 1 || position > contactCount) {
            System.out.println("Invalid contact number.");
            return;
        }

        int selectedContactIndex = position - 1;

        System.out.println("\nCONTACT DETAILS");
        System.out.println("Name: " + names[selectedContactIndex]);
        System.out.println("Phone: " + phoneNumbers[selectedContactIndex]);
        System.out.println("Email: " + emails[selectedContactIndex]);
    }

    public static void addContact() {

        if (contactCount == names.length) {
            System.out.println("Contact list is full.");
            return;
        }

        System.out.print("Enter full name: ");
        String name = input.nextLine();

        System.out.print("Enter phone number: ");
        String phone = input.nextLine();

        for (int contactIndex = 0; contactIndex < contactCount; contactIndex++) {

            if (phoneNumbers[contactIndex].equals(phone)) {
                System.out.println("Phone number already exists.");
                return;
            }
        }

        System.out.print("Enter email address: ");
        String email = input.nextLine();

        names[contactCount] = name;
        phoneNumbers[contactCount] = phone;
        emails[contactCount] = email;

        contactCount++;

        System.out.println("Contact added successfully!");
    }

    public static void searchByName() {

        System.out.print("Enter name to search: ");
        String name = input.nextLine();

        boolean found = false;

        for (int contactIndex = 0; contactIndex < contactCount; contactIndex++) {

            if (names[contactIndex].toLowerCase().contains(name.toLowerCase())) {

                System.out.println("\nCONTACT FOUND!");
                System.out.println("Name: " + names[contactIndex]);
                System.out.println("Phone: " + phoneNumbers[contactIndex]);
                System.out.println("Email: " + emails[contactIndex]);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }

    public static void searchByPhone() {

        System.out.print("Enter phone number: ");
        String phone = input.nextLine();

        boolean found = false;

        for (int contactIndex = 0; contactIndex < contactCount; contactIndex++) {

            if (phoneNumbers[contactIndex].equals(phone)) {

                System.out.println("\nCONTACT FOUND!");
                System.out.println("Name: " + names[contactIndex]);
                System.out.println("Phone: " + phoneNumbers[contactIndex]);
                System.out.println("Email: " + emails[contactIndex]);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }

    public static void editContact() {

        displayContacts();

        if (contactCount == 0) {
            return;
        }

        System.out.print("\nEnter contact number to edit: ");
        int position = input.nextInt();
        input.nextLine();

        if (position < 1 || position > contactCount) {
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
                names[selectedContactIndex] = input.nextLine();

                System.out.println("Contact updated successfully!");
            }

            case 2 -> {
                System.out.print("Enter new phone number: ");
                String phone = input.nextLine();

                boolean duplicate = false;

                for (int contactIndex = 0; contactIndex < contactCount; contactIndex++) {

                    if (contactIndex != selectedContactIndex && phoneNumbers[contactIndex].equals(phone)) {
                        duplicate = true;
                    }
                }

                if (duplicate) {
                    System.out.println("Phone number already exists.");
                } else {
                    phoneNumbers[selectedContactIndex] = phone;
                    System.out.println("Contact updated successfully!");
                }
            }

            case 3 -> {
                System.out.print("Enter new email address: ");
                emails[selectedContactIndex] = input.nextLine();

                System.out.println("Contact updated successfully!");
            }

            case 4 -> {
                System.out.print("Enter new name: ");
                String name = input.nextLine();

                System.out.print("Enter new phone number: ");
                String phone = input.nextLine();

                boolean duplicate = false;

                for (int contactIndex = 0; contactIndex < contactCount; contactIndex++) {

                    if (contactIndex != selectedContactIndex && phoneNumbers[contactIndex].equals(phone)) {
                        duplicate = true;
                    }
                }

                if (duplicate) {
                    System.out.println("Phone number already exists.");
                } else {
                    System.out.print("Enter new email address: ");
                    String email = input.nextLine();

                    names[selectedContactIndex] = name;
                    phoneNumbers[selectedContactIndex] = phone;
                    emails[selectedContactIndex] = email;

                    System.out.println("Contact updated successfully!");
                }
            }

            default -> System.out.println("Invalid option.");
        }
    }

    public static void deleteContact() {

        displayContacts();

        if (contactCount == 0) {
            return;
        }

        System.out.print("\nEnter contact number to delete: ");
        int position = input.nextInt();
        input.nextLine();

        if (position < 1 || position > contactCount) {
            System.out.println("Invalid contact number.");
            return;
        }

        int selectedContactIndex = position - 1;

        System.out.println("\nCONTACT DETAILS");
        System.out.println("Name: " + names[selectedContactIndex]);
        System.out.println("Phone: " + phoneNumbers[selectedContactIndex]);
        System.out.println("Email: " + emails[selectedContactIndex]);

        System.out.print("\nAre you sure you want to delete? (yes/no): ");
        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("yes")) {

            for (int contactIndex = selectedContactIndex; contactIndex < contactCount - 1; contactIndex++) {

                names[contactIndex] = names[contactIndex + 1];
                phoneNumbers[contactIndex] = phoneNumbers[contactIndex + 1];
                emails[contactIndex] = emails[contactIndex + 1];
            }

            contactCount--;

            names[contactCount] = null;
            phoneNumbers[contactCount] = null;
            emails[contactCount] = null;

            System.out.println("Contact deleted successfully!");

        } else {
            System.out.println("Contact deletion cancelled.");
        }
    }

    public static void contactStatistics() {

        int contactsWithEmail = 0;
        int contactsWithoutEmail = 0;

        for (int contactIndex = 0; contactIndex < contactCount; contactIndex++) {

            if (emails[contactIndex] != null && !emails[contactIndex].isEmpty()) {
                contactsWithEmail++;
            } else {
                contactsWithoutEmail++;
            }
        }

        System.out.println("\nCONTACT STATISTICS");
        System.out.println("Total Contacts: " + contactCount);
        System.out.println("Contacts With Email: " + contactsWithEmail);
        System.out.println("Contacts Without Email: " + contactsWithoutEmail);
    }

    public static void sortContacts() {

        for (int contactIndex = 0; contactIndex < contactCount - 1; contactIndex++) {

            for (int nextContactIndex = 0; nextContactIndex < contactCount - 1 - contactIndex; nextContactIndex++) {

                if (names[nextContactIndex].compareToIgnoreCase(names[nextContactIndex + 1]) > 0) {

                    String temporaryName = names[nextContactIndex];
                    names[nextContactIndex] = names[nextContactIndex + 1];
                    names[nextContactIndex + 1] = temporaryName;

                    String temporaryPhone = phoneNumbers[nextContactIndex];
                    phoneNumbers[nextContactIndex] = phoneNumbers[nextContactIndex + 1];
                    phoneNumbers[nextContactIndex + 1] = temporaryPhone;

                    String temporaryEmail = emails[nextContactIndex];
                    emails[nextContactIndex] = emails[nextContactIndex + 1];
                    emails[nextContactIndex + 1] = temporaryEmail;
                }
            }
        }

        System.out.println("Contacts sorted alphabetically!");
        displayContacts();
    }
}