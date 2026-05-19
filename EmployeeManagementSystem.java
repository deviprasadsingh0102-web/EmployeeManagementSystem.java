import java.util.*;

class Employee {
    String id, name, department, position;
    double salary;

    Employee(String id, String name, String department, String position, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        this.salary = salary;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + department + " | " + position + " | " + salary);
    }
}

public class EmployeeManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: deleteEmployee(); break;
                case 5: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void addEmployee() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Position: ");
        String pos = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        employees.add(new Employee(id, name, dept, pos, salary));
        System.out.println("✅ Employee added!");
    }

    static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        for (Employee e : employees) {
            e.display();
        }
    }

    static void searchEmployee() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        for (Employee e : employees) {
            if (e.id.equals(id)) {
                e.display();
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    static void deleteEmployee() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        for (Employee e : employees) {
            if (e.id.equals(id)) {
                employees.remove(e);
                System.out.println("✅ Deleted!");
                return;
            }
        }
        System.out.println("Employee not found!");
    }
}