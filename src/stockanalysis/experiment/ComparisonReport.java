package stockanalysis.experiment;

public class ComparisonReport {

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
