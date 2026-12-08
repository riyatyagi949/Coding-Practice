/*
 * ==========================================
 * PROBLEM STATEMENT: Minimum Average Difference
 * ==========================================
 * Given a 0-indexed integer array `nums` of length `n`, the average difference at index `i`
 * is `|avg(nums[0..i]) - avg(nums[i+1..n-1])|`, where averages are rounded down via
 * integer division and the average of `0` elements is `0`.
 * Return the smallest index `i` with the minimum average difference.
 *
 * Constraints:
 * 1 <= nums.length <= 10^5
 * 0 <= nums[i] <= 10^5
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Total Sum + Running Prefix Sum)
 * ==========================================
 * - Approach:
 *   1. Compute `totalSum` of `nums` using `long` (up to `10^5 * 10^5 = 10^10`, which
 *      exceeds 32-bit `int`).
 *   2. Iterate `i` from `0` to `n - 1` while accumulating `leftSum`:
 *      - `leftCount = i + 1`, `leftAvg = leftSum / leftCount`.
 *      - `rightCount = n - 1 - i`, `rightSum = totalSum - leftSum`.
 *      - If `rightCount == 0`, `rightAvg = 0`; else `rightAvg = rightSum / rightCount`.
 *      - `diff = Math.abs(leftAvg - rightAvg)`.
 *   3. Track `minDiff` and `bestIdx`. Update strictly when `diff < minDiff` so ties
 *      automatically keep the smallest index.
 *
 * - Complexity:
 *   - Time Complexity: O(n) — one pass to sum `nums` and one pass to evaluate indices.
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0L;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0L;
        long minDiff = Long.MAX_VALUE;
        int bestIdx = 0;

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            int leftCount = i + 1;
            long leftAvg = leftSum / leftCount;

            int rightCount = n - 1 - i;
            long rightAvg = 0L;
            if (rightCount > 0) {
                long rightSum = totalSum - leftSum;
                rightAvg = rightSum / rightCount;
            }

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                bestIdx = i;
            }
        }

        return bestIdx;
    }
}
