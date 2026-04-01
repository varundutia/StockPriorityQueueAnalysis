package stockanalysis.analyzer;

import stockanalysis.model.Stock;

import stockanalysis.priorityqueue.*;

import java.util.*;

public class SortedStockAnalyzer {

    public static List<Stock> getTopStocks(List<Stock> stocks, int k) {
        SortedPriorityQueue<Double, Stock> pq = new SortedPriorityQueue<>();

        for (Stock s : stocks) {
            pq.insert(-s.getChange(), s);
        }

        List<Stock> result = new ArrayList<>();

        for (int i = 0; i < k && !pq.isEmpty(); i++) {
            result.add(pq.removeMin().getValue());
        }

        return result;
    }
}
