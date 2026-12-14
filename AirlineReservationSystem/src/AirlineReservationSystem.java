import java.util.Scanner;

public class AirlineReservationSystem {

    static Scanner input = new Scanner(System.in);
    static char[][] seats = new char[6][4];
    static String[][] names = new String[6][4];
    static String[][] reservationNumbers = new String[6][4];
    static int reservationCount = 1;

    public static void main(String[] args) {

        createSeats();

        int choice;

        do {
            String menu = """
                    >>>>>>> AIRLINE RESERVATION SYSTEM <<<<<<<
                            Option[select]
                            1.  View Seats
                            2.  Reserve Seats
                            3.  Check Row
                            4.  Check Seat Column
                            5.  Available Seats
                            6.  Seat Statistics
                            7.  Cancel Reservation
                            8.  Availability By Row
                            9.  Retrieve Reservation
                            10. Exit
                    >>>>>>>>>>>>>>>>>>>><<<<<<<<<<<<<<<<<<<<<<<
                    """;
            System.out.println(menu);

            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> displaySeats();
                case 2 -> reserveSeat();
                case 3 -> checkRow();
                case 4 -> checkColumn();
                case 5 -> availableSeats();
                case 6 -> seatStatistics();
                case 7 -> cancelReservation();
                case 8 -> availabilityByRow();
                case 9 -> retrieveReservation();
                case 10 -> System.out.println("Thank you for booking with us!");
                default -> System.out.println("Invalid option.");
            }
        } while (choice != 10);
    }

    public static void createSeats() {

        for (int row = 0; row < 6; row++) {
            for (int column = 0; column < 4; column++) {
                seats[row][column] = 'O';
            }
        }
    }

    public static void displaySeats() {

        System.out.println("\n     A  B  C  D");

        for (int row = 0; row < 6; row++) {
            System.out.print("Row " + (row + 1) + " ");

            for (int column = 0; column < 4; column++) {
                System.out.print(seats[row][column] + "  ");
            }
            System.out.println();
        }
    }

    public static void reserveSeat() {

        System.out.print("Enter passenger name: ");
        String name = input.nextLine();

        System.out.print("Enter row number: ");
        int row = input.nextInt();

        System.out.print("Enter seat letter (A-D): ");
        char column = input.next().toUpperCase().charAt(0);
        input.nextLine();

        int rowIndex = row - 1;
        int columnIndex = column - 'A';

        if (row < 1 || row > 6 ||
                column < 'A' || column > 'D') {

            System.out.println("Invalid seat.");
            return;
        }

        if (seats[rowIndex][columnIndex] == 'X') {
            System.out.println("Seat already reserved.");
        }
        else {
            seats[rowIndex][columnIndex] = 'X';
            names[rowIndex][columnIndex] = name;
            reservationNumbers[rowIndex][columnIndex] =
                    "AR-" + reservationCount;

            System.out.println("Reservation successful!");
            System.out.println("Reservation Number: " +
                    reservationNumbers[rowIndex][columnIndex]);

            System.out.println("Passenger: " + name);
            System.out.println("Seat: " + row + column);

            reservationCount++;
        }
    }

    public static void checkRow() {

        System.out.print("Enter row number: ");
        int row = input.nextInt();

        if (row < 1 || row > 6) {
            System.out.println("Invalid row.");
            return;
        }

        int available = 0;
        int reserved = 0;

        for (int column = 0; column < 4; column++) {
            System.out.print(seats[row - 1][column] + " ");

            if (seats[row - 1][column] == 'O') {
                available++;
            }
            else {
                reserved++;
            }
        }
        System.out.println("\nAvailable: " + available);
        System.out.println("Reserved: " + reserved);
    }

    public static void checkColumn() {

        System.out.print("Enter seat letter: ");
        char column = input.next().toUpperCase().charAt(0);

        if (column < 'A' || column > 'D') {

            System.out.println("Invalid seat letter.");
            return;
        }

        int columnIndex = column - 'A';

        for (int row = 0; row < 6; row++) {
            System.out.println("Row " + (row + 1) + ": " +
                    seats[row][columnIndex]);
        }
    }

    public static void availableSeats() {

        System.out.println("\nAVAILABLE SEATS:");

        for (int row = 0; row < 6; row++) {
            for (int column = 0; column < 4; column++) {
                if (seats[row][column] == 'O') {
                    System.out.print((row + 1) + "" + (char) ('A' + column) + " ");
                }
            }
        }
        System.out.println();
    }

    public static void seatStatistics() {

        int available = 0;
        int reserved = 0;

        for (int row = 0; row < 6; row++) {
            for (int column = 0; column < 4; column++) {
                if (seats[row][column] == 'O') {
                    available++;
                }
                else {
                    reserved++;
                }
            }
        }
        System.out.println("Total Seats: 24");
        System.out.println("Available Seats: " + available);
        System.out.println("Reserved Seats: " + reserved);
    }

    public static void cancelReservation() {

        System.out.print("Enter row number: ");
        int row = input.nextInt();

        System.out.print("Enter seat letter: ");
        char column = input.next().toUpperCase().charAt(0);

        if (row < 1 || row > 6 ||
                column < 'A' || column > 'D') {

            System.out.println("Invalid seat.");
            return;
        }

        int rowIndex = row - 1;
        int columnIndex = column - 'A';

        if (seats[rowIndex][columnIndex] == 'O') {
            System.out.println("Seat is not reserved.");
        }
        else {
            seats[rowIndex][columnIndex] = 'O';
            names[rowIndex][columnIndex] = null;
            reservationNumbers[rowIndex][columnIndex] = null;

            System.out.println("Reservation cancelled.");
        }
    }

    public static void availabilityByRow() {

        for (int roe = 0; roe < 6; roe++) {
            int available = 0;

            for (int column = 0; column < 4; column++) {
                if (seats[roe][column] == 'O') {
                    available++;
                }
            }
            System.out.println("Row " + (roe + 1) + ": " + available + " available");
        }
    }

    public static void retrieveReservation() {

        System.out.print("Enter reservation number: ");
        String number = input.nextLine();

        boolean found = false;

        for (int row = 0; row < 6; row++) {
            for (int column = 0; column < 4; column++) {
                if (reservationNumbers[row][column] != null &&
                        reservationNumbers[row][column].equals(number)) {

                    System.out.println("Passenger: " + names[row][column]);
                    System.out.println("Reservation Number: " +
                            reservationNumbers[row][column]);

                    System.out.println("Seat: " + (row + 1) + (char) ('A' + column));
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Reservation not found.");
        }
    }
}