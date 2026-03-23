public class SelectionSort {
    public static AlgorithmResult sort(int[] arr) {
        long iterations = 0;
        long start = System.nanoTime();

        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                iterations++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Swap the found minimum element with the first element
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
        return new AlgorithmResult(arr, iterations, System.nanoTime() - start);
    }
}