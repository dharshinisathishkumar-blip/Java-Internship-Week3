
import java.util.*;
import java.io.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return id + "," + name + "," + department + "," + salary;
    }
}

public class EmployeeManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Employee e : employees) {
                if (e.id == id) {
                    System.out.println("Employee ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (id <= 0 || name.trim().isEmpty()
                    || department.trim().isEmpty() || salary < 0) {
                throw new IllegalArgumentException("Invalid employee details!");
            }

            employees.add(new Employee(id, name, department, salary));

            System.out.println("Employee added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Enter correct numeric values.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.println("\n--- Employee Records ---");

        for (Employee e : employees) {
            System.out.println("ID: " + e.id);
            System.out.println("Name: " + e.name);
            System.out.println("Department: " + e.department);
            System.out.println("Salary: " + e.salary);
            System.out.println("-----------------------");
        }
    }

    static void saveEmployees() {
        try {
            FileWriter writer = new FileWriter("employees.txt");

            for (Employee e : employees) {
                writer.write(e.toString() + "\n");
            }

            writer.close();

            System.out.println("Employee data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    static void loadEmployees() {
        try {
            File file = new File("employees.txt");

            if (!file.exists()) {
                System.out.println("Employee file not found!");
                return;
            }

            Scanner reader = new Scanner(file);
            employees.clear();

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String department = data[2];
                    double salary = Double.parseDouble(data[3]);

                    employees.add(new Employee(id, name, department, salary));
                }
            }

            reader.close();

            System.out.println("Employee data loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Save Employees");
            System.out.println("4. Load Employees");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addEmployee();
                    break;

                case "2":
                    viewEmployees();
                    break;

                case "3":
                    saveEmployees();
                    break;

                case "4":
                    loadEmployees();
                    break;

                case "5":
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
