/*
 * ==========================================
 * PROBLEM STATEMENT: Valid Arrangement of Pairs
 * ==========================================
 * Given a 0-indexed 2D array `pairs` where `pairs[i] = [start_i, end_i]`, arrange
 * all pairs so that `end_{i-1} == start_i` for every `1 <= i < pairs.length`.
 * A valid arrangement is guaranteed to exist. Return any valid arrangement.
 *
 * Constraints:
 * 1 <= pairs.length <= 10^5
 * pairs[i].length == 2
 * 0 <= start_i, end_i <= 10^9
 * start_i != end_i, no duplicate pairs.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Hierholzer's Algorithm for Eulerian Path)
 * ==========================================
 * - Approach:
 *   1. Model each pair `[u, v]` as a directed edge `u -> v`. Arranging all pairs
 *      contiguously is equivalent to finding a directed Eulerian path that traverses
 *      every edge once.
 *   2. Compute `indegree` and `outdegree` for each node. In a directed Eulerian path,
 *      the unique start node (if not a pure circuit) satisfies `outdegree[u] - indegree[u] == 1`.
 *      If every node has `outdegree == indegree`, any node with outgoing edges (such as
 *      `pairs[0][0]`) can start the circuit.
 *   3. Run Hierholzer's algorithm (using an explicit stack to avoid deep recursion overhead
 *      on `10^5` edges): advance along unused outgoing edges, and when a node has no
 *      outgoing edges left, append it to `eulerPath` and pop.
 *   4. Reverse `eulerPath` to obtain the forward vertex sequence `[v_0, v_1, ..., v_m]`
 *      and emit `[v_i, v_{i+1}]` for each step.
 *
 * - Complexity:
 *   - Time Complexity: O(V + E), where `E = pairs.length` and `V <= 2 * E` is the number
 *     of distinct vertices (`ArrayList.remove(size - 1)` is `O(1)` amortized).
 *   - Space Complexity: O(V + E) for the adjacency map, degree maps, stack, and output.
 */

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] edge : pairs) {
            int u = edge[0];
            int v = edge[1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        int startNode = pairs[0][0];
        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);
            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        List<Integer> eulerPath = new ArrayList<>(pairs.length + 1);
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            List<Integer> neighbors = adj.get(curr);

            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.remove(neighbors.size() - 1);
                stack.push(next);
            }
            else {
                eulerPath.add(stack.pop());
            }
        }

        Collections.reverse(eulerPath);

        int m = eulerPath.size() - 1;
        int[][] result = new int[m][2];
        for (int i = 0; i < m; i++) {
            result[i][0] = eulerPath.get(i);
            result[i][1] = eulerPath.get(i + 1);
        }

        return result;
    }
}
