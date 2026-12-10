import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class BookingApp {
    private static Event event;
    private static Seat[] seats;
    private static Scanner input = new Scanner(System.in);
    private static int nextReceiptNumber = 1;

    public static void main(String[] args) {
        loadSampleData();

        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println("=== " + event.getName() + " ===");
            System.out.println("[1] View seats");
            System.out.println("[2] Book seats");
            System.out.println("[0] Exit");
            choice = readInt("Choose: ");

            switch (choice) {
                case 1:
                    viewSeats();
                    break;
                case 2:
                    bookSeats();
                    break;
                case 0:
                    System.out.println("Thank you. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid menu number. Please choose 1, 2 or 0.");
            }
        }
    }

    private static void loadSampleData() {
        event = new Event("Midnight Cinema: The Last Voyage", "December 12, 2026", "7:30 PM");

        seats = new Seat[12];
        for (int i = 0; i < 4; i++) {
            seats[i] = new VipSeat("A" + (i + 1), 350.00); // row A: VIP
            seats[i + 4] = new RegularSeat("B" + (i + 1), 250.00); // row B: Regular
            seats[i + 8] = new RegularSeat("C" + (i + 1), 250.00); // row C: Regular
        }
    }

    private static void viewSeats() {
        System.out.println();
        System.out.println("Event: " + event.getName());
        System.out.println("Date : " + event.getDate() + "   Time: " + event.getTime());
        System.out.println("----------------------------------------");
        System.out.printf("%-6s %-8s %-12s %s%n", "Seat", "Type", "Price", "Status");
        System.out.println("----------------------------------------");
        for (Seat s : seats) {
            s.displayInfo();
        }
    }

    private static void bookSeats() {
        viewSeats();
        System.out.println();
        System.out.println("Enter seat numbers one at a time. Enter 0 when done.");

        Seat[] chosen = new Seat[seats.length];
        int count = 0;

        while (true) {
            System.out.print("Seat number (0 to finish): ");
            String text = input.nextLine().trim();

            if (text.equals("0")) {
                break;
            }
            if (text.isEmpty()) {
                System.out.println("Please enter a seat number.");
                continue;
            }

            Seat seat = findSeat(text);
            if (seat == null) {
                System.out.println("Seat " + text.toUpperCase() + " does not exist.");
            } else if (seat.isBooked()) {
                System.out.println("Seat " + seat.getSeatNumber() + " is already booked.");
            } else if (alreadyChosen(chosen, count, seat)) {
                System.out.println("Seat " + seat.getSeatNumber() + " is already in this booking.");
            } else {
                chosen[count++] = seat;
                System.out.println("Seat " + seat.getSeatNumber() + " added.");
            }
        }

        if (count == 0) {
            System.out.println("No seats selected. Nothing was booked.");
            return;
        }

        double total = 0;
        for (int i = 0; i < count; i++) {
            Bookable b = chosen[i];
            b.book();
            total += chosen[i].getPrice();
        }

        printReceipt(chosen, count, total);
    }

    private static Seat findSeat(String number) {
        for (Seat s : seats) {
            if (s.getSeatNumber().equalsIgnoreCase(number)) {
                return s;
            }
        }
        return null;
    }

    private static boolean alreadyChosen(Seat[] chosen, int count, Seat seat) {
        for (int i = 0; i < count; i++) {
            if (chosen[i] == seat) {
                return true;
            }
        }
        return false;
    }

    private static void printReceipt(Seat[] chosen, int count, double total) {
        String bookedAt = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        System.out.println();
        System.out.println("========== BOOKING RECEIPT ==========");
        System.out.printf("Receipt No: R%04d%n", nextReceiptNumber++);
        System.out.println("Booked at : " + bookedAt);
        System.out.println("------------------------------------");
        System.out.println("Event: " + event.getName());
        System.out.println("Date : " + event.getDate());
        System.out.println("Time : " + event.getTime());
        System.out.println("------------------------------------");
        System.out.printf("%-6s %-8s %13s%n", "Seat", "Type", "Price (PHP)");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-6s %-8s PHP %9.2f%n",
                    chosen[i].getSeatNumber(), chosen[i].getSeatType(), chosen[i].getPrice());
        }
        System.out.println("------------------------------------");
        System.out.println("Total seats: " + count);
        System.out.printf("%-15s PHP %9.2f%n", "TOTAL", total);
        System.out.println("====================================");
        System.out.println(count + (count == 1 ? " seat is" : " seats are") + " now Booked.");
        System.out.println("Thank you for your booking!");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, not letters.");
            }
        }
    }
}
