package stockanalysis.experiment;

/**
 * Represents the result of a single experiment run.
 *
 * <p>This class stores execution times for the three priority queue
 * implementations (heap-based, sorted, and unsorted) for a given
 * dataset size.</p>
 *
 * <p>The stored values are used for performance comparison,
 * reporting, and graphical analysis.</p>
 */
public class ExperimentResult {

    /** Size of the dataset used in the experiment */
    private final int datasetSize;

    /** Execution time for heap-based priority queue (nanoseconds) */
    private final long heapTime;

    /** Execution time for sorted priority queue (nanoseconds) */
    private final long sortedTime;

    /** Execution time for unsorted priority queue (nanoseconds) */
    private final long unsortedTime;

    /**
     * Constructs an ExperimentResult object.
     *
     * @param datasetSize  number of records used
     * @param heapTime     execution time of heap PQ (ns)
     * @param sortedTime   execution time of sorted PQ (ns)
     * @param unsortedTime execution time of unsorted PQ (ns)
     */
    public ExperimentResult(int datasetSize, long heapTime, long sortedTime, long unsortedTime) {
        this.datasetSize = datasetSize;
        this.heapTime = heapTime;
        this.sortedTime = sortedTime;
        this.unsortedTime = unsortedTime;
    }

    /**
     * Returns dataset size.
     *
     * @return dataset size
     */
    public int getDatasetSize() {
        return datasetSize;
    }

    /**
     * Returns heap execution time.
     *
     * @return heap time in nanoseconds
     */
    public long getHeapTime() {
        return heapTime;
    }

    /**
     * Returns sorted PQ execution time.
     *
     * @return sorted PQ time in nanoseconds
     */
    public long getSortedTime() {
        return sortedTime;
    }

    /**
     * Returns unsorted PQ execution time.
     *
     * @return unsorted PQ time in nanoseconds
     */
    public long getUnsortedTime() {
        return unsortedTime;
    }

    /**
     * Returns how many times slower sorted PQ is compared to heap.
     *
     * @return ratio sorted / heap
     */
    public double getSortedVsHeapRatio() {
        return (double) sortedTime / heapTime;
    }

    /**
     * Returns how many times slower unsorted PQ is compared to heap.
     *
     * @return ratio unsorted / heap
     */
    public double getUnsortedVsHeapRatio() {
        return (double) unsortedTime / heapTime;
    }

    /**
     * Returns a formatted string representation of the result.
     *
     * @return formatted experiment result
     */
    @Override
    public String toString() {
        return String.format(
                "Dataset: %d | Heap: %d ns | Sorted: %d ns | Unsorted: %d ns | Sorted/Heap: %.2fx | Unsorted/Heap: %.2fx",
                datasetSize,
                heapTime,
                sortedTime,
                unsortedTime,
                getSortedVsHeapRatio(),
                getUnsortedVsHeapRatio()
        );
    }
}