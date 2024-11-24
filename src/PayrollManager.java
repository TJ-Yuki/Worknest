import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PayrollManager {
    private static final Scanner scanner = new Scanner(System.in);

    public static void managePayroll() {
        while (true) {
            System.out.println("\n--- Payroll Management ---");
            System.out.println("1. View Payroll for All Employees");
            System.out.println("2. View Payroll for a Specific Employee");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> viewAllPayroll();
                case 2 -> viewSpecificEmployeePayroll();
                case 3 -> {
                    System.out.println("Returning to Main Menu...");
                    return; // Exit to the main menu
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public static void viewAllPayroll() {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = """
                    SELECT e.id AS employee_id, e.name AS employee_name, t.task_name, t.hourly_rate,
                           SUM(TIMESTAMPDIFF(HOUR, tl.start_time, tl.end_time)) AS total_hours,
                           (t.hourly_rate * SUM(TIMESTAMPDIFF(HOUR, tl.start_time, tl.end_time))) AS total_pay
                    FROM employees e
                    JOIN task_assignments ta ON e.id = ta.employee_id
                    JOIN tasks t ON ta.task_id = t.id
                    JOIN task_logs tl ON tl.task_id = t.id AND tl.employee_id = e.id
                    GROUP BY e.id, t.id;
                    """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            System.out.println("\n--- Payroll Records for All Employees ---");
            while (rs.next()) {
                displayPayrollDetails(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching payroll data: " + e.getMessage());
        }
    }

    public static void viewSpecificEmployeePayroll() {
        System.out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = """
                    SELECT e.id AS employee_id, e.name AS employee_name, t.task_name, t.hourly_rate,
                           SUM(TIMESTAMPDIFF(HOUR, tl.start_time, tl.end_time)) AS total_hours,
                           (t.hourly_rate * SUM(TIMESTAMPDIFF(HOUR, tl.start_time, tl.end_time))) AS total_pay
                    FROM employees e
                    JOIN task_assignments ta ON e.id = ta.employee_id
                    JOIN tasks t ON ta.task_id = t.id
                    JOIN task_logs tl ON tl.task_id = t.id AND tl.employee_id = e.id
                    WHERE e.id = ?
                    GROUP BY t.id;
                    """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employeeId);
            ResultSet rs = stmt.executeQuery();

            double totalSalary = 0.0;
            System.out.println("\n--- Payroll Records for Employee ID: " + employeeId + " ---");
            boolean recordsFound = false;

            while (rs.next()) {
                recordsFound = true;
                displayPayrollDetails(rs);
                totalSalary += rs.getDouble("total_pay");
            }

            if (!recordsFound) {
                System.out.println("No payroll records found for Employee ID: " + employeeId);
            } else {
                System.out.println("Total Salary for Employee ID " + employeeId + ": " + totalSalary);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching payroll data: " + e.getMessage());
        }
    }

    private static void displayPayrollDetails(ResultSet rs) throws SQLException {
        int employeeId = rs.getInt("employee_id");
        String employeeName = rs.getString("employee_name");
        String taskName = rs.getString("task_name");
        double hourlyRate = rs.getDouble("hourly_rate");
        int totalHours = rs.getInt("total_hours");
        double totalPay = rs.getDouble("total_pay");

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Task: " + taskName);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Total Hours Worked: " + totalHours);
        System.out.println("Total Pay: " + totalPay);
        System.out.println("-----------------------------------");
    }
}
