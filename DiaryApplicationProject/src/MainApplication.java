
import java.util.Scanner;

public class MainApplication {

    static Scanner input = new Scanner(System.in);
    static Diaries diaries = new Diaries();

    public static void main(String[] args) {

        char userChoice = '0';

        while (userChoice != '5') {

            displayMenu();

            System.out.print("Enter your choice: ");
            String choice = input.nextLine();

            if (choice.isEmpty()) {
                System.out.println("Please enter a choice.");
                continue;
            }

            userChoice = choice.charAt(0);

            try {
                switch (userChoice) {

                    case '1' -> createDiary();

                    case '2' -> loginToDiary();

                    case '3' -> findDiary();

                    case '4' -> deleteDiary();

                    case '5' -> System.out.println(
                            "Thank you for using Diary Application.");

                    default -> System.out.println(
                            "Invalid choice. Please try again.");
                }

            } catch (IllegalArgumentException | IllegalStateException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    public static void displayMenu() {

        String diaryApp = """
                <<<<< Welcome to Diary Application >>>>>
                        1. Create Diary
                        2. Login to Diary
                        3. Find Diary
                        4. Delete Diary
                        5. Exit
                """;

        System.out.println(diaryApp);
    }

    public static void createDiary() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        diaries.add(username, password);

        Diary diary = diaries.findByUsername(username);
        diary.lockDiary();

        System.out.println("Diary created successfully.");
    }

    public static void loginToDiary() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        Diary diary = diaries.findByUsername(username);

        if (diary == null) {
            throw new IllegalArgumentException("Diary does not exist.");
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();

        diary.unlockDiary(password);

        System.out.println("Login successful.");

        diaryMenu(diary);
    }

    public static void findDiary() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        Diary diary = diaries.findByUsername(username);

        if (diary == null) {
            throw new IllegalArgumentException("Diary does not exist.");
        }

        System.out.println("Diary found.");
        System.out.println("Username: " + diary.getUsername());
        System.out.println("Number of entries: " + diary.getNumberOfEntries());
    }

    public static void deleteDiary() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        diaries.delete(username, password);

        System.out.println("Diary deleted successfully.");
    }

    public static void diaryMenu(Diary diary) {

        char choice = '0';

        while (choice != '5') {
            String diaryMenu = """
                    >>>>>>>>>>> DIARY MENU <<<<<<<<<<<<<
                            1.  Create Entry
                            2,  Find Entry
                            3.  Update Entry
                            4.  Delete Entry
                            5.  Logout
                    """;
            System.out.println(diaryMenu);

            System.out.print("Enter your choice: ");
            String userChoice = input.nextLine();

            if (userChoice.isEmpty()) {
                System.out.println("Please enter a choice.");
                continue;
            }

            choice = userChoice.charAt(0);

            try {
                switch (choice) {

                    case '1' -> createEntry(diary);

                    case '2' -> findEntry(diary);

                    case '3' -> updateEntry(diary);

                    case '4' -> deleteEntry(diary);

                    case '5' -> {
                        diary.lockDiary();
                        System.out.println("You have logged out.");
                    }

                    default -> System.out.println("Invalid choice.");
                }

            } catch (IllegalArgumentException | IllegalStateException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    public static void createEntry(Diary diary) {

        System.out.print("Enter entry title: ");
        String title = input.nextLine();

        System.out.print("Enter entry body: ");
        String body = input.nextLine();

        diary.createEntry(title, body);

        System.out.println("Entry created successfully.");
    }

    public static void findEntry(Diary diary) {

        System.out.print("Enter entry ID: ");
        int id = input.nextInt();
        input.nextLine();

        Entry entry = diary.findEntryById(id);

        if (entry == null) {
            throw new IllegalArgumentException("Entry does not exist.");
        }

        System.out.println("Entry ID: " + entry.getId());
        System.out.println("Title: " + entry.getTitle());
        System.out.println("Body: " + entry.getBody());
        System.out.println("Date Created: " + entry.getDateCreated());
    }

    public static void updateEntry(Diary diary) {

        System.out.print("Enter entry ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter new title: ");
        String title = input.nextLine();

        System.out.print("Enter new body: ");
        String body = input.nextLine();

        diary.updateEntry(id, title, body);

        System.out.println("Entry updated successfully.");
    }

    public static void deleteEntry(Diary diary) {

        System.out.print("Enter entry ID: ");
        int id = input.nextInt();
        input.nextLine();

        diary.deleteEntry(id);

        System.out.println("Entry deleted successfully.");
    }
}
