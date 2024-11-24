import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class TaskAssignmentModule {
    private static final Scanner scanner = new Scanner(System.in);

    public static void manageTasks() {
        System.out.println("\n--- Task Management ---");
        System.out.println("1. Create Task");
        System.out.println("2. Assign Task to Employee");
        System.out.println("3. Unassign Tasks");
        System.out.println("4. End Task");
        System.out.println("5. Back to Main Menu");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1 -> createTask();
            case 2 -> assignTask();
            case 3 -> unassignTasks();
            case 4 -> endTask();
            case 5 -> System.out.println("Returning to Main Menu...");
            default -> System.out.println("Invalid option.");
        }
    }

    private static void createTask() {
        System.out.print("Enter Task Name: ");
        String taskName = scanner.nextLine();

        System.out.print("Enter Task Description: ");
        String taskDescription = scanner.nextLine();

        System.out.print("Enter Hourly Rate: ");
        double hourlyRate = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO tasks (task_name, task_description, hourly_rate) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, taskName);
            stmt.setString(2, taskDescription);
            stmt.setDouble(3, hourlyRate);

            stmt.executeUpdate();
            System.out.println("Task created successfully.");
        } catch (SQLException e) {
            System.err.println("Error creating task: " + e.getMessage());
        }
    }

    private static void assignTask() {
        System.out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (!employeeExists(employeeId)) {
            System.out.println("Error: Employee with ID " + employeeId + " does not exist.");
            return;
        }

        System.out.println("\nAvailable Tasks:");
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT id, task_name, hourly_rate FROM tasks";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                System.out.printf("Task ID: %d, Name: %s, Hourly Rate: %.2f\n",
                        rs.getInt("id"), rs.getString("task_name"), rs.getDouble("hourly_rate"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching tasks: " + e.getMessage());
            return;
        }

        System.out.print("\nEnter Task ID to assign: ");
        int taskId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO task_assignments (employee_id, task_id) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employeeId);
            stmt.setInt(2, taskId);

            stmt.executeUpdate();
            System.out.println("Task assigned successfully to Employee ID " + employeeId);
        } catch (SQLException e) {
            System.err.println("Error assigning task: " + e.getMessage());
        }
    }

    private static void unassignTasks() {
        System.out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (!employeeExists(employeeId)) {
            System.out.println("Error: Employee with ID " + employeeId + " does not exist.");
            return;
        }

        System.out.println("\n1. Remove a single task");
        System.out.println("2. Remove all tasks");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice == 1) {
            System.out.print("Enter Task ID to unassign: ");
            int taskId = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            try (Connection conn = DatabaseManager.getConnection()) {
                String sql = "DELETE FROM task_assignments WHERE employee_id = ? AND task_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, employeeId);
                stmt.setInt(2, taskId);

                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    System.out.println("Task unassigned successfully.");
                } else {
                    System.out.println("Task was not assigned to this employee.");
                }
            } catch (SQLException e) {
                System.err.println("Error unassigning task: " + e.getMessage());
            }
        } else if (choice == 2) {
            try (Connection conn = DatabaseManager.getConnection()) {
                String sql = "DELETE FROM task_assignments WHERE employee_id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, employeeId);

                stmt.executeUpdate();
                System.out.println("All tasks unassigned successfully.");
            } catch (SQLException e) {
                System.err.println("Error unassigning tasks: " + e.getMessage());
            }
        } else {
            System.out.println("Invalid option.");
        }
    }

    private static void endTask() {
        System.out.print("Enter Task ID to end: ");
        int taskId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        try (Connection conn = DatabaseManager.getConnection()) {
            String sqlDeleteAssignments = "DELETE FROM task_assignments WHERE task_id = ?";
            PreparedStatement stmtDeleteAssignments = conn.prepareStatement(sqlDeleteAssignments);
            stmtDeleteAssignments.setInt(1, taskId);
            stmtDeleteAssignments.executeUpdate();

            String sqlDeleteTask = "DELETE FROM tasks WHERE id = ?";
            PreparedStatement stmtDeleteTask = conn.prepareStatement(sqlDeleteTask);
            stmtDeleteTask.setInt(1, taskId);
            stmtDeleteTask.executeUpdate();

            System.out.println("Task ended and removed from the database.");
        } catch (SQLException e) {
            System.err.println("Error ending task: " + e.getMessage());
        }
    }

    private static boolean employeeExists(int employeeId) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT 1 FROM employees WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employeeId);
            ResultSet rs = stmt.executeQuery();

            return rs.next();
        } catch (SQLException e) {
            System.err.println("Error checking employee existence: " + e.getMessage());
            return false;
        }
    }
}
