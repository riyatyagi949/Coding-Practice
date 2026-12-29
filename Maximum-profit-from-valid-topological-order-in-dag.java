/*
 * ==========================================
 * PROBLEM STATEMENT: Maximum Profit from Valid Topological Order in DAG
 * ==========================================
 * Given a DAG with `n` nodes (`n <= 22`), directed `edges` (`[u, v]` means `u` precedes `v`),
 * and node `score[i]`, pick a valid topological ordering where the `k`-th processed node
 * (1-indexed) contributes `score[i] * k`. Return the maximum total profit.
 *
 * Constraints:
 * 1 <= n <= 22
 * 1 <= score[i] <= 10^5
 * Input graph is guaranteed to be a DAG with no duplicate edges.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Bitmask DP over Topological Prefixes)
 * ==========================================
 * - Approach:
 *   1. Represent each node `v`'s prerequisites as a bitmask `prereq[v]` where bit `u` is
 *      set iff there is an edge `u -> v`.
 *   2. Let `dp[mask]` be the maximum profit achievable after processing the subset of
 *      nodes in `mask` (initialized to `-1`, with `dp[0] = 0`).
 *   3. Iterate `mask` from `0` to `(1 << n) - 1`. If `dp[mask] >= 0`, the next node to
 *      place gets 1-based position `pos = Integer.bitCount(mask) + 1`.
 *   4. For each unset node `i` whose prerequisites are already satisfied
 *      (`(mask & prereq[i]) == prereq[i]`), transition:
 *        dp[mask | (1 << i)] = max(dp[mask | (1 << i)], dp[mask] + score[i] * pos)
 *   5. Return `dp[(1 << n) - 1]`.
 *
 * - Complexity:
 *   - Time Complexity: O(n * 2^n + E) — `2^n` masks times up to `n` candidate transitions.
 *   - Space Complexity: O(2^n) for the `dp` array and `O(n)` for `prereq`.
 */

import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] < 0) 
            continue; 

            int pos = Integer.bitCount(mask) + 1;
            int rest = full ^ mask;

            while (rest != 0) {
                int bit = rest & -rest;
                rest ^= bit;
                int i = Integer.numberOfTrailingZeros(bit);

                if ((mask & pre[i]) == pre[i]) {
                    int next = mask | bit;
                    dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);
                }
            }
        }
        return dp[full];
    }
}
