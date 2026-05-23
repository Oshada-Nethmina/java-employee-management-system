import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagementSystem {
    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    // Add Employee
    public static void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Employee Salary: ");
        double salary = scanner.nextDouble();

        employees.add(new Employee(id, name, salary));

        System.out.println("Employee Added Successfully!");
    }

    // View Employees
    public static void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n===== EMPLOYEE LIST =====");

        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    // Search Employee
    public static void searchEmployee() {

        System.out.print("Enter Employee ID to Search: ");
        int id = scanner.nextInt();

        for (Employee emp : employees) {

            if (emp.getId() == id) {
                System.out.println("Employee Found:");
                System.out.println(emp);
                return;
            }
        }

        System.out.println("Employee not found.");
    }

    // Update Employee
    public static void updateEmployee() {

        System.out.print("Enter Employee ID to Update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Employee emp : employees) {

            if (emp.getId() == id) {

                System.out.print("Enter New Name: ");
                String newName = scanner.nextLine();

                System.out.print("Enter New Salary: ");
                double newSalary = scanner.nextDouble();

                emp.setName(newName);
                emp.setSalary(newSalary);

                System.out.println("Employee Updated Successfully!");
                return;
            }
        }

        System.out.println("Employee not found.");
    }

    // Delete Employee
    public static void deleteEmployee() {

        System.out.print("Enter Employee ID to Delete: ");
        int id = scanner.nextInt();

        for (Employee emp : employees) {

            if (emp.getId() == id) {

                employees.remove(emp);

                System.out.println("Employee Deleted Successfully!");
                return;
            }
        }

        System.out.println("Employee not found.");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("    EMPLOYEE MANAGEMENT SYSTEM   ");
            System.out.println("=================================");

            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    deleteEmployee();
                    break;

                case 6:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
