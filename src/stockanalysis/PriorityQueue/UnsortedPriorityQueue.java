package stockanalysis.PriorityQueue;

import java.util.*;

public class UnsortedPriorityQueue<K, V> extends AbstractPriorityQueue<K, V> {

    private List<Entry<K, V>> list = new ArrayList<>();

    public UnsortedPriorityQueue() { super(); }

    public UnsortedPriorityQueue(Comparator<K> comp) { super(comp); }

    public int size() { return list.size(); }

    public Entry<K, V> insert(K key, V value) {
        checkKey(key);
        Entry<K, V> entry = new PQEntry<>(key, value);
        list.add(entry);
        return entry;
    }

    private int findMinIndex() {
        int minIndex = 0;

        for (int i = 1; i < list.size(); i++) {
            if (compare(list.get(i), list.get(minIndex)) < 0) {
                minIndex = i;
            }
        }

        return minIndex;
    }

    public Entry<K, V> min() {
        if (list.isEmpty()) return null;
        return list.get(findMinIndex());
    }

    public Entry<K, V> removeMin() {
        if (list.isEmpty()) return null;
        return list.remove(findMinIndex());
    }
}
