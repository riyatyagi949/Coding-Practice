/*
 * ==========================================
 * PROBLEM STATEMENT: Process Restricted Friend Requests
 * ==========================================
 * Given `n` people (`0` to `n - 1`), `restrictions` pairs `[xi, yi]` who cannot be friends
 * directly or indirectly, and sequential `requests` pairs `[uj, vj]`:
 * - A request is valid if merging `uj` and `vj`'s connected components does not place
 *   any restricted pair `[xi, yi]` into the same component (already in the same component
 *   is also valid).
 * - If valid, unite `uj` and `vj` for subsequent requests.
 * Return `boolean[] result` indicating whether each request succeeds.
 *
 * Constraints:
 * 2 <= n <= 1000
 * 0 <= restrictions.length <= 1000
 * 1 <= requests.length <= 1000
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Disjoint Set Union + Restriction Validation)
 * ==========================================
 * - Approach:
 *   1. Maintain a Disjoint Set Union (DSU) with path compression and union by rank
 *      representing connected friend groups.
 *   2. For each request `[u, v]`, find `rootU = find(u)` and `rootV = find(v)`.
 *   3. If `rootU != rootV`, scan `restrictions`: if one restricted endpoint's root equals
 *      `rootU` and the other's equals `rootV`, merging them would connect a restricted pair,
 *      so mark `canBeFriends = false`.
 *   4. If `canBeFriends` is `true`, call `union(u, v)` and record `true` in `result[i]`;
 *      otherwise record `false`.
 *
 * - Complexity:
 *   - Time Complexity: O(Q * R * alpha(n)), where `Q = requests.length`, `R = restrictions.length`,
 *     and `alpha` is the inverse Ackermann function.
 *   - Space Complexity: O(n) for `parent` and `rank` arrays (excluding the `O(Q)` output array).
 */

class Solution {
    int[] parent;
    int[] rank;

    int find(int x) {
        if (x == parent[x]) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    void union(int x, int y) {
        int xParent = find(x);
        int yParent = find(y);

        if (xParent == yParent) {
            return;
        }

        if (rank[xParent] > rank[yParent]) {
            parent[yParent] = xParent;
        } else if (rank[xParent] < rank[yParent]) {
            parent[xParent] = yParent;
        } else {
            parent[xParent] = yParent;
            rank[yParent]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            boolean canBeFriends = true;

            if (rootU != rootV) {
                for (int[] restriction : restrictions) {
                    int rootX = find(restriction[0]);
                    int rootY = find(restriction[1]);

                    if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                        canBeFriends = false;
                        break;
                    }
                }
            }

            if (canBeFriends) {
                union(u, v);
            }

            result[i] = canBeFriends;
        }

        return result;
    }
}
