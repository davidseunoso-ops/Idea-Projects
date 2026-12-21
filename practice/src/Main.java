import java.util.Scanner;
class Main {
    public static void main(String... args) {

       int studentGrade = 47;

        if (studentGrade >= 60) {
            System.out.println("passed");
        }
        else {
            System.out.println("failed");
            System.out.println("You must take this course again");
        }

        String main = """
                The body of the else is also indented. Whatever indentation convention you choose
                should be applied consistently throughout your programs.
                """;
        System.out.println(main);

        int grade = 86;
        if (grade >= 90) {
            System.out.println("A");
        }
        else
            if (grade >= 80) {
                System.out.println("B");
            }
            else {
                System.out.println("failed");
            }

            int age = 16;
            System.out.println(age >= 20 ? "allowed" : "Not allowed");

            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter your actual score grade: ");
            int scoreGrade = scanner.nextInt();

            int actualGrade = 100;
            if (scoreGrade >= 90) {
                System.out.println("Grade A");
            }
            else if (scoreGrade >= 80) {
               System.out.println("Grade B");
            }
            else {
                System.out.println("Grade C");
            }

            for (int index = 1; index <= 100; index++) {
                if (index % 2 == 0) {
                    System.out.print(index + " ");
                }
            }
    }
}
