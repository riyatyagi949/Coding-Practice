/*
 * ==========================================
 * PROBLEM STATEMENT: Smallest String With Swaps
 * ==========================================
 * Given a string `s` and a list of index swap pairs `pairs` where `pairs[i] = [a, b]`,
 * you may swap characters at any pair in `pairs` any number of times.
 * Return the lexicographically smallest string achievable.
 *
 * Constraints:
 * 1 <= s.length <= 10^5
 * 0 <= pairs.length <= 10^5
 * 0 <= pairs[i][0], pairs[i][1] < s.length
 * `s` contains only lowercase English letters.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Disjoint Set Union + Component Sorting)
 * ==========================================
 * - Approach:
 *   1. Swapping is transitive: if `(a, b)` and `(b, c)` can be swapped, any character in
 *      the connected component of indices can reach any index in that same component.
 *   2. Build a Disjoint Set Union (DSU) over indices `0..n-1` using path compression and
 *      union by rank for each pair `[a, b]`.
 *   3. Group indices by their DSU root (`find(i)`). Because iterating `i` from `0` to `n - 1`
 *      inserts indices into each component list in ascending order, each list already holds
 *      the sorted target positions for that component.
 *   4. Collect the characters belonging to each component, sort them in ascending lexicographical
 *      order, and place them back into the component's sorted indices.
 *
 * - Complexity:
 *   - Time Complexity: O(n log n + (n + m) * alpha(n)), where `n = s.length`, `m = pairs.length`,
 *     and `alpha` is the inverse Ackermann function. Sorting all characters across components
 *     takes `O(n log n)` total.
 *   - Space Complexity: O(n) for DSU arrays, component index lists, and character buffers.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    private int[] parent;
    private int[] rank;

    private int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX == rootY) {
            return;
        }
        if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Indices added in ascending order of i stay sorted per component
        Map<Integer, List<Integer>> componentIndices = new HashMap<>();
        for (int i = 0; i < n; i++) {
            componentIndices.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }

        char[] result = s.toCharArray();

        for (List<Integer> indices : componentIndices.values()) {
            List<Character> chars = new ArrayList<>(indices.size());
            for (int idx : indices) {
                chars.add(result[idx]);
            }
            Collections.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }
}
