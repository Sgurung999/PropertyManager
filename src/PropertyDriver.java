/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Console driver that shows a menu to add properties to a
 *              ManagementCompany, list them and show the total rent.
 * Due: 12/20/2026
 * Platform/compiler: Eclipse IDE / Java
 * I pledge that I have completed the programming assignment
 * independently. I have not copied the code from a student or
 * any source. I have not given my code to any student.
 * Print your Name here: Samik Gurung
 */

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class PropertyDriver {
    private static final String LINE = "====================================";

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ManagementCompany company = new ManagementCompany("Campus Realty", "123-45-6789");
        try {
            boolean running = true;
            while (running) {
                showMenu();
                String choice = input.nextLine().trim();
                switch (choice) {
                    case "1":
                        addProperty(input, company);
                        break;
                    case "2":
                        System.out.println(company);
                        break;
                    case "3":
                        System.out.println(String.format(Locale.US, "Total rent: $%.2f", company.totalRent()));
                        break;
                    case "4":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Enter a number from 1 to 4.");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println();
        }
        ManagementCompany backup = new ManagementCompany(company);
        System.out.println(String.format(Locale.US,
                "Backup copy of %s made. Properties: %d, total rent: $%.2f.",
                backup.getName(), backup.getPropertyCount(), backup.totalRent()));
        System.out.println("Programmer: Samik Gurung");
    }

   
    private static void showMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("Assignment 4: Property Manager");
        System.out.println(LINE);
        System.out.println("1 - Add Property");
        System.out.println("2 - Display All Properties");
        System.out.println("3 - Show Total Rent");
        System.out.println("4 - Exit");
        System.out.print("Enter choice (1-4): ");
    }

    private static void addProperty(Scanner input, ManagementCompany company) {
        System.out.print("Enter property name: ");
        String name = input.nextLine().trim();
        System.out.print("Enter city: ");
        String city = input.nextLine().trim();
        double rent = readRent(input);
        System.out.print("Enter owner name: ");
        String owner = input.nextLine().trim();

        int index = company.addProperty(new Property(name, city, rent, owner));
        if (index < 0) {
            System.out.println("The company is full. No more than "
                    + ManagementCompany.MAX_PROPERTIES + " properties can be added.");
        } else {
            System.out.println("Property added at index " + index + ".");
        }
    }

 
    private static double readRent(Scanner input) {
        while (true) {
            System.out.print("Enter monthly rent: ");
            try {
                double rent = Double.parseDouble(input.nextLine().trim());
                if (rent >= 0 && !Double.isNaN(rent) && !Double.isInfinite(rent)) {
                    return rent;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Invalid rent. Enter a number that is 0 or more.");
        }
    }
}
