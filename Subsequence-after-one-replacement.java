/*
 * ==========================================
 * PROBLEM STATEMENT: Subsequence After One Replacement
 * ==========================================
 * Given two strings `s` and `t` of lowercase English letters, you may choose at most one
 * index in `s` and replace its character with any lowercase English letter.
 * Return `true` if `s` can become a subsequence of `t`, and `false` otherwise.
 *
 * Constraints:
 * 1 <= s.length, t.length <= 10^5
 * `s` and `t` consist only of lowercase English letters.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Prefix + Suffix Matching with One Wildcard)
 * ==========================================
 * - Approach:
 *   1. If `s.length() > t.length()`, `s` cannot be a subsequence of `t` even after a
 *      replacement, so return `false`.
 *   2. Precompute `rightmostStart[i]` for `0 <= i <= n` (`n = s.length()`, `m = t.length()`):
 *      the largest starting index in `t` from which the suffix `s[i..n-1]` can be matched
 *      as a subsequence of `t`, or `-1` if impossible (`rightmostStart[n] = m`).
 *      Scan `i` from `n - 1` down to `0` using a pointer `j` starting at `m - 1`: find
 *      the rightmost `j` with `t.charAt(j) == s.charAt(i)`, set `rightmostStart[i] = j`, and
 *      decrement `j` for the next character to the left.
 *   3. Check if zero replacements already suffice (`rightmostStart[0] != -1`).
 *   4. Otherwise, iterate `i` from `0` to `n - 1` treating index `i` as the single replaced
 *      character:
 *      - Any character after index `i` (`s[i + 1..n-1]`) must start at or after
 *        `earliestEnd + 1` in `t`, where `earliestEnd` is the earliest index in `t` where
 *        `s[0..i-1]` has been matched (`-1` initially).
 *      - Check `rightmostStart[i + 1] != -1 && earliestEnd + 1 <= rightmostStart[i + 1]`
 *        (note that `earliestEnd + 1 <= m` holds whenever `earliestEnd < m` and
 *        `rightmostStart[i + 1] <= m - 1` for `i + 1 < n`, or `rightmostStart[n] = m` when
 *        `i == n - 1` provided `earliestEnd < m`).
 *      - Advance `earliestEnd` to match `s.charAt(i)` in `t` for subsequent iterations; if no
 *        match exists for `s.charAt(i)`, no further prefix extensions are possible.
 *
 * - Complexity:
 *   - Time Complexity: O(n + m) — both the backward suffix pass and forward prefix scan
 *     move their `t` pointers monotonically across `0..m-1`.
 *   - Space Complexity: O(n) for the `rightmostStart` array of size `n + 1`.
 */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) {
            return false;
        }

        int a = -1;
        int b = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            // Find the next occurrence of ch using pointer b.
            while (b + 1 < m && t.charAt(b + 1) != ch) {
                b++;
            }
            b = Math.min(a + 1, b + 1);

            // Find the next occurrence of ch using pointer a.
            while (a + 1 < m && t.charAt(a + 1) != ch) {
                a++;
            }
            a++;

            if (b >= m) {
                return false;
            }
        }

        return true;
    }
}
