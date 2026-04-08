import stockanalysis.experiment.ExperimentRunner;
import stockanalysis.experiment.ExperimentResult;
import stockanalysis.model.Stock;
import stockanalysis.util.CSVReader;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the Stock Market Priority Queue Analysis System.
 *
 * Allows the user to select dataset size and runs a performance comparison
 * between heap, sorted, and unsorted priority queues.
 */
public class Main {

    public static void main(String[] args) {

        // ===== Console Colors =====
        final String RESET = "\u001B[0m";
        final String CYAN = "\u001B[36m";
        final String GREEN = "\u001B[32m";
        final String YELLOW = "\u001B[33m";
        final String PURPLE = "\u001B[35m";
        final String RED = "\u001B[31m";

        Scanner scanner = new Scanner(System.in);

        System.out.println(CYAN +
                "========================================================");
        System.out.println("      STOCK MARKET PRIORITY QUEUE ANALYSIS SYSTEM");
        System.out.println("========================================================" + RESET);

        System.out.println(PURPLE +
                "\nHeap vs Sorted vs Unsorted Priority Queue Comparison" + RESET);

        // ===== Load Dataset =====
        String filePath = "src/data/AAPL.csv";

        System.out.println(YELLOW + "\nLoading dataset..." + RESET);

        List<Stock> allStocks = CSVReader.readStocks(filePath);

        if (allStocks.isEmpty()) {
            System.out.println(RED +
                    "\nError: No data loaded. Check file path or dataset format." + RESET);
            return;
        }

        System.out.println(GREEN + "Dataset loaded successfully!" + RESET);
        System.out.println("Total records available: " + allStocks.size());

        // ===== Dataset Selection =====
        System.out.println(YELLOW + "\nSelect Dataset Size:" + RESET);
        System.out.println("1 - 100 records");
        System.out.println("2 - 1,000 records");
        System.out.println("3 - 5,000 records");
        System.out.println("4 - 9,900 records");
        System.out.print("Enter choice: ");

        int choice = scanner.nextInt();

        int size;

        switch (choice) {
            case 1:
                size = 100;
                break;
            case 2:
                size = 1000;
                break;
            case 3:
                size = 5000;
                break;
            case 4:
                size = 9900;
                break;
            default:
                System.out.println(RED + "Invalid choice. Defaulting to 100." + RESET);
                size = 100;
        }

        if (size > allStocks.size()) {
            System.out.println(RED + "Not enough data for selected size." + RESET);
            return;
        }

        List<Stock> subset = new ArrayList<>(allStocks.subList(0, size));

        System.out.println(CYAN +
                "\n========================================================");
        System.out.println("              RUNNING EXPERIMENT");
        System.out.println("========================================================" + RESET);

        System.out.println(PURPLE + "\nDataset Size: " + size + RESET);

        // ===== Run Experiment =====
        ExperimentResult result = ExperimentRunner.run(subset);

        System.out.println("\n=== PERFORMANCE RESULTS ===");
        System.out.println("Heap PQ Time:     " + result.getHeapTime() + " ns");
        System.out.println("Sorted PQ Time:   " + result.getSortedTime() + " ns");
        System.out.println("Unsorted PQ Time: " + result.getUnsortedTime() + " ns");

        System.out.println("\nRelative Performance:");
        System.out.printf("Sorted vs Heap:   %.2fx slower%n", result.getSortedVsHeapRatio());
        System.out.printf("Unsorted vs Heap: %.2fx slower%n", result.getUnsortedVsHeapRatio());

        System.out.println(GREEN +
                "\n========================================================");
        System.out.println("     EXPERIMENT COMPLETED SUCCESSFULLY");
        System.out.println("========================================================" + RESET);

        scanner.close();
    }
}