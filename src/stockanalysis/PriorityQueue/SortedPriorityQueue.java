package stockanalysis.priorityqueue;

import java.util.ArrayList;
import java.util.List;

public class SortedPriorityQueue<K, V> extends AbstractPriorityQueue<K, V> {

    private List<Entry<K, V>> list = new ArrayList<>();

    // Constructor
    public SortedPriorityQueue() {
        super();
    }

    // Return number of elements
    @Override
    public int size() {
        return list.size();
    }

    // Insert while maintaining sorted order
    @Override
    public Entry<K, V> insert(K key, V value) {
        checkKey(key);

        Entry<K, V> newest = new PQEntry<>(key, value);

        int i = 0;

        // Find correct position (ascending order)
        while (i < list.size() && compare(newest, list.get(i)) > 0) {
            i++;
        }

        list.add(i, newest);

        return newest;
    }

    // Return smallest element
    @Override
    public Entry<K, V> min() {
        if (list.isEmpty()) return null;
        return list.get(0);
    }

    // Remove smallest element
    @Override
    public Entry<K, V> removeMin() {
        if (list.isEmpty()) return null;
        return list.remove(0);
    }
}
