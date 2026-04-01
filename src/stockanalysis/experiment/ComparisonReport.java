package stockanalysis.experiment;

/**
 * Responsible for displaying and summarising performance results of
 * different priority queue implementations.
 *
 * <p>This class prints execution times for heap-based, sorted, and
 * unsorted priority queues, along with a brief analysis explaining
 * their theoretical behaviour.</p>
 *
 * <p>The output helps relate experimental results to expected time
 * complexities, reinforcing the comparison between implementations.</p>
 *
 * This class is part of the experiment layer of the system.
 */
public class ComparisonReport {

    /**
     * Prints execution times and a comparative analysis of the results.
     *
     * @param heap     execution time for the heap-based priority queue (in nanoseconds)
     * @param sorted   execution time for the sorted priority queue (in nanoseconds)
     * @param unsorted execution time for the unsorted priority queue (in nanoseconds)
     */
    public static void print(long heap, long sorted, long unsorted) {

        System.out.println("\n=== PERFORMANCE RESULTS ===");
        System.out.println("Heap PQ Time:     " + heap + " ns");
        System.out.println("Sorted PQ Time:   " + sorted + " ns");
        System.out.println("Unsorted PQ Time: " + unsorted + " ns");

        System.out.println("\nAnalysis:");
        System.out.println("- Heap offers balanced performance (O(log n))");
        System.out.println("- Sorted PQ has fast removal but slow insertion");
        System.out.println("- Unsorted PQ has fast insertion but slow removal");
    }
}