class Room {
    int roomId;
    String type;
    double price;
    boolean isAvailable = true;

    Room(int roomId, String type, double price) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
    }
}