import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EmployeeManager {
    private static Scanner scanner = new Scanner(System.in);

    public static void manage() {
        System.out.println("\n--- Employee Management ---");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employees");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> addEmployee();
            case 2 -> viewEmployees();
            default -> System.out.println("Invalid option.");
        }
    }

    private static void addEmployee() {
        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();

        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO employees (name) VALUES (?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.executeUpdate();
            System.out.println("Employee added successfully.");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void viewEmployees() {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT e.id, e.name, ta.task_name FROM employees e " +
                    "LEFT JOIN task_assignments ta ON e.id = ta.employee_id";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") +
                        ", Task: " + (rs.getString("task_name") == null ? "No task" : rs.getString("task_name")));
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
