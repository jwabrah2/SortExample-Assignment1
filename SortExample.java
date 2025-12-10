import java.util.Arrays;

/**
 * This class demonstrates sorting examples using
 * quick sort (for Integer array) and merge sort (for int array),
 * then prints the sorted arrays to the console.
 */
public class SortExample {

    /**
     * The entry point of the program.
     * Creates example arrays, sorts them, and prints the results.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Unsorted arrays
        Integer[] array1 = new Integer[] { 12, 13, 24, 10, 3, 6, 90, 70 };
        int[] array2 = { 2, 6, 3, 5, 1 };

        // Sort using quick sort
        quickSort(array1, 0, array1.length - 1);
        // Verify sorted array
        System.out.println(Arrays.toString(array1));

        // Sort using merge sort
        mergeSort(array2, array2.length - 1);
        // Verify sorted array
        System.out.println(Arrays.toString(array2));
    }

    /**
     * Sorts the given Integer array in ascending order using the quick sort algorithm.
     *
     * @param arr  the array to be sorted
     * @param low  the starting index of the range to be sorted
     * @param high the ending index of the range to be sorted
     */
    public static void quickSort(Integer[] arr, int low, int high) {
        // Check for empty or null array
        if (arr == null || arr.length == 0) {
            return;
        }

        if (low >= high) {
            return;
        }

        // Get the pivot element from the middle of the range
        int middle = low + (high - low) / 2;
        int pivot = arr[middle];

        // Make left side < pivot and right side > pivot
        int i = low;
        int j = high;

        while (i <= j) {
            // Move left index to the right while elements are smaller than the pivot
            while (arr[i] < pivot) {
                i++;
            }

            // Move right index to the left while elements are greater than the pivot
            while (arr[j] > pivot) {
                j--;
            }

            // Compare elements from both sides and swap if necessary
            if (i <= j) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        // Recursively sort the two sub-arrays
        if (low < j) {
            quickSort(arr, low, j);
        }

        if (high > i) {
            quickSort(arr, i, high);
        }
    }

    /**
     * Swaps two elements in the given Integer array.
     *
     * @param array the array that contains the elements
     * @param x     the index of the first element
     * @param y     the index of the second element
     */
    public static void swap(Integer[] array, int x, int y) {
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }

    /**
     * Sorts the given int array in ascending order using the merge sort algorithm.
     *
     * @param a the array to be sorted
     * @param n the number of elements to consider from the beginning of the array
     */
    public static void mergeSort(int[] a, int n) {
        if (n < 2) {
            return;
        }

        int mid = n / 2;
        int[] l = new int[mid];
        int[] r = new int[n - mid];

        // Copy left half
        for (int i = 0; i < mid; i++) {
            l[i] = a[i];
        }

        // Copy right half
        for (int i = mid; i < n; i++) {
            r[i - mid] = a[i];
        }

        // Recursively sort both halves
        mergeSort(l, mid);
        mergeSort(r, n - mid);

        // Merge the sorted halves
        merge(a, l, r, mid, n - mid);
    }

    /**
     * Merges two sorted sub-arrays into a single sorted array.
     *
     * @param a     the target array that will contain the merged result
     * @param l     the left sorted sub-array
     * @param r     the right sorted sub-array
     * @param left  the size of the left sub-array
     * @param right the size of the right sub-array
     */
    public static void merge(int[] a, int[] l, int[] r, int left, int right) {
        int i = 0;
        int j = 0;
        int k = 0;

        // Merge while both arrays still have elements
        while (i < left && j < right) {
            if (l[i] <= r[j]) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }

        // Copy remaining elements from the left array (if any)
        while (i < left) {
            a[k++] = l[i++];
        }

        // Copy remaining elements from the right array (if any)
        while (j < right) {
            a[k++] = r[j++];
        }
    }

    /**
     * Checks whether the given int array is sorted in ascending order.
     *
     * @param x the array to check
     * @return {@code true} if the array is sorted in ascending order,
     *         {@code false} otherwise
     */
    private static boolean isSorted(int[] x) {
        for (int i = 0; i < x.length - 1; i++) {
            if (x[i] > x[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
