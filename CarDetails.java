import java.util.Scanner;

class Car {
    String name;
    String brand;
    double price;

    void readDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Car Name: ");
        name = sc.nextLine();

        System.out.print("Enter Car Brand: ");
        brand = sc.nextLine();

        System.out.print("Enter Car Price: ");
        price = sc.nextDouble();
    }

    void displayDetails() {
        System.out.println("\nCar Details");
        System.out.println("Car Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
    }
}

public class CarDetails {
    public static void main(String[] args) {
        Car car = new Car();

        car.readDetails();
        car.displayDetails();
    }
}