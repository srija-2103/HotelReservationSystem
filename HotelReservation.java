import java.util.*;

public class HotelReservation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> bookedRooms = new ArrayList<>();

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booked Rooms");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Available Rooms: 101 102 103 104 105");
                    break;

                case 2:
                    System.out.print("Enter Room Number to Book: ");
                    int room = sc.nextInt();

                    if (bookedRooms.contains(room)) {
                        System.out.println("Room is already booked.");
                    } else {
                        bookedRooms.add(room);
                        System.out.println("Room booked successfully.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Room Number to Cancel: ");
                    room = sc.nextInt();

                    if (bookedRooms.remove(Integer.valueOf(room))) {
                        System.out.println("Booking cancelled successfully.");
                    } else {
                        System.out.println("Room is not booked.");
                    }
                    break;

                case 4:
                    if (bookedRooms.isEmpty()) {
                        System.out.println("No rooms are booked.");
                    } else {
                        System.out.println("Booked Rooms: " + bookedRooms);
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
