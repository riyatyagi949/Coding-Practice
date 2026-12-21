/*
 * ==========================================
 * PROBLEM STATEMENT: Check if an Original String Exists Given Two Encoded Strings
 * ==========================================
 * Given two encoded strings `s1` and `s2` containing lowercase English letters and
 * digits `1-9` (consecutive digit runs have length at most 3), determine whether there
 * exists an original lowercase string that could be encoded as both `s1` and `s2`.
 *
 * Constraints:
 * 1 <= s1.length, s2.length <= 40
 * Consecutive digit count <= 3.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Memoized DFS with Balance State)
 * ==========================================
 * - Approach:
 *   1. Use memoized recursion `solve(i, j, diff)` where `i` and `j` index `s1` and `s2`,
 *      and `diff = (unmatched letters consumed from s1) - (unmatched letters consumed from s2)`,
 *      offset by `OFFSET = 1000` so array indices stay non-negative.
 *   2. Base case: when `i == n && j == m`, return `diff == OFFSET`.
 *   3. Transitions:
 *      - Parse any multi-digit prefix starting at `i` in `s1` (length <= 3, so `num < 1000`)
 *        and advance `(k + 1, j, diff + num)`.
 *      - Parse any multi-digit prefix starting at `j` in `s2` and advance
 *        `(i, k + 1, diff - num)`.
 *      - If `diff == OFFSET` and both `s1[i]` and `s2[j]` are equal letters, advance both.
 *      - If `diff < OFFSET` and `s1[i]` is a letter, consume it to absorb one unit of `s2`'s
 *        lead (`diff + 1`).
 *      - If `diff > OFFSET` and `s2[j]` is a letter, consume it to absorb one unit of `s1`'s
 *        lead (`diff - 1`).
 *
 * - Complexity:
 *   - Time Complexity: O(n * m * D), where `n, m <= 40` and `D` is the reachable balance
 *     range (`~2000` in the worst-case table, much smaller in practice).
 *   - Space Complexity: O(n * m * D) for the `Boolean[][][]` memoization table plus
 *     recursion stack depth `O(n + m)`.
 */

class Solution {
    Boolean[][][] dp;
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        dp = new Boolean[n + 1][m + 1][2001];

        return solve(s1, s2, 0, 0, 1000);
    }
    private boolean solve(String s1, String s2, int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }
         if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }
        int balance = diff - 1000;
        int num = 0;

        for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
            num = num * 10 + (s1.charAt(k) - '0');

            if (solve(s1, s2, k + 1, j,  diff + num)) {
                return dp[i][j][diff] = true;
            }
        }
        num = 0;

        for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
             num = num * 10 + (s2.charAt(k) - '0');

            if (solve(s1, s2, i, k + 1, diff - num)) {
                return dp[i][j][diff] = true;
            }
        }
        if (balance == 0 && i < s1.length()  && j < s2.length() && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j)) && s1.charAt(i) == s2.charAt(j)) {

            if (solve(s1, s2, i + 1, j + 1, diff)) {
                return dp[i][j][diff] = true;
            }
        }
        if (balance < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
             if (solve(s1, s2, i + 1, j, diff + 1)) {
                return dp[i][j][diff] = true;
            }
        }
        if (balance > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
             if (solve(s1, s2, i, j + 1, diff - 1)) {
                return dp[i][j][diff] = true;
            }
        }
        return dp[i][j][diff] = false;
    }
}

