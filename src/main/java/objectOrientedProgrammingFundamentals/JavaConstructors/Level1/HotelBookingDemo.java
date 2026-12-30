package objectOrientedProgrammingFundamentals.JavaConstructors.Level1;

/*
Level 1 - 4. Hotel Booking System
Create a HotelBooking class with attributes guestName, roomType, and nights. Use default,
parameterized, and copy constructors.

Hint =>
Overload constructors for guest/default, full booking details, and copying an existing booking.

Explanation =>
Models hotel reservations with default, parameterized, and copy constructors.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class HotelBookingDemo {
    static class HotelBooking {
        private String guestName;
        private String roomType;
        private int nights;

        public HotelBooking() {
            this("Guest", "Standard", 1);
        }

        public HotelBooking(String guestName, String roomType, int nights) {
            this.guestName = guestName;
            this.roomType = roomType;
            this.nights = Math.max(1, nights);
        }

        public HotelBooking(HotelBooking other) {
            this(other.guestName, other.roomType, other.nights);
        }

        public void displayBooking() {
            System.out.printf("Guest: %s | Room: %s | Nights: %d%n", guestName, roomType, nights);
        }
    }

    public static void main(String[] args) {
        HotelBooking b1 = new HotelBooking();
        HotelBooking b2 = new HotelBooking("Vikram", "Deluxe", 3);
        HotelBooking b3 = new HotelBooking(b2);
        b1.displayBooking();
        b2.displayBooking();
        b3.displayBooking();
    }
}
