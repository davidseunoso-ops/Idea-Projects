import java.util.Map;
import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
        SmartButton smartButton = new SmartButton();
        Scanner scanner = new Scanner(System.in);

        Map<String, String> buttonCommand = Map.of(
                "1", "Click",
                "2", "Exit"
        );

        while (true) {
            System.out.println("Current State: " + smartButton.getState());

            String options = """
                    <<<< OPTIONS >>>>
                        [press]
                        1.  Click Button
                        2.  Exit
                    """;
            System.out.println(options);
            System.out.print("Enter choice: ");

            String userChoice = scanner.nextLine();

            System.out.println(buttonCommand.get(userChoice));
            buttonCommand.getOrDefault(userChoice, () -> System.out.println("Invalid choice")).run();
        }
    }
}