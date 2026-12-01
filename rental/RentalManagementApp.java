package rental;

import java.util.Scanner;

public class RentalManagementApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many rental records do you want to enter? ");
        int count = scanner.nextInt();
        scanner.nextLine(); // Consume leftover newline

        RentalProperty[] properties = new RentalProperty[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Enter Details for Rental #" + (i + 1) + " ---");

            System.out.print("Enter tenant name: ");
            String tenantName = scanner.nextLine();

            System.out.print("Enter property unit: ");
            String propertyUnit = scanner.nextLine();

            System.out.print("Enter monthly rent: ");
            double monthlyRent = scanner.nextDouble();

            System.out.print("Enter lease months: ");
            int leaseMonths = scanner.nextInt();

            System.out.print("Enter paid amount: ");
            double paidAmount = scanner.nextDouble();
            scanner.nextLine(); // Consume leftover newline for next iteration

            properties[i] = new RentalProperty(tenantName, monthlyRent, leaseMonths, propertyUnit, paidAmount);
        }

        System.out.println("\n=== Rental Summary ===");
        for (int i = 0; i < properties.length; i++) {
            System.out.println(properties[i].dispRentalInfo());
        }

        scanner.close();
    }
}
