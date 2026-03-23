public class BubbleSort {
    public static AlgorithmResult sort(int[] arr) {
        long iterations = 0;
        long start = System.nanoTime();
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                iterations++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return new AlgorithmResult(arr, iterations, System.nanoTime() - start);
    }
}
