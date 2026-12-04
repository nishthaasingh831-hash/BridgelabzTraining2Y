class Ticket {
    int ticketId;
    String customerName;
    String movieName;
    String seatNumber;
    String bookingTime;
    Ticket next;

    Ticket(int id, String customer, String movie,
           String seat, String time) {
        ticketId = id;
        customerName = customer;
        movieName = movie;
        seatNumber = seat;
        bookingTime = time;
    }
}

public class Main {
    static Ticket head = null;
    static Ticket tail = null;

    // Add ticket at the end
    static void addTicket(int id, String customer,
                          String movie, String seat,
                          String time) {

        Ticket newNode = new Ticket(id, customer, movie, seat, time);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }

        System.out.println("Ticket booked successfully!");
    }

    // Remove ticket by ID
    static void removeTicket(int id) {
        if (head == null) {
            System.out.println("No tickets available!");
            return;
        }

        Ticket current = head;
        Ticket previous = tail;

        do {
            if (current.ticketId == id) {

                // Only one node
                if (head == tail) {
                    head = tail = null;
                } else {
                    previous.next = current.next;

                    if (current == head) {
                        head = current.next;
                    }

                    if (current == tail) {
                        tail = previous;
                    }

                    tail.next = head;
                }

                System.out.println("Ticket removed successfully!");
                return;
            }

            previous = current;
            current = current.next;

        } while (current != head);

        System.out.println("Ticket ID not found!");
    }

    // Display all tickets
    static void displayTickets() {
        if (head == null) {
            System.out.println("No tickets booked!");
            return;
        }

        Ticket temp = head;

        System.out.println("\nBooked Tickets:");

        do {
            System.out.println("Ticket ID: " + temp.ticketId);
            System.out.println("Customer: " + temp.customerName);
            System.out.println("Movie: " + temp.movieName);
            System.out.println("Seat: " + temp.seatNumber);
            System.out.println("Booking Time: " + temp.bookingTime);
            System.out.println("--------------------");

            temp = temp.next;
        } while (temp != head);
    }

    // Search by customer name or movie name
    static void searchTicket(String name) {
        if (head == null) {
            System.out.println("No tickets available!");
            return;
        }

        Ticket temp = head;
        boolean found = false;

        do {
            if (temp.customerName.equalsIgnoreCase(name) ||
                temp.movieName.equalsIgnoreCase(name)) {

                System.out.println("Ticket Found!");
                System.out.println("Ticket ID: " + temp.ticketId);
                System.out.println("Customer: " + temp.customerName);
                System.out.println("Movie: " + temp.movieName);
                System.out.println("Seat: " + temp.seatNumber);
                System.out.println("Booking Time: " + temp.bookingTime);

                found = true;
            }

            temp = temp.next;
        } while (temp != head);

        if (!found) {
            System.out.println("Ticket not found!");
        }
    }

    // Count total tickets
    static int countTickets() {
        if (head == null) {
            return 0;
        }

        int count = 0;
        Ticket temp = head;

        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        return count;
    }

    public static void main(String[] args) {

        addTicket(101, "Aman", "Avengers", "A1", "10:00 AM");
        addTicket(102, "Riya", "Avatar", "B2", "11:00 AM");
        addTicket(103, "Rahul", "Avengers", "A3", "12:00 PM");

        displayTickets();

        System.out.println("\nSearching for Avengers:");
        searchTicket("Avengers");

        removeTicket(102);

        System.out.println("\nAfter Removing Ticket:");
        displayTickets();

        System.out.println("Total Booked Tickets: " + countTickets());
    }
}
