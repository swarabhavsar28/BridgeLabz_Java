package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level2;

/*
Level 2 - 4. Program to Model a Movie Ticket Booking System
Create a MovieTicket class with attributes movieName, seatNumber, and price. Add methods to
book a ticket (assign seat and update price) and display ticket details.

Hint =>
Track booking state, assign seatNumber and price in bookTicket(), and print ticket details.

Explanation =>
Models a movie ticket booking lifecycle with encapsulated seat assignment and pricing.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for MovieTicket booking simulation
public class MovieTicketBookings {
    // Encapsulated MovieTicket model
    static class MovieTicket {
        private String movieName; // Movie title
        private String seatNumber; // Assigned seat code
        private double price; // Ticket price
        private boolean booked; // Booking status flag

        public MovieTicket(String movieName) {
            this.movieName = movieName; // Assign movie
            this.seatNumber = "Unassigned"; // Default seat
            this.price = 0.0; // Default price
            this.booked = false; // Initially unbooked
        }

        public void bookTicket(String seatNumber, double price) {
            if (price < 0.0) { // Reject negative price
                throw new IllegalArgumentException("Ticket price cannot be negative."); // Guard error
            }
            this.seatNumber = seatNumber; // Assign seat
            this.price = price; // Update price
            this.booked = true; // Mark booked
        }

        public void displayTicketDetails() {
            System.out.println("Movie : " + movieName); // Print movie
            System.out.println("Seat  : " + seatNumber); // Print seat
            System.out.printf("Price : %.2f%n", price); // Print price
            System.out.println("Status: " + (booked ? "Booked" : "Available")); // Print status
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        MovieTicket ticket = new MovieTicket("Interstellar"); // Create ticket
        ticket.bookTicket("H12", 420.0); // Book seat and price
        ticket.displayTicketDetails(); // Display ticket details
    }
}
