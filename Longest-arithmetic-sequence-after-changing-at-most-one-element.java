/*
 * ==========================================
 * PROBLEM STATEMENT: Longest Arithmetic Sequence After Changing At Most One Element
 * ==========================================
 * Given an integer array `nums` of length `n` (`n >= 4`), you may change at most one
 * element in `nums` to any integer. Return the maximum length of a contiguous arithmetic
 * subarray (constant difference between consecutive elements) that can be selected.
 *
 * Constraints:
 * 4 <= nums.length <= 10^5
 * 1 <= nums[i] <= 10^5
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Precomputed Left/Right Arithmetic Runs)
 * ==========================================
 * - Approach:
 *   1. Every subarray of length up to 2 is trivially arithmetic, and since `n >= 4`,
 *      changing one element allows any length-3 subarray to become arithmetic (so the
 *      answer is at least `min(n, 3)`).
 *   2. For each index `i`, compute:
 *      - `leftSameDiff[i]`: number of consecutive elements ending at `i` with the same
 *        step `nums[i] - nums[i - 1]` (so `leftSameDiff[i] + 1` is the length of the
 *        unchanged arithmetic subarray ending at `i` with difference `nums[i] - nums[i - 1]`).
 *      - `rightSameDiff[i]`: number of consecutive elements starting at `i` with the same
 *        step `nums[i + 1] - nums[i]` (so `rightSameDiff[i] + 1` is the length of the
 *        unchanged arithmetic subarray starting at `i` with difference `nums[i + 1] - nums[i]`).
 *   3. Evaluate all ways to form a longer arithmetic subarray with at most one change:
 *      - Extend an existing run of length `L` by 1 on either end (capped at `n`), giving `min(n, L + 1)`.
 *      - Bridge across an interior index `i` (`0 < i < n - 1`) by changing `nums[i]` when
 *        `nums[i + 1] - nums[i - 1]` is even (`d = (nums[i + 1] - nums[i - 1]) / 2`):
 *        - Left arithmetic run ending at `i - 1` with step `d` has length `1 + leftCount`,
 *          where `leftCount = (i - 1 >= 1 && nums[i - 1] - nums[i - 2] == d) ? leftSameDiff[i - 1] : 0`.
 *        - Right arithmetic run starting at `i + 1` with step `d` has length `1 + rightCount`,
 *          where `rightCount = (i + 1 < n - 1 && nums[i + 2] - nums[i + 1] == d) ? rightSameDiff[i + 1] : 0`.
 *        - Together with `nums[i]` set to `nums[i - 1] + d`, the bridged arithmetic subarray
 *          has length `(1 + leftCount) + 1 + (1 + rightCount) = leftCount + rightCount + 3`.
 *
 * - Complexity:
 *   - Time Complexity: O(n) — single left pass, single right pass, and single evaluation pass.
 *   - Space Complexity: O(n) for `leftSameDiff` and `rightSameDiff` arrays.
 */

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int ans = Math.min(n, 3);

        // leftSameDiff[i]: count of consecutive steps equal to (nums[i] - nums[i - 1]) ending at i
        int[] leftSameDiff = new int[n];
        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];
            if (i >= 2 && nums[i - 1] - nums[i - 2] == diff) {
                leftSameDiff[i] = leftSameDiff[i - 1] + 1;
            } else {
                leftSameDiff[i] = 1;
            }
            // Existing arithmetic subarray ending at i has length leftSameDiff[i] + 1;
            // replacing one adjacent element (if available) can extend it by +1.
            ans = Math.max(ans, Math.min(n, leftSameDiff[i] + 2));
        }

        // rightSameDiff[i]: count of consecutive steps equal to (nums[i + 1] - nums[i]) starting at i
        int[] rightSameDiff = new int[n];
        for (int i = n - 2; i >= 0; i--) {
            int diff = nums[i + 1] - nums[i];
            if (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) {
                rightSameDiff[i] = rightSameDiff[i + 1] + 1;
            } else {
                rightSameDiff[i] = 1;
            }
            ans = Math.max(ans, Math.min(n, rightSameDiff[i] + 2));
        }

        // Change interior element nums[i] to bridge left and right runs of common difference d
        for (int i = 1; i + 1 < n; i++) {
            int gap = nums[i + 1] - nums[i - 1];
            if ((gap & 1) != 0) {
                continue;
            }

            int d = gap / 2;
            int leftSteps = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? leftSameDiff[i - 1] : 0;
            int rightSteps = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? rightSameDiff[i + 1] : 0;

            // (leftSteps + 1) on left + nums[i] + (rightSteps + 1) on right
            ans = Math.max(ans, leftSteps + rightSteps + 3);
        }

        return ans;
    }
}
