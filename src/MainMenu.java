import java.util.Scanner;

public class MainMenu {
    private static Scanner scanner = new Scanner(System.in);

    public static void showMenu() {
        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Employee Management");
            System.out.println("2. Task Assignment");
            System.out.println("3. Payroll Management");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> EmployeeManager.manage();
                case 2 -> TaskAssignmentModule.assignTasks();
                case 3 -> payrollMenu();
                case 4 -> {
                    System.out.println("Logged out.");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void payrollMenu() {
        System.out.println("\n--- Payroll Management ---");
        System.out.println("1. View Payroll");
        System.out.println("2. Calculate Payroll");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Employee ID: ");
        int employeeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1 -> PayrollManager.viewPayroll(employeeId);
            case 2 -> PayrollManager.calculateAndUpdateWages(employeeId);
            default -> System.out.println("Invalid option.");
        }
    }
}


