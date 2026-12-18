/*
 * ==========================================
 * PROBLEM STATEMENT: Minimum Cost to Divide Array Into Subarrays
 * ==========================================
 * Given two integer arrays `nums` and `cost` of length `n`, and an integer `k`,
 * partition `nums` into subarrays. The cost of the `p`-th subarray (1-indexed),
 * covering `nums[l..r]`, is:
 *   (nums[0] + nums[1] + ... + nums[r] + k * p) * (cost[l] + ... + cost[r]).
 * Return the minimum total cost across all valid divisions.
 *
 * Constraints:
 * 1 <= n <= 1000
 * 1 <= nums[i], cost[i], k <= 1000
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Prefix-Sum DP with Global `k` Shift)
 * ==========================================
 * - Approach:
 *   1. Notice that if a division has `m` subarrays, the `k * p` terms across all
 *      subarrays sum to:
 *        sum_{p=1..m} (k * p) * costSum_p
 *      Every time we start a new subarray at index `l_p`, its index `p` is 1 greater
 *      than the previous subarray's index, which adds `k * (totalCost - pc[l_p])`
 *      to the cumulative `k * p * costSum` term.
 *   2. Let `pn` and `pc` be prefix sums of `nums` and `cost` (`length n + 1`), and
 *      `totalCost = pc[n]`.
 *   3. Define `dp[j]` as the minimum cost to partition `nums[0..j-1]`. For each last
 *      split point `i` (`0 <= i < j`), the subarray `nums[i..j-1]` contributes:
 *        dp[i] + pn[j] * (pc[j] - pc[i]) + (long) k * (totalCost - pc[i])
 *   4. Take the minimum over all `0 <= i < j` for each `j` from `1` to `n`.
 *
 * - Complexity:
 *   - Time Complexity: O(n^2) — `n * (n + 1) / 2` DP transitions.
 *   - Space Complexity: O(n) for prefix sum arrays and `dp`.
 */

import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] pn = new long[n + 1];
        long[] pc = new long[n + 1];

        for (int i = 0; i < n; i++) {
            pn[i + 1] = pn[i] + nums[i];
            pc[i + 1] = pc[i] + cost[i];
        }

        long totalCost = pc[n];
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0L;

        for (int j = 1; j <= n; j++) {
            long minCost = Long.MAX_VALUE;
            for (int i = 0; i < j; i++) {
                long candidate = dp[i] + pn[j] * (pc[j] - pc[i]) + (long) k * (totalCost - pc[i]);
                if (candidate < minCost) {
                    minCost = candidate;
                }
            }
            dp[j] = minCost;
        }

        return dp[n];
    }
}
