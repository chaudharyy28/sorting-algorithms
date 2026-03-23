public class InsertionSort {
    public static AlgorithmResult sort(int[] arr) {
        long iterations = 0;
        long start = System.nanoTime();

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            // Move elements that are greater than key to one position ahead
            while (j >= 0 && arr[j] > key) {
                iterations++;
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return new AlgorithmResult(arr, iterations, System.nanoTime() - start);
    }
}
