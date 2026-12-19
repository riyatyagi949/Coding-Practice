/*
 * ==========================================
 * PROBLEM STATEMENT: Check If String Is a Prefix of Array
 * ==========================================
 * Given a string `s` and an array of strings `words`, determine whether `s` can be
 * formed by concatenating the first `k` strings of `words` for some positive integer
 * `k` (`1 <= k <= words.length`).
 *
 * Constraints:
 * 1 <= words.length <= 100
 * 1 <= words[i].length <= 20
 * 1 <= s.length <= 1000
 * `words[i]` and `s` consist only of lowercase English letters.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Incremental Prefix Comparison)
 * ==========================================
 * - Approach:
 *   1. Maintain `prefixLen = 0`, representing how many characters of `s` have been
 *      matched so far by concatenating `words[0..i-1]`.
 *   2. Iterate through each `word` in `words`:
 *      - If `prefixLen + word.length() > s.length()`, concatenating `word` would
 *        overshoot `s`, so no prefix concatenation can equal `s` -> return `false`.
 *      - Check whether `s.startsWith(word, prefixLen)`. If not, return `false`.
 *      - Advance `prefixLen += word.length()`.
 *      - If `prefixLen == s.length()`, we matched `s` with a non-empty prefix of
 *        `words` -> return `true`.
 *   3. If the loop ends with `prefixLen < s.length()`, return `false`.
 *
 * - Complexity:
 *   - Time Complexity: O(n), where `n = s.length()` (each character of `s` is compared
 *     at most once across the prefix words).
 *   - Space Complexity: O(1) auxiliary space (no intermediate `StringBuilder` allocation).
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int prefixLen = 0;

        for (String word : words) {
            int len = word.length();
            if (prefixLen + len > n || !s.startsWith(word, prefixLen)) {
                return false;
            }

            prefixLen += len;
            if (prefixLen == n) {
                return true;
            }
        }

        return false;
    }
}
