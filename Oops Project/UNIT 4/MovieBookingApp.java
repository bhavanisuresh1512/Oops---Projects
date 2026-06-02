import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Show {

    String movieName;
    boolean[] seats;

    public Show(String movieName, int totalSeats) {
        this.movieName = movieName;
        seats = new boolean[totalSeats];
    }

    public void displaySeats() {
        System.out.println("\nAvailable Seats:");
        for (int i = 0; i < seats.length; i++) {
            if (!seats[i]) {
                System.out.print((i + 1) + " ");
            }
        }
        System.out.println();
    }

    public void bookSeats(int startSeat, int count) throws SeatAlreadyBookedException {

        if (startSeat < 1 || startSeat + count - 1 > seats.length) {
            throw new IllegalArgumentException("Invalid Seat Range!");
        }

        for (int i = startSeat - 1; i < startSeat - 1 + count; i++) {
            if (seats[i]) {
                throw new SeatAlreadyBookedException("Seat " + (i + 1) + " already booked!");
            }
        }

        for (int i = startSeat - 1; i < startSeat - 1 + count; i++) {
            seats[i] = true;
        }

        System.out.println(count + " seats booked starting from seat " + startSeat);
    }
}

class Customer {

    String name;

    public Customer(String name) {
        this.name = name;
    }

    public void bookTicket(Show show, int seatNo, int count) {
        try {
            show.bookSeats(seatNo, count);
            System.out.println(name + " successfully booked " + count + " seat(s).");
        } catch (SeatAlreadyBookedException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public class MovieBookingApp {   // 👈 matches file name

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Show show = new Show("Avengers", 10);

        System.out.println("=== Movie Ticket Booking System ===");

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        Customer customer = new Customer(name);

        show.displaySeats();

        System.out.print("Enter starting seat number: ");
        int seat = sc.nextInt();

        System.out.print("How many seats do you want to book: ");
        int count = sc.nextInt();

        customer.bookTicket(show, seat, count);

        show.displaySeats();

        sc.close();
    }
}