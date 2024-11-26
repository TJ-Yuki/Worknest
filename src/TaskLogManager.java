import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Scanner;

public class TaskLogManager {
    private static Scanner scanner = new Scanner(System.in);

    public static void startTask(int taskId, int employeeId, double hourlyRate) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "INSERT INTO task_logs (task_id, employee_id, start_time, hourly_rate) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, taskId);
            stmt.setInt(2, employeeId);
            stmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            stmt.setDouble(4, hourlyRate);
            stmt.executeUpdate();
            System.out.println("Task started successfully.");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void endTask(int taskId, int employeeId) {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "UPDATE task_logs SET end_time = ? WHERE task_id = ? AND employee_id = ? AND end_time IS NULL";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
            stmt.setInt(2, taskId);
            stmt.setInt(3, employeeId);
            int updatedRows = stmt.executeUpdate();

            if (updatedRows > 0) {
                System.out.println("Task ended successfully.");
            } else {
                System.out.println("No active task found for this employee and task.");
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
//Di na need class na to pwede na tangalin sa code kasi wla na time based tasks
