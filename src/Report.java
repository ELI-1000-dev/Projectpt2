import java.util.ArrayList;
import java.util.Scanner;

public class Report {
    private static ArrayList<Report> reportList = new ArrayList<>();

    private String vehicleType;
    private int reportNumber;
    private String insurance;
    private int totalVehicles;

    public Report(String vehicleType, int reportNumber, String insurance, int totalVehicles) {
        this.vehicleType = vehicleType;
        this.reportNumber = reportNumber;
        this.insurance = insurance;
        this.totalVehicles = totalVehicles;
    }

    // Getters
    public String getVehicleType() { return vehicleType; }
    public int getReportNumber() { return reportNumber; }
    public String getInsurance() { return insurance; }
    public int getTotalVehicles() { return totalVehicles; }

    // Setters
    public void setInsurance(String insurance) { this.insurance = insurance; }
    public void setTotalVehicles(int totalVehicles) { this.totalVehicles = totalVehicles; }

    // --- Main Functional Methods ---

    public static void captureReport(Scanner scanner) {
        System.out.println("CAPTURE A NEW VEHICLE INCIDENT REPORT");
        System.out.println("*************************************");

        System.out.print("Enter the type of vehicle(car,bike,truck): ");
        String vehicleType = scanner.nextLine();

        System.out.print("Enter the report number: ");
        int reportNumber = Integer.parseInt(scanner.nextLine());

        String insurance = getValidInsurance(scanner);

        System.out.print("Enter number of vehicles involved in the accident: ");
        int totalVehicles = Integer.parseInt(scanner.nextLine());

        reportList.add(new Report(vehicleType, reportNumber, insurance, totalVehicles));
        System.out.println("Vehicle report captured successfully!\n");
    }

    public static void searchReport(Scanner scanner) {
        System.out.print("Enter the report number to search: ");
        int searchReportNumber = Integer.parseInt(scanner.nextLine());

        Report found = findReportByNumber(searchReportNumber);
        if (found != null) {
            System.out.println("\nReport Found:");
            System.out.println("Vehicle Type: " + found.vehicleType);
            System.out.println("Report Number: " + found.reportNumber);
            System.out.println("Insurance: " + found.insurance);
            System.out.println("Number of Vehicles: " + found.totalVehicles);
        } else {
            System.out.println("Report with number " + searchReportNumber + " was not found!");
        }
    }

    public static void updateReport(Scanner scanner) {
        System.out.print("Enter the report number to update: ");
        int updateId = Integer.parseInt(scanner.nextLine());

        Report found = findReportByNumber(updateId);
        if (found != null) {
            System.out.println("Updating report for vehicle type: " + found.getVehicleType());

            System.out.print("Enter new insurance status (Yes/No): ");
            String newInsurance = scanner.nextLine();
            found.setInsurance(newInsurance);

            System.out.print("Enter new total number of vehicles involved: ");
            int newTotalVehicles = Integer.parseInt(scanner.nextLine());
            found.setTotalVehicles(newTotalVehicles);

            System.out.println("Report updated successfully!");
        } else {
            System.out.println("Report with number " + updateId + " was not found!");
        }
    }

    public static void deleteReport(Scanner scanner) {
        System.out.print("Enter the report number to delete: ");
        int deleteReportNumber = Integer.parseInt(scanner.nextLine());

        Report found = findReportByNumber(deleteReportNumber);
        if (found != null) {
            System.out.print("Are you sure you want to delete report " + deleteReportNumber + "? Type 'Yes' to confirm: ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("Yes")) {
                reportList.remove(found);
                System.out.println("Report with number " + deleteReportNumber + " was deleted!");
            } else {
                System.out.println("Delete operation cancelled.");
            }
        } else {
            System.out.println("Report with number " + deleteReportNumber + " was not found!");
        }
    }

    public static void printReports() {
        System.out.println("\n=== VEHICLE INCIDENT REPORT - 2025 ===");

        if (reportList.isEmpty()) {
            System.out.println("No reports available.");
            return;
        }

        int count = 1;
        for (Report r : reportList) {
            System.out.println("Report #" + count++);
            System.out.println("Vehicle Type: " + r.vehicleType);
            System.out.println("Report Number: " + r.reportNumber);
            System.out.println("Insurance: " + r.insurance);
            System.out.println("Number of Vehicles: " + r.totalVehicles);
            System.out.println("-------------------------------------");
        }
    }

    public static void exitApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }

    // --- Helper Methods ---

    private static Report findReportByNumber(int reportNumber) {
        for (Report r : reportList) {
            if (r.getReportNumber() == reportNumber) {
                return r;
            }
        }
        return null;
    }

    private static String getValidInsurance(Scanner scanner) {
        String insurance;
        do {
            System.out.print("Do you have insurance? (Yes/No): ");
            insurance = scanner.nextLine().trim();
            if (!insurance.equalsIgnoreCase("Yes") && !insurance.equalsIgnoreCase("No")) {
                System.out.println("Invalid input. Please enter 'Yes' or 'No'.");
            }
        } while (!insurance.equalsIgnoreCase("Yes") && !insurance.equalsIgnoreCase("No"));
        return insurance;
    }
}
