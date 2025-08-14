import java.util.ArrayList;
import java.util.Scanner;

 class Employee {
    int id;
    String name;
    String position;
    double salary;

    Employee(int id, String name, String position, double salary) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Position: " + position + " | Salary: " + salary);
    }
}

public class EmployeeManagementSystem {
    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            while (!sc.hasNextInt()) { System.out.print("Enter a number (1-4): "); sc.next(); }
            choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        while (!sc.hasNextInt()) { System.out.print("Enter a valid integer ID: "); sc.next(); }
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Position: ");
        String position = sc.nextLine();

        System.out.print("Enter Salary: ");
        while (!sc.hasNextDouble()) { System.out.print("Enter a valid salary: "); sc.next(); }
        double salary = sc.nextDouble();

        employees.add(new Employee(id, name, position, salary));
        System.out.println("Employee Added Successfully!");
    }

    static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
        } else {
            System.out.println("\n--- Employee List ---");
            for (Employee emp : employees) emp.display();
        }
    }

    static void searchEmployee() {
        System.out.print("Enter Employee ID to search: ");
        while (!sc.hasNextInt()) { System.out.print("Enter a valid integer ID: "); sc.next(); }
        int id = sc.nextInt();

        boolean found = false;
        for (Employee emp : employees) {
            if (emp.id == id) {
                emp.display();
                found = true;
                break;
            }
        }

        // FIXED: previously was `if (found = false)` (assignment). Now correctly checks condition.
        if (!found) {
            System.out.println("Employee not found!");
        }
    }
}
