package stockanalysis.analyzer;

import java.util.ArrayList;
import java.util.List;

import stockanalysis.model.Stock;
import stockanalysis.priorityqueue.HeapPriorityQueue;

/**
 * Provides functionality to analyse stock data using a heap-based priority queue.
 *
 * <p>This class identifies the top-performing stocks based on percentage price
 * change. It uses a heap-based priority queue to efficiently retrieve the
 * highest-priority elements.</p>
 *
 * <p>Since the implemented priority queue is a min-heap, the percentage change
 * values are negated during insertion to simulate max-heap behaviour. This allows
 * stocks with the highest percentage increase to be retrieved first.</p>
 *
 * This class is part of the analysis layer of the system.
 */
public class HeapStockAnalyzer {

    /**
     * Returns the top k performing stocks using a heap-based priority queue.
     *
     * <p>All stock records are inserted into the priority queue, and the top k
     * elements are extracted based on their percentage price change.</p>
     *
     * @param stocks the list of stock records
     * @param k the number of top-performing stocks to retrieve
     * @return a list containing the top k stocks
     */
    public static List<Stock> getTopStocks(List<Stock> stocks, int k) {

        // Create a heap-based priority queue
        HeapPriorityQueue<Double, Stock> pq = new HeapPriorityQueue<>();

        // Insert all stocks with negative change to simulate max-heap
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