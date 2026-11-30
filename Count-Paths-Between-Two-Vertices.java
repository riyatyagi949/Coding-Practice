/*
 * ==========================================
 * PROBLEM STATEMENT: Count Paths Between Two Vertices
 * ==========================================
 * Given a Directed Acyclic Graph (DAG) with `V` vertices (`0` to `V - 1`) represented
 * by adjacency list `adj`, and two distinct vertices `u` and `v`, return the total
 * number of distinct directed paths from `u` to `v` modulo 10^9 + 7.
 *
 * Constraints:
 * 2 <= adj.size() <= 5 * 10^4
 * 0 <= adj[i][j], u, v < adj.size()
 * u != v
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (DFS + Memoization on DAG)
 * ==========================================
 * - Approach:
 *   1. Because the graph is a DAG, there are no cycles, so every path from `u` to `v`
 *      is simple and the number of paths satisfies the recurrence:
 *      `ways(curr) = 1` if `curr == v`, else `sum_{next in adj[curr]} ways(next) mod MOD`.
 *   2. Maintain a `dp` array of size `V` initialized to `-1` to memoize `ways(curr)`
 *      and avoid recomputing overlapping subproblems in DAGs with diamond/branching paths.
 *   3. Use an explicit recursion stack or safe `long` accumulation with `% 1_000_000_007L`
 *      to prevent overflow; cast the final result to `int`.
 *
 * - Complexity:
 *   - Time Complexity: O(V + E) — each vertex and directed edge is processed once
 *     thanks to memoization on the DAG.
 *   - Space Complexity: O(V) for the `dp` array and recursion call stack.
 */

import java.util.ArrayList;
import java.util.Arrays;

class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        long[] dp = new long[n];
        Arrays.fill(dp, -1L);
        return (int) dfs(u, v, adj, dp);
    }

    private long dfs(int curr, int dest, ArrayList<ArrayList<Integer>> adj, long[] dp) {
        if (curr == dest) {
            return 1L;
        }
        if (dp[curr] != -1L) {
            return dp[curr];
        }

        long totalPaths = 0L;
        for (int next : adj.get(curr)) {
            totalPaths = (totalPaths + dfs(next, dest, adj, dp)) % MOD;
        }

        dp[curr] = totalPaths;
        return totalPaths;
    }
}
