public class AboutPage {

    // Information about the admin and developers
    private static final String adminDescription = "Admin: System Administrator\n" +
            "Role: Oversees the operation of the WorkNest system.\n" +
            "Responsibilities: Manages user accounts, tasks, and system settings.\n" +
            "Contact: admin@worknest.com"; //pwede tangalin

    private static final String developerDescription = "Developers: \n" +
            "1. Tristian James Cabalar - Backend Developer\n" +
            "2. John Michael Palaganas - Frontend Developer\n" +
            "3. Klent Charlo Obsioma - Lead Developer and Tester\n" +
            "Contact: devteam@worknest.com";//need pa ba mga email whaahaha


    public static void displayAboutPage() {
        System.out.println("\n--- About WorkNest ---");
        System.out.println(adminDescription);
        System.out.println("\n--- Developer Information ---");
        System.out.println(developerDescription);
        System.out.println("\n--- End of About Page ---");
    }
}
