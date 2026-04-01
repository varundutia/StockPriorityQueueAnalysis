package stockanalysis.analyzer;

import java.util.ArrayList;
import java.util.List;

import stockanalysis.model.Stock;
import stockanalysis.priorityqueue.HeapPriorityQueue;

public class HeapStockAnalyzer {

    public static List<Stock> getTopStocks(List<Stock> stocks, int k) {
        HeapPriorityQueue<Double, Stock> pq = new HeapPriorityQueue<>();

        for (Stock s : stocks) {
            pq.insert(-s.getChange(), s); // max behavior
        }

        List<Stock> result = new ArrayList<>();

        for (int i = 0; i < k && !pq.isEmpty(); i++) {
            result.add(pq.removeMin().getValue());
        }

        return result;
    }
}
