package stockanalysis.analyzer;

import stockanalysis.model.Stock;
import stockanalysis.priorityqueue.*;

import java.util.*;

/**
 * Provides functionality to analyse stock data using a sorted priority queue.
 *
 * <p>This implementation maintains elements in sorted order at all times.
 * As a result, retrieving the minimum element is efficient, but insertion
 * operations are more expensive due to the need to maintain ordering.</p>
 *
 * <p>Similar to other analyzers, negative percentage change values are used
 * to simulate max-heap behaviour, allowing the highest-performing stocks
 * to be retrieved first.</p>
 *
 * This class is part of the analysis layer of the system.
 */
public class SortedStockAnalyzer {

    /**
     * Returns the top k performing stocks using a sorted priority queue.
     *
     * <p>All stock records are inserted into the priority queue in sorted order.
     * The top k elements are then extracted based on their percentage price change.</p>
     *
     * @param stocks the list of stock records
     * @param k the number of top-performing stocks to retrieve
     * @return a list containing the top k stocks
     */
    public static List<Stock> getTopStocks(List<Stock> stocks, int k) {

        // Create a sorted priority queue
        SortedPriorityQueue<Double, Stock> pq = new SortedPriorityQueue<>();

        // Insert all stocks (maintains sorted order)
        for (Stock s : stocks) {
            pq.insert(-s.getChange(), s);
        }

        List<Stock> result = new ArrayList<>();

        // Extract top k elements
        for (int i = 0; i < k && !pq.isEmpty(); i++) {
            result.add(pq.removeMin().getValue());
        }

        return result;
    }
}