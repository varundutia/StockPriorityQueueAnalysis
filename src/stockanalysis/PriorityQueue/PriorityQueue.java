package stockanalysis.priorityqueue;

/**
 * Defines the Priority Queue Abstract Data Type (ADT).
 *
 * <p>A priority queue stores elements as key-value pairs, where each key
 * determines the priority of its associated value. Elements are accessed
 * based on their priority rather than their insertion order.</p>
 *
 * <p>This interface specifies the core operations required for any priority
 * queue implementation, including insertion, retrieval of the minimum element,
 * and removal of the minimum element.</p>
 *
 * @param <K> the type of keys used to determine priority
 * @param <V> the type of values stored in the priority queue
 */
public interface PriorityQueue<K, V> {

    /**
     * Returns the number of elements in the priority queue.
     *
     * @return the size of the priority queue
     */
    int size();

    /**
     * Checks whether the priority queue is empty.
     *
     * @return true if the priority queue contains no elements, false otherwise
     */
    boolean isEmpty();

    /**
     * Inserts a key-value pair into the priority queue.
     *
     * @param key   the priority key
     * @param value the associated value
     * @return the entry created and inserted into the queue
     */
    Entry<K, V> insert(K key, V value);

    /**
     * Returns (but does not remove) the entry with the minimum key.
     *
     * @return the entry with the smallest key, or null if the queue is empty
     */
    Entry<K, V> min();

    /**
     * Removes and returns the entry with the minimum key.
     *
     * @return the removed entry with the smallest key, or null if the queue is empty
     */
    Entry<K, V> removeMin();
}