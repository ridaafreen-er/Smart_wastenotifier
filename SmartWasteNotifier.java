import java.util.ArrayList;
import java.util.Scanner;

public class SmartWasteNotifier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SmartWasteBin> bins = new ArrayList<>();

        System.out.print("How many bins do you want to monitor? ");
        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
            if (n <= 0) {
                System.out.println("Number of bins must be positive. Exiting.");
                sc.close();
                return;
            }
        } catch (Exception ex) {
            System.out.println("Invalid number. Exiting.");
            sc.close();
            return;
        }

        for (int i = 1; i <= n; i++) {
            System.out.print("Bin " + i + ": use random start level? (y/n): ");
            String ans = sc.nextLine().trim();
            if (ans.equalsIgnoreCase("y") || ans.equalsIgnoreCase("yes")) {
                bins.add(new SmartWasteBin(i));
            } else {
                System.out.print("Enter initial waste level for bin " + i + " (0-100): ");
                try {
                    int lvl = Integer.parseInt(sc.nextLine().trim());
                    bins.add(new SmartWasteBin(i, lvl));
                } catch (Exception e) {
                    System.out.println("Invalid input, using random level.");
                    bins.add(new SmartWasteBin(i));
                }
            }
        }

        // monitoring loop
        while (true) {
            System.out.println("\n--- Smart Waste Collection System ---");
            for (SmartWasteBin bin : bins) {
                bin.increaseWaste();
                bin.displayStatus();
                if (bin.isFull()) {
                    System.out.println("⚠ ALERT: Bin " + bin.binId + " is FULL! Please collect waste.");
                }
            }

            System.out.println("\nEnter Bin ID to clean or 0 to skip:");
            int id;
            try {
                id = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input, skipping.");
                id = 0;
            }

            if (id != 0) {
                boolean found = false;
                for (SmartWasteBin bin : bins) {
                    if (bin.binId == id) {
                        bin.emptyBin();
                        System.out.println("✅ Bin " + id + " has been cleaned.");
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("No bin with ID " + id);
            }

            System.out.println("Continue monitoring? (y/n)");
            String ch = sc.nextLine().trim();
            if (ch.equalsIgnoreCase("n") || ch.equalsIgnoreCase("no")) break;
        }

        sc.close();
        System.out.println("System shutting down...");
    }
}
