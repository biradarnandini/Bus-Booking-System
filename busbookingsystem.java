package busbooking;
import java.util.ArrayList;
import java.util.Scanner;

class Bus {
    int busId;
    String busName;
    int seats;

    Bus(int busId, String busName, int seats) {
        this.busId = busId;
        this.busName = busName;
        this.seats = seats;
    }
}

public class busbookingsystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Bus> buses = new ArrayList<>();

        buses.add(new Bus(101, "VRL", 40));
        buses.add(new Bus(102, "SRS", 35));
        buses.add(new Bus(103, "KSRTC", 50));

        while (true) {
            System.out.println("\n===== BUS BOOKING SYSTEM =====");
            System.out.println("1. View Buses");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("\nAvailable Buses:");
                for (Bus b : buses) {
                    System.out.println("Bus ID: " + b.busId +
                            " | Bus Name: " + b.busName +
                            " | Available Seats: " + b.seats);
                }
                break;

            case 2:
                System.out.print("Enter Bus ID: ");
                int busId = sc.nextInt();

                boolean found = false;

                for (Bus b : buses) {
                    if (b.busId == busId) {
                        found = true;

                        if (b.seats > 0) {
                            b.seats--;
                            System.out.println("Ticket Booked Successfully!");
                            System.out.println("Remaining Seats: " + b.seats);
                        } else {
                            System.out.println("No Seats Available!");
                        }
                    }
                }

                if (!found) {
                    System.out.println("Invalid Bus ID!");
                }
                break;

            case 3:
                System.out.print("Enter Bus ID: ");
                int cancelId = sc.nextInt();

                found = false;

                for (Bus b : buses) {
                    if (b.busId == cancelId) {
                        found = true;
                        b.seats++;
                        System.out.println("Ticket Cancelled Successfully!");
                        System.out.println("Available Seats: " + b.seats);
                    }
                }

                if (!found) {
                    System.out.println("Invalid Bus ID!");
                }
                break;

            case 4:
                System.out.println("Thank You!");
                sc.close();
                System.exit(0);

            default:
                System.out.println("Invalid Choice!");
            }
        }
    }
}