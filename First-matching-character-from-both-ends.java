/*
 * ==========================================
 * PROBLEM STATEMENT: First Matching Character From Both Ends
 * ==========================================
 * Given a string `s` of length `n` consisting of lowercase English letters,
 * return the smallest index `i` (`0 <= i < n`) such that `s[i] == s[n - i - 1]`.
 * If no such index exists, return `-1`.
 *
 * Constraints:
 * 1 <= n == s.length <= 100
 * `s` consists of lowercase English letters.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Linear Left-to-Right Scan)
 * ==========================================
 * - Approach:
 *   1. Iterate `i` from `0` to `n - 1` in increasing order so the first match found
 *      is guaranteed to be the smallest index `i`.
 *   2. At each step `i`, compare `s.charAt(i)` with `s.charAt(n - i - 1)`.
 *      Note that when `i > n / 2`, `n - i - 1` is an earlier index `< i` that has
 *      already been checked, so scanning up to `n - 1` (or `n / 2`) yields the exact
 *      same first matching `i`.
 *   3. Return `i` on the first match, or `-1` if no index satisfies the condition.
 *
 * - Complexity:
 *   - Time Complexity: O(n) — at most `n` character comparisons.
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
