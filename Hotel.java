import java.util.*;

class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    Hotel() {
        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Deluxe", 2000));
        rooms.add(new Room(103, "Suite", 3500));
    }

    void showRooms() {
        for (Room r : rooms) {
            System.out.println(r.roomId + " " + r.type + " " + r.price + " " + r.isAvailable);
        }
    }

    void bookRoom(Customer c, int roomId) {

        for (Room r : rooms) {
            if (r.roomId == roomId && r.isAvailable) {

                System.out.println("Processing payment...");
                System.out.println("Payment Successful!");

                r.isAvailable = false;

                Booking b = new Booking(bookings.size() + 1, c, r);
                bookings.add(b);
                FileManager.saveBooking(b);

                System.out.println("Booking Confirmed ID: " + b.bookingId);
                return;
            }
        }

        System.out.println("Room not available!");
    }
    void cancelBooking(int id) {

        for (Booking b : bookings) {
            if (b.bookingId == id) {
                b.room.isAvailable = true;
                bookings.remove(b);
                System.out.println("Booking Cancelled!");
                return;
            }
        }

        System.out.println("Invalid Booking ID!");
    }

    void showBookings() {
        for (Booking b : bookings) {
            System.out.println(
                b.bookingId + " | " +
                b.customer.name + " | " +
                b.room.roomId + " | " +
                b.amount
            );
        }
    }
}