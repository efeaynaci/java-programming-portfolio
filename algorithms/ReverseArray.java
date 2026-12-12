import java.util.Arrays;

/** Reverses an array in place using recursion. */
public class ReverseArray {
    public static int[] reverse(int[] arr) {
        if (arr.length == 0) {
            return arr;
        }

        int first = arr[0];
        int[] rest = Arrays.copyOfRange(arr, 1, arr.length);
        int[] reversedRest = reverse(rest);

        System.arraycopy(reversedRest, 0, arr, 0, reversedRest.length);
        arr[arr.length - 1] = first;

        return arr;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        reverse(numbers);
        System.out.println(Arrays.toString(numbers)); // [5, 4, 3, 2, 1]
    }
}