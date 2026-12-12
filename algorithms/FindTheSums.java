/**
 * Finds every run of consecutive values in a 2D grid of positive integers
 * that adds up to a target, scanning rows (left to right) and columns (top to bottom).
 * Matching cells are copied to a result grid; all other cells are 0.
 */
public class FindTheSums {

    // Put one space between values and one newline between rows.
    public static String arrayToString(int[][] a) {
        String result = "";

        for (int row = 0; row < a.length; row++) {
            for (int col = 0; col < a[row].length; col++) {
                result += a[row][col];
                if (col < a[row].length - 1) {
                    result += " ";
                }
            }
            if (row < a.length - 1) {
                result += "\n";
            }
        }
        return result;
    }

    // Find matching sums from left to right without changing a.
    public static int[][] horizontalSums(int[][] a, int sumToFind) {
        int[][] b = new int[a.length][a[0].length];

        for (int row = 0; row < a.length; row++) {
            // Try every column as the beginning of a sum.
            for (int start = 0; start < a[row].length; start++) {
                int sum = 0;
                for (int end = start; end < a[row].length; end++) {
                    sum += a[row][end];

                    if (sum == sumToFind) {
                        // Copy every value in this match, including overlaps.
                        for (int col = start; col <= end; col++) {
                            b[row][col] = a[row][col];
                        }
                        break;
                    }
                    // All input values are positive, so the sum only grows.
                    if (sum > sumToFind) {
                        break;
                    }
                }
            }
        }
        return b;
    }

    // Find matching sums from top to bottom without changing a.
    public static int[][] verticalSums(int[][] a, int sumToFind) {
        int[][] b = new int[a.length][a[0].length];

        for (int col = 0; col < a[0].length; col++) {
            // Try every row as the beginning of a sum.
            for (int start = 0; start < a.length; start++) {
                int sum = 0;
                for (int end = start; end < a.length; end++) {
                    sum += a[end][col];

                    if (sum == sumToFind) {
                        // Keep values already copied by an overlapping match.
                        for (int row = start; row <= end; row++) {
                            b[row][col] = a[row][col];
                        }
                        break;
                    }
                    // Adding more positive values cannot reduce the sum.
                    if (sum > sumToFind) {
                        break;
                    }
                }
            }
        }
        return b;
    }

    public static void main(String[] args) {
        int[][] grid = {
            {3, 1, 4, 1, 5},
            {9, 2, 6, 5, 3},
            {5, 8, 9, 7, 9},
            {3, 2, 3, 8, 4}
        };
        int target = 11;

        System.out.println("Grid:\n" + arrayToString(grid));
        System.out.println("\nHorizontal runs summing to " + target + ":\n"
                + arrayToString(horizontalSums(grid, target)));
        System.out.println("\nVertical runs summing to " + target + ":\n"
                + arrayToString(verticalSums(grid, target)));
    }
}
