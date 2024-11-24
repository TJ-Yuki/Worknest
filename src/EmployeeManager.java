import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EmployeeManager {
    private static final Scanner scanner = new Scanner(System.in);

    public static void manageEmployees() {
        while (true) {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. View Employees");
            System.out.println("2. Add Employee");
            System.out.println("3. Remove Employee");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> viewEmployees();
                case 2 -> addEmployee();
                case 3 -> removeEmployee();
                case 4 -> {
                    System.out.println("Returning to Main Menu...");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public static void viewEmployees() {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = """
                    SELECT e.id AS employee_id, e.name AS employee_name, e.role, e.date_joined, e.salary,
                           t.task_name, t.task_description
                    FROM employees e
                    LEFT JOIN task_assignments ta ON e.id = ta.employee_id
                    LEFT JOIN tasks t ON ta.task_id = t.id
                    ORDER BY e.id;
                    """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\n--- Employee List ---");
            while (rs.next()) {
                int employeeId = rs.getInt("employee_id");
                String employeeName = rs.getString("employee_name");
                String role = rs.getString("role");
                String dateJoined = rs.getDate("date_joined").toString();
                double salary = rs.getDouble("salary");
                String taskName = rs.getString("task_name");
                String taskDescription = rs.getString("task_description");

                System.out.println("ID: " + employeeId);
                System.out.println("Name: " + employeeName);
                System.out.println("Role: " + role);
                System.out.println("Date Joined: " + dateJoined);
                System.out.println("Salary: " + salary);
                if (taskName != null) {
                    System.out.println("Assigned Task: " + taskName);
                    System.out.println("Task Description: " + taskDescription);
                } else {
                    System.out.println("Assigned Task: None");
                }
                System.out.println("-----------------------------------");
            }
        } catch (SQLException e) {
            System.err.println("Error fetching employee data: " + e.getMessage());
        }
    }

    public static void addEmployee() {
        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Employee Role: ");
        String role = scanner.nextLine();

        System.out.print("Enter Joining Date (YYYY-MM-DD): ");
        String dateJoined = scanner.nextLine();

        System.out.print("Enter Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO employees (name, role, date_joined, salary) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setString(2, role);
            stmt.setString(3, dateJoined);
            stmt.setDouble(4, salary);

            stmt.executeUpdate();
            System.out.println("Employee added successfully.");
        } catch (SQLException e) {
            System.err.println("Error adding employee: " + e.getMessage());
        }
    }

    public static void removeEmployee() {
        System.out.print("Enter Employee ID to Remove: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "DELETE FROM employees WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employeeId);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Employee removed successfully.");
            } else {
                System.out.println("Employee with ID " + employeeId + " does not exist.");
            }
        } catch (SQLException e) {
            System.err.println("Error removing employee: " + e.getMessage());
        }
    }
}
