import java.util.Map;
import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
        NotificationCentre notificationCentre = new NotificationCentre();
        Scanner scanner = new Scanner(System.in);

        String centre = """
                ============================
                    NOTIFICATION CENTRE
                ============================
                    Options[Press]
                        1.  Sms
                        2.  Email
                        3.  Push Notification
                        0.  Exit
                ============================
                """;
        System.out.println(centre);
        System.out.print("Enter your Notification Channel");
        char userChoice = scanner.nextLine().charAt(0);

        Map<Character, Runnable> menuActions = Map.of(
                '1', () -> System.out.println("SMS selected"),
                '2', () -> System.out.println("Email selected"),
                '3', () -> System.out.println("Push Notification selected"),
                '0', () -> System.out.println("Exit")
        );
    }
}



