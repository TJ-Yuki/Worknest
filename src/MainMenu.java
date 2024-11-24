import java.util.Scanner;

public class MainMenu {
    private static Scanner scanner = new Scanner(System.in);

    public static void showMenu() {
        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Employee Management");
            System.out.println("2. Task Assignment");
            System.out.println("3. Payroll Management");
            System.out.println("4. About Page");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> EmployeeManager.manageEmployees();
                case 2 -> TaskAssignmentModule.manageTasks();
                case 3 -> PayrollManager.managePayroll();
                case 4 -> AboutPage.displayAboutPage();
                case 5 -> {
                    System.out.println("Logged out.");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}


