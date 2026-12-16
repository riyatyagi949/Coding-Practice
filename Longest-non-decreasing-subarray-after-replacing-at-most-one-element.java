/*
 * ==========================================
 * PROBLEM STATEMENT: Longest Non-Decreasing Subarray After Replacing at Most One Element
 * ==========================================
 * Given an integer array `nums` of length `n` (`1 <= n <= 10^5`), you may replace at most
 * one element in `nums` with any integer in `[-10^9, 10^9]`. Return the length of the
 * longest contiguous non-decreasing subarray (`a[k] >= a[k-1]`) achievable.
 *
 * Constraints:
 * 1 <= nums.length <= 10^5
 * -10^9 <= nums[i] <= 10^9
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Prefix & Suffix Non-Decreasing Run Lengths)
 * ==========================================
 * - Approach:
 *   1. Let `endLen[i]` be the length of the longest contiguous non-decreasing subarray
 *      ending at index `i` (`endLen[0] = 1`; if `nums[i] >= nums[i - 1]`,
 *      `endLen[i] = endLen[i - 1] + 1`, else `1`).
 *   2. Let `startLen[i]` be the length of the longest contiguous non-decreasing subarray
 *      starting at index `i` (`startLen[n - 1] = 1`; if `nums[i] <= nums[i + 1]`,
 *      `startLen[i] = startLen[i + 1] + 1`, else `1`).
 *   3. Without replacement, the maximum length is `max(endLen[i])`.
 *   4. Replacing a single element at index `i`:
 *      - Extending the left run `nums[0..i-1]` by setting `nums[i] = nums[i - 1]` gives
 *        length `endLen[i - 1] + 1` (for `i > 0`).
 *      - Extending the right run `nums[i+1..n-1]` by setting `nums[i] = nums[i + 1]` gives
 *        length `startLen[i + 1] + 1` (for `i + 1 < n`).
 *      - Bridging `nums[0..i-1]` and `nums[i+1..n-1]` across `i` when `0 < i < n - 1` and
 *        `nums[i - 1] <= nums[i + 1]` is possible by setting `nums[i]` to any value in
 *        `[nums[i - 1], nums[i + 1]]`, yielding length `endLen[i - 1] + 1 + startLen[i + 1]`.
 *   5. Take the maximum over all valid configurations.
 *
 * - Complexity:
 *   - Time Complexity: O(n) — three linear passes over `nums`.
 *   - Space Complexity: O(n) for `endLen` and `startLen` arrays.
 */

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int prevSubarrayLen = 0;
        int i = 0;
        int result = 1;

        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j] <= nums[j + 1])
                j++;

            int len = j - i + 1;

            result = Math.max(result, Math.min(len + 1, n));

            if (i >= 2) {
                boolean changeLeft = (nums[i - 2] <= nums[i]);
                boolean changeCurr = (i + 1 < n) && (nums[i - 1] <= nums[i + 1]);

                if (changeLeft || changeCurr) {
                    result = Math.max(result, prevSubarrayLen + len);
                }
            }
            prevSubarrayLen = len;
            i = j + 1;
        }
         return result;
    }
}
