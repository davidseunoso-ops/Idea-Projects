import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {

        Diaries diaries = new Diaries();
        Scanner input = new Scanner(System.in);

        char userChoice = 0;

        while (userChoice != '5') {
            displayMenu();
            System.out.print("Enter your choice: ");
            userChoice = input.nextLine().charAt(0);

            switch (userChoice) {
                case '1' -> System.out.println("Create Diary");
                case '2' -> System.out.println("Login to Diary");
                case '3' -> System.out.println("Find Diary");
                case '4' -> System.out.println("Delete Diary");
                case '5' -> System.out.println("Thank you for using Diary Application.");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void displayMenu() {
        String dairyApp = """
            <<<<< Welcome to Diary Application >>>>>

                    1. Create Diary
                    2. Login to Diary
                    3. Find Diary
                    4. Delete Diary
                    5. Exit
        """;

        System.out.println(dairyApp);
    } 
}