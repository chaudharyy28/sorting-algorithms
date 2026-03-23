public class AlgorithmResult {
    public int[] sortedArray;
    public long iterations;
    public long timeTakenNs;

    public AlgorithmResult(int[] arr, long iterations, long timeNs) {
        this.sortedArray = arr;
        this.iterations = iterations;
        this.timeTakenNs = timeNs;
    }
}