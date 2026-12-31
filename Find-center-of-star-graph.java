/*
 * ==========================================
 * PROBLEM STATEMENT: Find Center of Star Graph
 * ==========================================
 * Given `edges` of a valid undirected star graph with `n` nodes (`n >= 3`), where
 * one center node connects to all other `n - 1` nodes, return the center node.
 *
 * Constraints:
 * 3 <= n <= 10^5
 * edges.length == n - 1
 * 1 <= ui, vi <= n, ui != vi
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Common Endpoint Check)
 * ==========================================
 * - Approach:
 *   1. In a valid star graph (`n >= 3`), the center node must appear in every edge.
 *   2. Compare the two endpoints of `edges[0]` against `edges[1]`.
 *   3. If `edges[0][0]` equals either endpoint of `edges[1]`, return `edges[0][0]`;
 *      otherwise return `edges[0][1]`.
 *
 * - Complexity:
 *   - Time Complexity: O(1) — inspects only the first two edges.
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    public int findCenter(int[][] edges) {
        int u = edges[0][0];
        int v = edges[0][1];

        if (u == edges[1][0] || u == edges[1][1]) {
            return u;
        }
        return v;
    }
}
