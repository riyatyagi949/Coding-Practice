/*
 * ==========================================
 * PROBLEM STATEMENT: Sum of Subarray Ranges
 * ==========================================
 * Given an integer array `nums`, the range of a subarray is `max - min`.
 * Return the sum of ranges across all non-empty contiguous subarrays.
 *
 * Constraints:
 * 1 <= nums.length <= 1000
 * -10^9 <= nums[i] <= 10^9
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Monotonic Stack Contribution)
 * ==========================================
 * - Approach:
 *   1. Decompose the sum of ranges as:
 *        sum(max - min) = sum(subarray maxima) - sum(subarray minima)
 *   2. For each index `i`, compute the number of subarrays where `nums[i]` is the
 *      maximum (`leftMax[i] * rightMax[i]`) and where it is the minimum
 *      (`leftMin[i] * rightMin[i]`).
 *   3. Use strict `<` on one side and `<=` on the other (for min: strict `<` left, `<=` right;
 *      for max: strict `>` left, `>=` right) so duplicate values are counted in
 *      exactly one subarray partition without double-counting or omissions.
 *   4. Accumulate `(maxCount - minCount) * nums[i]` in `long` to avoid overflow.
 *
 * - Complexity:
 *   - Time Complexity: O(n) — each index is pushed and popped at most once per stack.
 *   - Space Complexity: O(n) for the monotonic stacks / boundary arrays.
 */

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = sumSubarrayMax(nums, n);
        long sumMin = sumSubarrayMin(nums, n);
        return sumMax - sumMin;
    }

    private long sumSubarrayMax(int[] nums, int n) {
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }

        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }

        long total = 0L;
        for (int i = 0; i < n; i++) {
            total += (long) nums[i] * left[i] * right[i];
        }
        return total;
    }

    private long sumSubarrayMin(int[] nums, int n) {
        int[] left = new int[n];
        int[] right = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }

        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }

        long total = 0L;
        for (int i = 0; i < n; i++) {
            total += (long) nums[i] * left[i] * right[i];
        }
        return total;
    }
}
