package HotelApp;

import java.util.Scanner;

public class MainBooking {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Select Room Type:");
        System.out.println("1. Deluxe Room (₹2000 per day)");
        System.out.println("2. Premium Room (₹3500 per day)");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        Room room = null;

        if (choice == 1) {
            room = new DeluxeRoom();
        } else if (choice == 2) {
            room = new PremiumRoom();
        } else {
            System.out.println("Invalid option!");
            sc.close();
            return;
        }

        System.out.print("How many days you want to stay? : ");
        int days = sc.nextInt();

        int totalCost = room.getCostPerDay() * days;

        System.out.println("\n----- BOOKING SUMMARY -----");
        System.out.println("Room Type      : " + room.getRoomType());
        System.out.println("Cost Per Day   : ₹" + room.getCostPerDay());
        System.out.println("Days Stayed    : " + days);
        System.out.println("TOTAL BILL     : ₹" + totalCost);

        sc.close();
    }
}
