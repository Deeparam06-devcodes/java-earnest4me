/*
 * KADANE'S ALGORITHM
 *
 * 1. Finds the maximum sum of a contiguous subarray.
 * 2. At each index, choose:
 *    - Extend the previous subarray.
 *    - Start a new subarray.
 * 3. currentSum = Best sum ending at current index.
 * 4. maxSum = Maximum sum found so far.
 * 5. Initialize both with arr[0] to handle all-negative arrays.
 * 6. Time Complexity: O(n)
 * 7. Space Complexity: O(1)
 * 8. Category: Arrays → Subarrays → Dynamic Programming.
 */
public class KadaneAlgo{
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int currentSum = arr[0];
        int maxSum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        System.out.println("Maximum Subarray Sum: " + maxSum);
    }
}
