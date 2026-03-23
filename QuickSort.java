public class QuickSort {
    private static long count = 0;

    public static AlgorithmResult sort(int[] arr) {
        count = 0;
        long start = System.nanoTime();
        qSort(arr, 0, arr.length - 1);
        return new AlgorithmResult(arr, count, System.nanoTime() - start);
    }

    private static void qSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            qSort(arr, low, pi - 1);
            qSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            count++; // Tracking comparisons
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}
