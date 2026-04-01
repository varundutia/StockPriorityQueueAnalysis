package stockanalysis.priorityqueue;

/**
 * Represents a key-value pair stored within a priority queue.
 *
 * <p>An entry consists of a key, which determines the priority,
 * and an associated value. The key is used by the priority queue
 * to order elements, while the value represents the actual data.</p>
 *
 * <p>This interface is used by priority queue implementations to
 * encapsulate elements in a consistent manner.</p>
 *
 * @param <K> the type of the key (priority)
 * @param <V> the type of the value stored
 */
public interface Entry<K, V> {

    /**
     * Returns the key (priority) of the entry.
     *
     * @return the key associated with this entry
     */
    K getKey();

    /**
     * Returns the value stored in the entry.
     *
     * @return the value associated with this entry
     */
    V getValue();
}