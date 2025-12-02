// Name: Jake Adelman

import java.util.Scanner;

public class Homework4DistanceConverter {
    // This method converts meters to kilometers
    public static void showKilometers(double meters) {
        double kilometers = meters * 0.001;
        System.out.println(meters + " meters is " + kilometers + " kilometers.");
    }

    // This method converts meters to inches
    public static void showInches(double meters) {
        double inches = meters * 39.37;
        System.out.println(meters + " meters is " + inches + " inches.");
    }

    // This method converts meters to feet
    public static void showFeet(double meters) {
        double feet = meters * 3.281;
        System.out.println(meters + " meters is " + feet + " feet.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a distance in meters: ");
        double meters = sc.nextDouble();

        // Input validation
        if (meters < 0) {
            System.out.println("Invalid value for distance! Exiting the program!");
            return;
        }

        int choice = 0;
        // Keep showing the menu until user chooses to quit
        while (choice != 4) {
            System.out.println("\nMenu:");
            System.out.println("1. Convert to kilometers");
            System.out.println("2. Convert to inches");
            System.out.println("3. Convert to feet");
            System.out.println("4. Quit the program");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                showKilometers(meters);
            } else if (choice == 2) {
                showInches(meters);
            } else if (choice == 3) {
                showFeet(meters);
            } else if (choice == 4) {
                System.out.println("Exiting the program!");
            } else {
                System.out.println("Invalid choice! Please enter 1-4.");
            }
        }
    }
}
