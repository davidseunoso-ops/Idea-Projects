import java.util.Scanner;

public class MultiDestinationAirlineReservationSystem {

    static Scanner input = new Scanner(System.in);

    static String[] destinations = {
            "Abuja",
            "Port Harcourt",
            "Enugu"
    };

    static String[] flightNumbers = {
            "SC101",
            "SC202",
            "SC303"
    };

    static char[][][] seats = new char[3][][];
    static String[][][] names = new String[3][][];
    static String[][][] reservationNumbers = new String[3][][];

    static int reservationCount = 1;

    public static void main(String[] args) {

        createSeats();

        int choice;

        do {
            String menu = """
                    >>>>>>> AIRLINE RESERVATION SYSTEM <<<<<<<
                            Option[select]
                            1.  View All Flights
                            2.  View Flight Seats
                            3.  Reserve Seat
                            4.  Check Row
                            5.  Check Seat Column
                            6.  Available Seats
                            7.  Flight Statistics
                            8.  Cancel Reservation
                            9.  Availability By Row
                            10. Retrieve Reservation
                            11. Exit
                    >>>>>>>>>>>>>>>>>>>><<<<<<<<<<<<<<<<<<<<<<<
                    """;

            System.out.println(menu);

            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> displayFlights();
                case 2 -> displaySelectedFlightSeats();
                case 3 -> reserveSeat();
                case 4 -> checkRow();
                case 5 -> checkColumn();
                case 6 -> availableSeats();
                case 7 -> flightStatistics();
                case 8 -> cancelReservation();
                case 9 -> availabilityByRow();
                case 10 -> retrieveReservation();
                case 11 -> System.out.println("Thank you for booking with us!");
                default -> System.out.println("Invalid option.");
            }

        } while (choice != 11);
    }

    public static void createSeats() {

        seats[0] = new char[4][4];
        seats[1] = new char[5][4];
        seats[2] = new char[6][4];

        names[0] = new String[4][4];
        names[1] = new String[5][4];
        names[2] = new String[6][4];

        reservationNumbers[0] = new String[4][4];
        reservationNumbers[1] = new String[5][4];
        reservationNumbers[2] = new String[6][4];

        for (int flight = 0; flight < 3; flight++) {
            for (int row = 0; row < seats[flight].length; row++) {
                for (int column = 0; column < 4; column++) {
                    seats[flight][row][column] = 'O';
                }
            }
        }
    }

    public static void displayFlights() {

        System.out.println("\nFLIGHTS FROM LAGOS");

        for (int flight = 0; flight < destinations.length; flight++) {
            System.out.println((flight + 1) + ". " +
                    destinations[flight] + " " + flightNumbers[flight]);
        }
    }

    public static int selectFlight() {

        displayFlights();

        System.out.print("\nChoose your destination: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice < 1 || choice > destinations.length) {
            System.out.println("Invalid destination.");
            return -1;
        }

        return choice - 1;
    }

    public static void displaySeats(int flightIndex) {

        System.out.println("\nFlight: " + flightNumbers[flightIndex]);
        System.out.println("Destination: " + destinations[flightIndex]);

        System.out.println("\n     A  B  C  D");

        for (int row = 0; row < seats[flightIndex].length; row++) {

            System.out.print("Row " + (row + 1) + " ");

            for (int column = 0; column < 4; column++) {
                System.out.print(seats[flightIndex][row][column] + "  ");
            }

            System.out.println();
        }
    }

    public static void displaySelectedFlightSeats() {

        int flightIndex = selectFlight();

        if (flightIndex == -1) {
            return;
        }

        displaySeats(flightIndex);
    }

    public static void reserveSeat() {

        int flightIndex = selectFlight();

        if (flightIndex == -1) {
            return;
        }

        displaySeats(flightIndex);

        System.out.print("\nEnter passenger name: ");
        String name = input.nextLine();

        System.out.print("Enter row number: ");
        int row = input.nextInt();

        System.out.print("Enter seat letter (A-D): ");
        char column = input.next().toUpperCase().charAt(0);
        input.nextLine();

        if (row < 1 || row > seats[flightIndex].length ||
                column < 'A' || column > 'D') {

            System.out.println("Invalid seat.");
            return;
        }

        int rowIndex = row - 1;
        int columnIndex = column - 'A';

        if (seats[flightIndex][rowIndex][columnIndex] == 'X') {

            System.out.println("Seat already reserved.");

        } else {

            seats[flightIndex][rowIndex][columnIndex] = 'X';

            names[flightIndex][rowIndex][columnIndex] = name;

            reservationNumbers[flightIndex][rowIndex][columnIndex] =
                    "AR-" + reservationCount;

            System.out.println("\nReservation successful!");

            System.out.println("Reservation Number: " +
                    reservationNumbers[flightIndex][rowIndex][columnIndex]);

            System.out.println("Passenger: " + name);
            System.out.println("Flight: " + flightNumbers[flightIndex]);
            System.out.println("Destination: " + destinations[flightIndex]);
            System.out.println("Seat: " + row + column);

            reservationCount++;
        }
    }

    public static void checkRow() {

        int flightIndex = selectFlight();

        if (flightIndex == -1) {
            return;
        }

        System.out.print("Enter row number: ");
        int row = input.nextInt();
        input.nextLine();

        if (row < 1 || row > seats[flightIndex].length) {
            System.out.println("Invalid row.");
            return;
        }

        int available = 0;
        int reserved = 0;

        for (int column = 0; column < 4; column++) {

            System.out.print(seats[flightIndex][row - 1][column] + " ");

            if (seats[flightIndex][row - 1][column] == 'O') {
                available++;
            } else {
                reserved++;
            }
        }

        System.out.println("\nAvailable: " + available);
        System.out.println("Reserved: " + reserved);
    }

    public static void checkColumn() {

        int flightIndex = selectFlight();

        if (flightIndex == -1) {
            return;
        }

        System.out.print("Enter seat letter (A-D): ");
        char column = input.next().toUpperCase().charAt(0);
        input.nextLine();

        if (column < 'A' || column > 'D') {
            System.out.println("Invalid seat letter.");
            return;
        }

        int columnIndex = column - 'A';

        for (int row = 0; row < seats[flightIndex].length; row++) {

            System.out.println("Row " + (row + 1) + ": " +
                    seats[flightIndex][row][columnIndex]);
        }
    }

    public static void availableSeats() {

        int flightIndex = selectFlight();

        if (flightIndex == -1) {
            return;
        }

        System.out.println("\nAVAILABLE SEATS");

        for (int row = 0; row < seats[flightIndex].length; row++) {

            for (int column = 0; colum
                 n < 4; column++) {

                if (seats[flightIndex][row][column] == 'O') {

                    System.out.print((row + 1) + "" +
                            (char) ('A' + column) + " ");
                }
            }
        }

        System.out.println();
    }

    public static void flightStatistics() {

        int flightIndex = selectFlight();

        if (flightIndex == -1) {
            return;
        }

        int available = 0;
        int reserved = 0;

        for (int row = 0; row < seats[flightIndex].length; row++) {

            for (int column = 0; column < 4; column++) {

                if (seats[flightIndex][row][column] == 'O') {
                    available++;
                } else {
                    reserved++;
                }
            }
        }

        int total = seats[flightIndex].length * 4;

        System.out.println("\nFLIGHT STATISTICS");
        System.out.println("Flight: " + flightNumbers[flightIndex]);
        System.out.println("Destination: " + destinations[flightIndex]);
        System.out.println("Total Seats: " + total);
        System.out.println("Available Seats: " + available);
        System.out.println("Reserved Seats: " + reserved);
    }

    public static void cancelReservation() {

        int flightIndex = selectFlight();

        if (flightIndex == -1) {
            return;
        }

        System.out.print("Enter row number: ");
        int row = input.nextInt();

        System.out.print("Enter seat letter: ");
        char column = input.next().toUpperCase().charAt(0);
        input.nextLine();

        if (row < 1 || row > seats[flightIndex].length ||
                column < 'A' || column > 'D') {

            System.out.println("Invalid seat.");
            return;
        }

        int rowIndex = row - 1;
        int columnIndex = column - 'A';

        if (seats[flightIndex][rowIndex][columnIndex] == 'O') {

            System.out.println("Seat is not reserved.");

        } else {

            seats[flightIndex][rowIndex][columnIndex] = 'O';

            names[flightIndex][rowIndex][columnIndex] = null;

            reservationNumbers[flightIndex][rowIndex][columnIndex] = null;

            System.out.println("Reservation cancelled.");
        }
    }

    public static void availabilityByRow() {

        int flightIndex = selectFlight();

        if (flightIndex == -1) {
            return;
        }

        for (int row = 0; row < seats[flightIndex].length; row++) {

            int available = 0;

            for (int column = 0; column < 4; column++) {

                if (seats[flightIndex][row][column] == 'O') {
                    available++;
                }
            }

            System.out.println("Row " + (row + 1) + ": " +
                    available + " available");
        }
    }

    public static void retrieveReservation() {

        System.out.print("Enter reservation number: ");
        String number = input.nextLine();

        boolean found = false;

        for (int flight = 0; flight < 3; flight++) {

            for (int row = 0; row < seats[flight].length; row++) {

                for (int column = 0; column < 4; column++) {

                    if (reservationNumbers[flight][row][column] != null &&
                            reservationNumbers[flight][row][column].equals(number)) {

                        System.out.println("\nRESERVATION DETAILS");

                        System.out.println("Passenger: " +
                                names[flight][row][column]);

                        System.out.println("Reservation Number: " +
                                reservationNumbers[flight][row][column]);

                        System.out.println("Flight: " + flightNumbers[flight]);

                        System.out.println("Destination: " + destinations[flight]);

                        System.out.println("Seat: " + (row + 1) +
                                (char) ('A' + column));

                        found = true;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("Reservation not found.");
        }
    }
}