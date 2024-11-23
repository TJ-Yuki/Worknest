import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class TaskAssignmentModule {
    private static Scanner scanner = new Scanner(System.in);

    public static void assignTasks() {
        System.out.println("\n--- Task Assignment ---");
        System.out.println("1. Assign a Task to an Employee");
        System.out.println("2. Start a Task");
        System.out.println("3. End a Task");
        System.out.println("4. Back to Main Menu");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1 -> assignTaskToEmployee();
            case 2 -> startTask();
            case 3 -> endTask();
            case 4 -> System.out.println("Returning to Main Menu...");
            default -> System.out.println("Invalid option.");
        }
    }

    private static void assignTaskToEmployee() {
        System.out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (!employeeExists(employeeId)) {
            System.out.println("Error: Employee with ID " + employeeId + " does not exist.");
            return;
        }

        System.out.print("Enter Task Name: ");
        String taskName = scanner.nextLine();

        System.out.print("Enter Task Description: ");
        String taskDescription = scanner.nextLine();

        System.out.print("Enter Hourly Rate for this Task: ");
        double hourlyRate = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO task_assignments (employee_id, task_name, task_description, hourly_rate) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employeeId);
            stmt.setString(2, taskName);
            stmt.setString(3, taskDescription);
            stmt.setDouble(4, hourlyRate);

            stmt.executeUpdate();
            System.out.println("Task successfully assigned to Employee ID " + employeeId);
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void startTask() {
        System.out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (!employeeExists(employeeId)) {
            System.out.println("Error: Employee with ID " + employeeId + " does not exist.");
            return;
        }

        System.out.print("Enter Task ID: ");
        int taskId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        double hourlyRate = getTaskHourlyRate(taskId);
        if (hourlyRate == -1) {
            System.out.println("Error: Task with ID " + taskId + " does not exist or is not assigned.");
            return;
        }

        TaskLogManager.startTask(taskId, employeeId, hourlyRate);
    }

    private static void endTask() {
        System.out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (!employeeExists(employeeId)) {
            System.out.println("Error: Employee with ID " + employeeId + " does not exist.");
            return;
        }

        System.out.print("Enter Task ID: ");
        int taskId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        TaskLogManager.endTask(taskId, employeeId);
    }

    private static boolean employeeExists(int employeeId) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT 1 FROM employees WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employeeId);
            ResultSet rs = stmt.executeQuery();

            return rs.next(); // True if employee exists, false otherwise
        } catch (SQLException e) {
            System.err.println("Error checking employee existence: " + e.getMessage());
            return false;
        }
    }

    private static double getTaskHourlyRate(int taskId) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT hourly_rate FROM task_assignments WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, taskId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("hourly_rate");
            }
        } catch (SQLException e) {
            System.err.println("Error fetching task hourly rate: " + e.getMessage());
        }

        return -1; // Return -1 if task doesn't exist
    }
}

