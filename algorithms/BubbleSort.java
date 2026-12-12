import java.util.Arrays;

/** Bubble sort with an early exit when a pass makes no swaps (O(n) on sorted input). */
public class BubbleSort {
    public static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {9, 3, 7, 5};

        bubbleSort(arr);

        System.out.println(Arrays.toString(arr));
    }
}
