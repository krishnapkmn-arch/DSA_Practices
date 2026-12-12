package Arrays;

import java.util.Scanner;
import java.util.Arrays;

public class rotatationOfArr {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Initialize the sample array
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("Given array: " + Arrays.toString(arr));

        // Prompt user for the number of right-rotation steps
        System.out.print("By how many steps you want to rotate this array?\nk: ");
        int k = in.nextInt();

        // Perform the in-place rotation and print the result
        rotateArr(arr, k);
        System.out.println("The rotated array is: " + Arrays.toString(arr));

        // Close the scanner to prevent resource leaks
        in.close();
    }

    /**
     * Rotates the given array to the right by k steps in-place.
     * Time Complexity: O(n) | Space Complexity: O(1)
     */
    public static void rotateArr(int[] arr, int k) {
        // Edge case: nothing to rotate if array is null, empty, or has 1 element
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;

        // Normalize k in case k is greater than or equal to the array length
        // (e.g., rotating an array of length 7 by 10 steps is the same as rotating by 3)
        k = k % n;

        // If k is 0 after modulo, the array stays in its original order
        if (k == 0) {
            return;
        }

        // Step 1: Reverse the entire array
        // Example: [1, 2, 3, 4, 5, 6, 7] -> [7, 6, 5, 4, 3, 2, 1]
        reverse(arr, 0, n - 1);

        // Step 2: Reverse the first k elements (moves the rotated elements into correct order)
        // Example (k=3): [7, 6, 5, 4, 3, 2, 1] -> [5, 6, 7, 4, 3, 2, 1]
        reverse(arr, 0, k - 1);

        // Step 3: Reverse the remaining n - k elements (restores original order of the rest)
        // Example (k=3): [5, 6, 7, 4, 3, 2, 1] -> [5, 6, 7, 1, 2, 3, 4]
        reverse(arr, k, n - 1);
    }

    /**
     * Helper method to reverse elements in the array between 'start' and 'end' indices inclusive.
     */
    private static void reverse(int[] arr, int start, int end) {
        // Swap elements from both ends moving toward the center
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }
}