import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Latest Vehicle Incident Report-2025");
        System.out.println("************************************************");

        while (running) {
            System.out.println("\nEnter (1) to launch menu or any other key to exit");
            String input = scanner.nextLine();

            if (!input.equals("1")) {
                System.out.println("Goodbye!");
                break;
            }
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new vehicle accident.");
            System.out.println("(2) Search for a Report Number");
            System.out.println("(3) Update Insurance status: ");
            System.out.println("(4) Delete a Report Number");
            System.out.println("(5) Print Vehicle Incident Report-2025");
            System.out.println("(6) Exit Application.");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    Report.captureReport(scanner);
                    break;
                case "2":
                    Report.searchReport(scanner);
                    break;
                case "3":
                    Report.updateReport(scanner);
                    break;
                case "4":
                    Report.deleteReport(scanner);
                    break;
                case "5":
                    Report.printReports();
                    break;
                case "6":
                    Report.exitApplication();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

