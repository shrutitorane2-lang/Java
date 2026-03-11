import java.util.Scanner;

class Employee {
    String name;
    int id;
    double salary;

    void readDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        id = sc.nextInt();

        System.out.print("Enter Employee Salary: ");
        salary = sc.nextDouble();
    }

    void displayDetails() {
        System.out.println("\nEmployee Details");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeDetails {
    public static void main(String[] args) {
        Employee emp = new Employee();

        emp.readDetails();
        emp.displayDetails();
    }
}
