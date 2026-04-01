package stockanalysis.experiment;

import stockanalysis.analyzer.HeapStockAnalyzer;
import stockanalysis.analyzer.SortedStockAnalyzer;
import stockanalysis.analyzer.UnsortedStockAnalyzer;
import stockanalysis.model.Stock;
import java.util.List;


public class ExperimentRunner {

    public static void run(List<Stock> stocks) {

        int k = 10;

        long start, end;

        // Heap
        start = System.nanoTime();
        HeapStockAnalyzer.getTopStocks(stocks, k);
        end = System.nanoTime();
        long heapTime = end - start;

        // Sorted
        start = System.nanoTime();
        SortedStockAnalyzer.getTopStocks(stocks, k);
        end = System.nanoTime();
        long sortedTime = end - start;

        // Unsorted
        start = System.nanoTime();
        UnsortedStockAnalyzer.getTopStocks(stocks, k);
        end = System.nanoTime();
        long unsortedTime = end - start;

        ComparisonReport.print(heapTime, sortedTime, unsortedTime);
    }
}
