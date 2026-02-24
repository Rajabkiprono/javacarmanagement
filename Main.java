package org.carmanagement;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        CarService service = new CarService();

        int choice;

        do {
            System.out.println("\n=== CAR MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Car");
            System.out.println("2. View Cars");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Brand: ");
                    String brand = scanner.nextLine();

                    System.out.print("Enter Model: ");
                    String model = scanner.nextLine();

                    System.out.print("Enter Year: ");
                    int year = scanner.nextInt();

                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();

                    Car car = new Car(brand, model, year, price);
                    service.addCar(car);
                    break;

                case 2:
                    service.viewCars();
                    break;

                case 3:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        scanner.close();
    }
}
