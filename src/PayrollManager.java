import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PayrollManager {

    public static void calculateAndUpdateWages(int employeeId) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT TIMESTAMPDIFF(HOUR, start_time, end_time) AS hours_worked, hourly_rate " +
                    "FROM task_logs WHERE employee_id = ? AND end_time IS NOT NULL";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employeeId);
            ResultSet rs = stmt.executeQuery();

            double totalWages = 0;

            while (rs.next()) {
                int hoursWorked = rs.getInt("hours_worked");
                double hourlyRate = rs.getDouble("hourly_rate");
                totalWages += hoursWorked * hourlyRate;
            }

            String updateSql = "INSERT INTO payroll (employee_id, total_wages) VALUES (?, ?) " +
                    "ON DUPLICATE KEY UPDATE total_wages = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setInt(1, employeeId);
            updateStmt.setDouble(2, totalWages);
            updateStmt.setDouble(3, totalWages);
            updateStmt.executeUpdate();

            System.out.println("Payroll updated for employee ID: " + employeeId);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void viewPayroll(int employeeId) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT total_wages FROM payroll WHERE employee_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, employeeId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("Total Wages for Employee ID " + employeeId + ": " + rs.getDouble("total_wages"));
            } else {
                System.out.println("No payroll records found for this employee.");
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}

