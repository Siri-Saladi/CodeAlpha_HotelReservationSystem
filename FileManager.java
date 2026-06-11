import java.io.*;

class FileManager {

    static void saveBooking(Booking booking) {

        try {
            File file = new File("bookings.txt");

            boolean isNewFile = !file.exists();

            FileWriter fw = new FileWriter(file, true);

            if (isNewFile) {
                fw.write("BookingID | Name | Phone | RoomID | RoomType | Amount\n");
                fw.write("-----------------------------------------------------\n");
            }

            fw.write(
                booking.bookingId + " | " +
                booking.customer.name + " | " +
                booking.customer.phone + " | " +
                booking.room.roomId + " | " +
                booking.room.type + " | " +
                booking.amount + "\n"
            );

            fw.close();

        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }
}