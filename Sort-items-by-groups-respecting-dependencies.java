/*
 * ==========================================
 * PROBLEM STATEMENT: Sort Items by Groups Respecting Dependencies
 * ==========================================
 * There are `n` items belonging to `0..m-1` groups (`group[i] == -1` means no group;
 * a group may have no items). Given `beforeItems[i]` listing items that must appear
 * before item `i`, return a valid ordering of all `n` items such that:
 * 1. Items in the same group appear contiguously.
 * 2. Every precedence relation `prev -> i` is respected.
 * Return an empty array if no valid ordering exists.
 *
 * Constraints:
 * 1 <= m <= n <= 3 * 10^4
 * group.length == beforeItems.length == n
 * -1 <= group[i] <= m - 1
 * i != beforeItems[i][j], no duplicates in beforeItems[i]
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Two-Level Topological Sort - Kahn's Algorithm)
 * ==========================================
 * - Approach:
 *   1. Assign each ungrouped item (`group[i] == -1`) its own unique group ID `m++` so
 *      every item belongs to a distinct group and does not block other `-1` items.
 *   2. Build two directed graphs:
 *      - Item graph (`0..n-1`): edge `prev -> i` for each `prev` in `beforeItems[i]`.
 *      - Group graph (`0..m-1`): edge `group[prev] -> group[i]` whenever `group[prev] != group[i]`.
 *   3. Run Kahn's topological sort on both graphs. If either has a cycle (sorted size < node count),
 *      return an empty `int[0]`.
 *   4. Bucket items from `itemOrder` into their respective groups (`groupToItemsInOrder`),
 *      preserving relative item-dependency order within each group.
 *   5. Concatenate the buckets following `groupOrder` to form the final `int[n]` answer.
 *
 * - Complexity:
 *   - Time Complexity: O(V + E), where `V = n + m` and `E` is the total number of
 *     dependency edges across items and groups.
 *   - Space Complexity: O(V + E) for adjacency lists, indegree arrays, queues, and output lists.
 */

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Give each ungrouped item its own synthetic group ID so it stays contiguous with itself
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>(m);
        int[] groupIndegree = new int[m];
        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            int currGroup = group[i];
            for (int prev : beforeItems.get(i)) {
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);
        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        List<List<Integer>> groupToItemsInOrder = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            groupToItemsInOrder.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupToItemsInOrder.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            for (int item : groupToItemsInOrder.get(grp)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> adj, int[] indegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(totalNodes);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : adj.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == totalNodes ? order : new ArrayList<>();
    }
}
