package stockanalysis.priorityqueue;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Implements a priority queue using a binary heap.
 *
 * <p>This implementation uses an array-based complete binary tree to store
 * elements while maintaining the heap-order property. In a min-heap, each
 * parent node has a key less than or equal to its children.</p>
 *
 * <p>The heap structure allows efficient insertion and removal operations,
 * both running in O(log n) time.</p>
 *
 * @param <K> the type of keys used to determine priority
 * @param <V> the type of values stored in the priority queue
 */
public class HeapPriorityQueue<K, V> extends AbstractPriorityQueue<K, V> {

    /** Underlying storage for the heap */
    protected ArrayList<Entry<K, V>> heap = new ArrayList<>();

    /**
     * Constructs an empty heap-based priority queue using the default comparator.
     */
    public HeapPriorityQueue() {
        super();
    }

    /**
     * Constructs an empty heap-based priority queue using a custom comparator.
     *
     * @param comp the comparator used to order keys
     */
    public HeapPriorityQueue(Comparator<K> comp) {
        super(comp);
    }

    /** Returns the index of the parent of the element at index j */
    protected int parent(int j) { return (j - 1) / 2; }

    /** Returns the index of the left child of the element at index j */
    protected int left(int j) { return 2 * j + 1; }

    /** Returns the index of the right child of the element at index j */
    protected int right(int j) { return 2 * j + 2; }

    /** Checks if the element at index j has a left child */
    protected boolean hasLeft(int j) { return left(j) < heap.size(); }

    /** Checks if the element at index j has a right child */
    protected boolean hasRight(int j) { return right(j) < heap.size(); }

    /**
     * Swaps two elements in the heap.
     *
     * @param i index of the first element
     * @param j index of the second element
     */
    protected void swap(int i, int j) {
        Entry<K, V> temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    /**
     * Performs the upheap (bubble-up) operation to restore heap order
     * after insertion.
     *
     * @param j index of the newly inserted element
     */
    protected void upheap(int j) {
        while (j > 0) {
            int p = parent(j);
            if (compare(heap.get(j), heap.get(p)) >= 0) break;
            swap(j, p);
            j = p;
        }
    }

    /**
     * Performs the downheap (bubble-down) operation to restore heap order
     * after removal.
     *
     * @param j index of the element to restore heap order from
     */
    protected void downheap(int j) {
        while (hasLeft(j)) {
            int left = left(j);
            int smallChild = left;

            if (hasRight(j)) {
                int right = right(j);
                if (compare(heap.get(left), heap.get(right)) > 0)
                    smallChild = right;
            }

            if (compare(heap.get(smallChild), heap.get(j)) >= 0) break;

            swap(j, smallChild);
            j = smallChild;
        }
    }

    /**
     * Returns the number of elements in the heap.
     *
     * @return the size of the heap
     */
    public int size() {
        return heap.size();
    }

    /**
     * Returns (but does not remove) the minimum element in the heap.
     *
     * @return the entry with the smallest key, or null if empty
     */
    public Entry<K, V> min() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    /**
     * Inserts a new key-value pair into the heap.
     *
     * <p>The element is added at the end of the heap and then repositioned
     * using the upheap operation to maintain heap order.</p>
     *
     * @param key   the priority key
     * @param value the associated value
     * @return the inserted entry
     */
    public Entry<K, V> insert(K key, V value) {
        checkKey(key);
        Entry<K, V> newest = new PQEntry<>(key, value);
        heap.add(newest);
        upheap(heap.size() - 1);
        return newest;
    }

    /**
     * Removes and returns the minimum element from the heap.
     *
     * <p>The root element is removed, and the last element is moved to the root.
     * The downheap operation is then applied to restore heap order.</p>
     *
     * @return the removed entry with the smallest key, or null if empty
     */
    public Entry<K, V> removeMin() {
        if (heap.isEmpty()) return null;

        Entry<K, V> answer = heap.get(0);
        swap(0, heap.size() - 1);
        heap.remove(heap.size() - 1);
        downheap(0);

        return answer;
    }
}