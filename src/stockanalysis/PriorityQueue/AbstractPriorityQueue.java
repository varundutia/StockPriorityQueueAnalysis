package stockanalysis.priorityqueue;

import java.util.Comparator;

/**
 * Provides a skeletal implementation of the Priority Queue ADT.
 *
 * <p>This abstract class implements common functionality shared by
 * all priority queue implementations, such as key comparison and
 * basic validation. Concrete subclasses (e.g., heap-based or list-based
 * implementations) extend this class to provide specific behaviour.</p>
 *
 * <p>The class uses a {@link Comparator} to define the ordering of keys,
 * allowing flexibility in how priorities are compared.</p>
 *
 * @param <K> the type of keys used to determine priority
 * @param <V> the type of values stored in the priority queue
 */
public abstract class AbstractPriorityQueue<K, V> implements PriorityQueue<K, V> {

    /**
     * A concrete implementation of the Entry interface.
     *
     * <p>This class stores a key-value pair and is used internally by
     * priority queue implementations.</p>
     */
    protected static class PQEntry<K, V> implements Entry<K, V> {

        /** The priority key */
        private K key;

        /** The associated value */
        private V value;

        /**
         * Constructs a new entry with the given key and value.
         *
         * @param key   the priority key
         * @param value the associated value
         */
        public PQEntry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        /**
         * Returns the key of the entry.
         *
         * @return the key
         */
        public K getKey() {
            return key;
        }

        /**
         * Returns the value of the entry.
         *
         * @return the value
         */
        public V getValue() {
            return value;
        }

        /**
         * Sets the key of the entry.
         *
         * @param key the new key
         */
        protected void setKey(K key) {
            this.key = key;
        }

        /**
         * Sets the value of the entry.
         *
         * @param value the new value
         */
        protected void setValue(V value) {
            this.value = value;
        }
    }

    /** Comparator used to order keys */
    private Comparator<K> comp;

    /**
     * Constructs an empty priority queue using the given comparator.
     *
     * @param c the comparator defining key ordering
     */
    protected AbstractPriorityQueue(Comparator<K> c) {
        comp = c;
    }

    /**
     * Constructs an empty priority queue using the default comparator.
     *
     * <p>The default comparator assumes that keys are comparable.</p>
     */
    protected AbstractPriorityQueue() {
        this(new DefaultComparator<K>());
    }

    /**
     * Compares two entries based on their keys.
     *
     * @param a the first entry
     * @param b the second entry
     * @return a negative value if a < b, zero if equal, positive if a > b
     */
    protected int compare(Entry<K, V> a, Entry<K, V> b) {
        return comp.compare(a.getKey(), b.getKey());
    }

    /**
     * Validates whether a key can be compared using the comparator.
     *
     * @param key the key to validate
     * @return true if the key is valid
     * @throws IllegalArgumentException if the key is not comparable
     */
    protected boolean checkKey(K key) {
        try {
            return (comp.compare(key, key) == 0);
        } catch (ClassCastException e) {
            throw new IllegalArgumentException("Invalid key");
        }
    }

    /**
     * Returns whether the priority queue is empty.
     *
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return size() == 0;
    }
}