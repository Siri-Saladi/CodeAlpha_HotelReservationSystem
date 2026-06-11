class Booking {
    int bookingId;
    Customer customer;
    Room room;
    double amount;

    Booking(int bookingId, Customer customer, Room room) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.amount = room.price;
    }
}