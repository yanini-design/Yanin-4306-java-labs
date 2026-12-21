package insorn.yanin.lab5;

import java.util.Arrays;

/**
 * Demonstrates array operations implemented with recursion: sum, maximum,
 * and counting occurrences of a value.
 * 
 * @author Yanin Insorn
 * @version 1.0
 */
public class RecursiveArrayOperations {

    /**
     * Returns the sum of the first {@code n} elements of an array.
     *
     * @param arr the array of integers
     * @param n   the number of elements to sum
     * @return the sum, or 0 if {@code n <= 0}
     */
    public static int calculateSum(int[] arr, int n) {
        if (n <= 0) {
            return 0;
        }
        return arr[n - 1] + calculateSum(arr, n - 1);
    }

    /**
     * Returns the maximum of the first {@code n} elements of an array.
     *
     * @param arr the array of integers
     * @param n   the number of elements to consider (must be at least 1)
     * @return the maximum value
     */
    public static int findMaximum(int[] arr, int n) {
        if (n == 1) {
            return arr[0];
        }
        return Math.max(arr[n - 1], findMaximum(arr, n - 1));
    }

    /**
     * Counts how many times a value appears in an array from a given index.
     *
     * @param arr    the array of integers
     * @param target the value to count
     * @param index  the index to start from (0 for the whole array)
     * @return the number of occurrences of {@code target}
     */
    public static int countOccurrences(int[] arr, int target, int index) {
        if (index >= arr.length) {
            return 0;
        }
        int count;
        if (arr[index] == target) {
            count = 1;
        } else {
            count = 0;
        }
        return count + countOccurrences(arr, target, index + 1);
    }

    /**
     * Runs the program using command line integers, or a default array if
     * none are given, and prints the results.
     *
     * @param args optional integers that replace the default array
     */
    public static void main(String[] args) {
        int[] numbers = { 3, 5, 2, 8, 6, 2, 9 };
        if (args.length > 0) {
            numbers = new int[args.length];
            for (int i = 0; i < args.length; i++) {
                numbers[i] = Integer.parseInt(args[i]);
            }
        }
        int first = numbers[0];
        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Sum: " + calculateSum(numbers, numbers.length));
        System.out.println("Sum of the first 3: " + calculateSum(numbers, 3));
        System.out.println("Maximum: " + findMaximum(numbers, numbers.length));
        System.out.println("Maximum of the first 3: " + findMaximum(numbers, 3));
        System.out.println("Occurrences of 2: " + countOccurrences(numbers, 2, 0));
        System.out.println("Occurrences of " + first + ": "
                + countOccurrences(numbers, first, 0));
    }

}
