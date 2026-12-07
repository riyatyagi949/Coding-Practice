/*
 * ==========================================
 * PROBLEM STATEMENT: Minimum Number of Food Buckets to Feed the Hamsters
 * ==========================================
 * Given a 0-indexed string `hamsters` where `'H'` is a hamster and `'.'` is an empty
 * plot, food buckets can be placed only at `'.'` indices. A hamster at index `i` is fed
 * if a bucket is placed at `i - 1` or `i + 1`.
 * Return the minimum number of buckets needed to feed all hamsters, or `-1` if impossible.
 *
 * Constraints:
 * 1 <= hamsters.length <= 10^5
 * hamsters[i] is either 'H' or '.'.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Greedy Right-First Placement)
 * ==========================================
 * - Approach:
 *   1. Scan left-to-right with index `i`. When `hamsters.charAt(i) == 'H'`:
 *      - Prefer placing a bucket at `i + 1` (if `i + 1 < n` and `hamsters.charAt(i + 1) == '.'`).
 *        Placing at `i + 1` feeds both `i` and potentially `i + 2` (if `i + 2` has an `'H'`),
 *        so advance `i` by `3` (`i + 2` is already covered, and if `i + 2` is `'.'` it isn't a hamster).
 *      - Otherwise, fall back to placing a bucket at `i - 1` (if `i > 0` and
 *        `hamsters.charAt(i - 1) == '.'`), which feeds `i` and advances `i` by `1`.
 *      - If neither `i + 1` nor `i - 1` is `'.'`, hamster `i` cannot be fed, so return `-1`.
 *
 * - Complexity:
 *   - Time Complexity: O(n), where `n = hamsters.length()` (single linear pass).
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    // Bucket at i + 1 feeds hamster i and covers any hamster at i + 2
                    count++;
                    i += 3;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    // Bucket at i - 1 feeds hamster i
                    count++;
                    i += 1;
                } else {
                    return -1;
                }
            } else {
                i++;
            }
        }

        return count;
    }
}
