package stockanalysis.experiment;

import stockanalysis.analyzer.HeapStockAnalyzer;
import stockanalysis.analyzer.SortedStockAnalyzer;
import stockanalysis.analyzer.UnsortedStockAnalyzer;
import stockanalysis.model.Stock;

import java.util.List;

/**
 * Executes performance experiments for different priority queue implementations.
 *
 * <p>This class benchmarks the execution time of three approaches:
 * heap-based, sorted, and unsorted priority queues. It measures the
 * total time required to insert stock data and retrieve the top k elements.</p>
 *
 * <p>Execution time is measured using {@code System.nanoTime()}, which provides
 * high-resolution timing suitable for performance evaluation.</p>
 *
 * This class is part of the experiment layer of the system.
 */
public class ExperimentRunner {

    /**
     * Runs performance comparisons on the provided stock dataset.
     *
     * <p>The method performs the following steps for each implementation:
     * <ul>
     *     <li>Insert all stock records into the priority queue</li>
     *     <li>Extract the top k performing stocks</li>
     *     <li>Measure total execution time</li>
     * </ul>
     *
     * The results are then passed to the {@link ComparisonReport} class
     * for output and analysis.
     *
     * @param stocks the list of stock records to analyse
     */
    public static void run(List<Stock> stocks) {

        int k = 10;

        long start, end;

        // Heap-based priority queue experiment
        start = System.nanoTime();
        HeapStockAnalyzer.getTopStocks(stocks, k);
        end = System.nanoTime();
        long heapTime = end - start;

        // Sorted priority queue experiment
        start = System.nanoTime();
        SortedStockAnalyzer.getTopStocks(stocks, k);
        end = System.nanoTime();
        long sortedTime = end - start;

        // Unsorted priority queue experiment
        start = System.nanoTime();
        UnsortedStockAnalyzer.getTopStocks(stocks, k);
        end = System.nanoTime();
        long unsortedTime = end - start;

        // Print comparison results
        ComparisonReport.print(heapTime, sortedTime, unsortedTime);
    }
}