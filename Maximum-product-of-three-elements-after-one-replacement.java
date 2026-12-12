/*
 * ==========================================
 * PROBLEM STATEMENT: Maximum Product of Three Elements After One Replacement
 * ==========================================
 * Given an integer array `nums` (`nums.length >= 3`), replace any single element in `nums`
 * with any integer in `[-100000, 100000]` (inclusive). Then pick three elements at
 * distinct indices from the modified array to maximize their product.
 * Return the maximum achievable product as a `long`.
 *
 * Constraints:
 * 3 <= nums.length <= 10^5
 * -10^5 <= nums[i] <= 10^5
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Top Two Magnitudes + Replacement Bound)
 * ==========================================
 * - Approach:
 *   1. Let `m1` and `m2` be the largest and second-largest absolute values (`|nums[i]|`)
 *      across `nums`. Because `nums.length >= 3`, picking any two elements with magnitudes
 *      `m1` and `m2` leaves at least one other element in `nums` that can be replaced.
 *   2. Replacing that third element with `+100000` (if the product of the two chosen elements
 *      is positive) or `-100000` (if negative) always yields `m1 * m2 * 100000L`, because
 *      `|prod| = m1 * m2 >= 0` and choosing the sign of `100000L` to match the sign of
 *      the two chosen elements makes the triple product `m1 * m2 * 100000L`.
 *   3. No triple can exceed `m1 * m2 * 100000L` since no two distinct elements of `nums`
 *      have a product of magnitude greater than `m1 * m2`, and the replacement value's
 *      magnitude is capped at `100000`.
 *
 * - Complexity:
 *   - Time Complexity: O(n), where `n = nums.length` (single pass to find top two `|nums[i]|`).
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    private static final long MAX_REPLACEMENT = 100_000L;

    public long maxProduct(int[] nums) {
        int maxAbs = 0;
        int secondMaxAbs = 0;

        for (int num : nums) {
            int abs = Math.abs(num);
            if (abs >= maxAbs) {
                secondMaxAbs = maxAbs;
                maxAbs = abs;
            } else if (abs > secondMaxAbs) {
                secondMaxAbs = abs;
            }
        }

        return (long) maxAbs * secondMaxAbs * MAX_REPLACEMENT;
    }
}
