import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<TaxRecord> records = new ArrayList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        System.out.println("=== Tax Administration System 26991 ===");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> createTaxRecord();
                case "2" -> declareIncome();
                case "3" -> assessTax();
                case "4" -> makePayment();
                case "5" -> viewRecords();
                case "6" -> running = false;
                default -> System.out.println("Invalid option. Choose 1-6.");
            }
        }
        System.out.println("Exiting. Goodbye!");
        System.out.println("==== 26991 ====");
    }

    private static void printMenu() {
        System.out.println("\n1. Create Taxpayer Record\n2. Declare Income\n3. Assess Tax\n4. Make Payment\n5. View All Records\n6. Exit\nChoose: ");
    }

    private static void createTaxRecord() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("NID: ");
            String nid = scanner.nextLine().trim();
            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Company (or '-' if none): ");
            String company = scanner.nextLine().trim();
            if (company.equals("-")) company = "N/A";
            System.out.print("Monthly Salary: ");
            double salary = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Declared Annual Income: ");
            double declared = Double.parseDouble(scanner.nextLine().trim());

            TaxRecord tr = new TaxRecord(name, nid, age, company, salary, declared);
            tr.id = nextId++;
            records.add(tr);
            System.out.println("Record created: " + tr);
        } catch (NumberFormatException nfe) {
            System.out.println("Invalid number. Please try again.");
        } catch (TaxDataException tde) {
            System.out.println("Validation error: " + tde.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    private static TaxRecord findByNid(String nid) {
        for (TaxRecord r : records) if (r.getNid().equals(nid)) return r;
        return null;
    }

    private static void declareIncome() {
        System.out.println("==== 26991 ====");
        System.out.print("Enter NID to update declared income: ");
        String nid = scanner.nextLine().trim();
        TaxRecord r = findByNid(nid);
        if (r == null) { System.out.println("Record not found."); return; }
        try {
            System.out.print("New declared annual income: ");
            double declared = Double.parseDouble(scanner.nextLine().trim());
            r.setDeclaredIncome(declared);
            r.assessTax();
            System.out.println("Updated: " + r);
        } catch (NumberFormatException nfe) {
            System.out.println("Invalid number.");
        } catch (TaxDataException tde) {
            System.out.println("Validation error: " + tde.getMessage());
        }
    }

    private static void assessTax() {
        System.out.println("==== 26991 ====");
        System.out.print("Enter NID to assess tax: ");
        String nid = scanner.nextLine().trim();
        TaxRecord r = findByNid(nid);
        if (r == null) { System.out.println("Record not found."); return; }
        r.assessTax();
        System.out.println("Assessed: assessedTax= " + String.format("%.2f", r.getAssessedTax()) + ", payable= " + String.format("%.2f", r.computePayableTax()));
    }

    private static void makePayment() {
        System.out.println("==== 26991 ====");
        System.out.print("Enter NID to make payment: ");
        String nid = scanner.nextLine().trim();
        TaxRecord r = findByNid(nid);
        if (r == null) { System.out.println("Record not found."); return; }
        try {
            System.out.print("Payment amount: ");
            double amt = Double.parseDouble(scanner.nextLine().trim());
            r.makePayment(amt);
            System.out.println("Payment accepted. Remaining payable: " + String.format("%.2f", r.computePayableTax()));
        } catch (NumberFormatException nfe) {
            System.out.println("Invalid number.");
        } catch (TaxDataException tde) {
            System.out.println("Payment error: " + tde.getMessage());
        }
    }

    private static void viewRecords() {
        if (records.isEmpty()) {
            System.out.println("No records yet.");
            return;
        }
        System.out.println("--- All Tax Records 26991---");
        for (TaxRecord r : records) {
            System.out.println(r);
        }
    }
}
