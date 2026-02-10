

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1. Add New Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Update Item");
            System.out.println("4. Display All Items");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Item ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Item Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = scanner.nextInt();

                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();

                    Item item = new Item(id, name, quantity, price);
                    inventory.addItem(item);
                    break;

                case 2:
                    System.out.print("Enter Item ID to remove: ");
                    int removeId = scanner.nextInt();
                    inventory.removeItem(removeId);
                    break;

                case 3:
                    System.out.print("Enter Item ID to update: ");
                    int updateId = scanner.nextInt();

                    System.out.print("Enter New Quantity: ");
                    int newQuantity = scanner.nextInt();

                    System.out.print("Enter New Price: ");
                    double newPrice = scanner.nextDouble();

                    inventory.updateItem(updateId, newQuantity, newPrice);
                    break;

                case 4:
                    inventory.displayItems();
                    break;

                case 5:
                    System.out.println("Exiting application. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}