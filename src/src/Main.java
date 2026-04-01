package src;

import stockanalysis.experiment.ExperimentRunner;
import stockanalysis.model.Stock;
import stockanalysis.util.CSVReader;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // ===== Console Colors =====
        final String RESET = "\u001B[0m";
        final String CYAN = "\u001B[36m";
        final String GREEN = "\u001B[32m";
        final String YELLOW = "\u001B[33m";
        final String PURPLE = "\u001B[35m";
        final String RED = "\u001B[31m";

        // ===== Header =====
        System.out.println(CYAN +
                "========================================================");
        System.out.println("      STOCK MARKET PRIORITY QUEUE ANALYSIS SYSTEM");
        System.out.println("========================================================" + RESET);

        System.out.println(PURPLE +
                "\nHeap vs Sorted vs Unsorted Priority Queue Comparison" + RESET);

        // ===== Dataset Path =====
        String filePath = "src/data/AAPL.csv";

        System.out.println(YELLOW + "\nLoading dataset..." + RESET);

        // ===== Load Data =====
        List<Stock> stocks = CSVReader.readStocks(filePath);

        if (stocks.isEmpty()) {
            System.out.println(RED +
                    "\nError: No data loaded. Check file path or dataset format." + RESET);
            return;
        }

        System.out.println(GREEN +
                "Dataset loaded successfully!" + RESET);
        System.out.println("Total records: " + stocks.size());

        System.out.println(CYAN +
                "\n========================================================");
        System.out.println("              RUNNING EXPERIMENTS");
        System.out.println("========================================================" + RESET);

        // ===== Run Experiments =====
        ExperimentRunner.run(stocks);

        // ===== Footer =====
        System.out.println(GREEN +
                "\n========================================================");
        System.out.println("     EXPERIMENT COMPLETED SUCCESSFULLY");
        System.out.println("========================================================" + RESET);
    }
}