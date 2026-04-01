package stockanalysis.analyzer;

import stockanalysis.model.Stock;
import stockanalysis.priorityqueue.*;

import java.util.*;

/**
 * Provides functionality to analyse stock data using an unsorted priority queue.
 *
 * <p>This implementation stores elements without maintaining any order.
 * As a result, insertion operations are very efficient, but removal of the
 * minimum element requires scanning the entire structure.</p>
 *
 * <p>Negative percentage change values are used to simulate max-heap behaviour,
 * ensuring that stocks with the highest performance are retrieved first.</p>
 *
 * This class is part of the analysis layer of the system.
 */
public class UnsortedStockAnalyzer {

    /**
     * Returns the top k performing stocks using an unsorted priority queue.
     *
     * <p>All stock records are inserted into the priority queue without ordering.
     * The top k elements are then extracted by repeatedly finding and removing
     * the minimum element.</p>
     *
     * @param stocks the list of stock records
     * @param k the number of top-performing stocks to retrieve
     * @return a list containing the top k stocks
     */
    public static List<Stock> getTopStocks(List<Stock> stocks, int k) {

        // Create an unsorted priority queue
        UnsortedPriorityQueue<Double, Stock> pq = new UnsortedPriorityQueue<>();

        // Insert all stocks (no ordering maintained)
        for (Stock s : stocks) {
            pq.insert(-s.getChange(), s);
        }

        List<Stock> result = new ArrayList<>();

        // Extract top k elements (requires scanning for each removal)
        for (int i = 0; i < k && !pq.isEmpty(); i++) {
            result.add(pq.removeMin().getValue());
        }

        return result;
    }
}