import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HotelReservationSystem {
    static class Room {
        private int roomNumber;
        private String roomType;
        private boolean isAvailable;

        public Room(int roomNumber, String roomType) {
            this.roomNumber = roomNumber;
            this.roomType = roomType;
            this.isAvailable = true;
        }

        public int getRoomNumber() {
            return roomNumber;
        }

        public String getRoomType() {
            return roomType;
        }

        public boolean isAvailable() {
         
   return isAvailable;
        }

        public void setAvailable(boolean available) {
            this.isAvailable = available;
        }

        @Override
        public String toString() {
            return "Room " + roomNumber + " (" + roomType + ") - " + 
                   (isAvailable ? "Available" : "Booked");
        }
    }

    static class Reservation {
        private String customerName;
        private Room room;

        public Reservation(String customerName, Room room) {
            this.customerName = customerName;
            this.room = room;
        }

        @Override
        public String toString() {
            return "Reservation - " + customerName + " booked " +
                   "Room " + room.getRoomNumber() + " (" + room.getRoomType() +")";
     
       }
    }

    static class Hotel {
        private List<Room> rooms = new ArrayList<>();
        private List<Reservation> reservations = new ArrayList<>();

        // Add a room to the hotel
        public void addRoom(Room room) {
            rooms.add(room);
        }

        // Display available rooms
        public void displayAvailableRooms() {
            System.out.println("\nAvailable Rooms:");
            for (Room room : rooms) {
                if (room.isAvailable()) {
                    System.out.println(room);
                }
            }
        }

        // Book a room
        public boolean bookRoom(String customerName, int roomNumber) {
            for (Room room : rooms) {
                if (room.getRoomNumber() == roomNumber && room.isAvailable()) {
                    room.setAvailable(false);
                    reservations.add(new Reservation(customerName, room));
                  

  System.out.println("Room " + roomNumber + " successfully booked for " + customerName);
                    return true;
                }
            }
            System.out.println("Room " + roomNumber + " is not available.");
            return false;
        }

        // Display all reservations
        public void displayReservations() {
            System.out.println("\nReservations:");
            for (Reservation reservation : reservations) {
                System.out.println(reservation);
            }
        }
    }

    public static void main(String[] args) {
        Hotel hotel = new Hotel();
        Scanner scanner = new Scanner(System.in);

        // Adding some rooms
        hotel.addRoom(new Room(101, "Deluxe"));
        hotel.addRoom(new Room(102, "Standard"));
        hotel.addRoom(new Room(103, "Suite"));
        hotel.addRoom(new Room(104, "Standard"));

       
 while (true) {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View Reservations");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    hotel.displayAvailableRooms();
                    break;
                case 2:
                    System.out.print("Enter your name: ");
                    scanner.nextLine(); // Consume newline
                    String name = scanner.nextLine();
                    System.out.print("Enter room number to book: ");
                    int roomNumber = scanner.nextInt();
                    hotel.bookRoom(name, roomNumber);
                    break;
                case 3:
                    hotel.displayReservations();
                    break;
                case 4:
                    System.out.println("Exiting system. Thank you!");
                    scanner.close();
                  
               return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
