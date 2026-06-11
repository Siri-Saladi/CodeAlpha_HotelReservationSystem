import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while (true) {

            System.out.println("\n===== HOTEL MENU =====");
            System.out.println("1. Show Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    hotel.showRooms();
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Room ID: ");
                    int roomId = sc.nextInt();

                    Customer c = new Customer(name, phone);
                    hotel.bookRoom(c, roomId);
                    break;

                case 3:
                    System.out.print("Booking ID: ");
                    int id = sc.nextInt();
                    hotel.cancelBooking(id);
                    break;

                case 4:
                    hotel.showBookings();
                    break;

                case 5:
                    System.out.println("Exited...");
                    System.exit(0);
            }
        }
    }
}