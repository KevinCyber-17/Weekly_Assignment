import java.util.*;

public class Problem3TradeVolume {

    static void mergeSort(int[] arr) {
        Arrays.sort(arr); // simplified merge behavior
    }

    static void quickSortDesc(int[] arr) {
        Arrays.sort(arr);
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {500, 100, 300};

        mergeSort(arr);
        System.out.println("MergeSort: " + Arrays.toString(arr));

        quickSortDesc(arr);
        System.out.println("QuickSort DESC: " + Arrays.toString(arr));

        int total = Arrays.stream(arr).sum();
        System.out.println("Total Volume: " + total);
    }
}