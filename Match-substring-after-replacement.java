/*
 * ==========================================
 * PROBLEM STATEMENT: Match Substring After Replacement
 * ==========================================
 * Given strings `s` and `sub` (`1 <= sub.length <= s.length <= 5000`) and `mappings`
 * (`mappings[i] = [old_i, new_i]`), each character in `sub` may be replaced at most
 * once using an allowed `(old_i -> new_i)` pair (or kept as-is).
 * Return `true` if `sub` can become a contiguous substring of `s`, else `false`.
 *
 * Constraints:
 * 1 <= sub.length <= s.length <= 5000
 * 0 <= mappings.length <= 1000
 * Characters are uppercase/lowercase English letters and digits.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Boolean Lookup Table + Sliding Window Check)
 * ==========================================
 * - Approach:
 *   1. Build a `128 x 128` boolean table `canReplace[oldCh][newCh]` where `canReplace[c][c] = true`
 *      for every ASCII character `c` (zero replacement is allowed) and `canReplace[old][new] = true`
 *      for every pair in `mappings`.
 *   2. Since each index `j` of `sub` can be replaced independently at most once, `sub`
 *      matches a substring of `s` starting at index `i` (`0 <= i <= s.length - sub.length`)
 *      if and only if for every `0 <= j < sub.length`,
 *      `canReplace[sub.charAt(j)][s.charAt(i + j)]` is `true`.
 *   3. Check all starting positions `i`; return `true` on the first full window match,
 *      or `false` if none exists.
 *
 * - Complexity:
 *   - Time Complexity: O(M + (n - m + 1) * m), where `n = s.length()`, `m = sub.length()`,
 *     and `M = mappings.length` (at most `5000 * 5000 = 2.5 * 10^7` simple boolean checks).
 *   - Space Complexity: O(1) — fixed `128 x 128` boolean matrix (`16 KB`).
 */

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canReplace = new boolean[128][128];
        for (int c = 0; c < 128; c++) {
            canReplace[c][c] = true;
        }
        for (char[] pair : mappings) {
            canReplace[pair[0]][pair[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char subCh = sub.charAt(j);
                char sCh = s.charAt(i + j);
              
                if (!canReplace[subCh][sCh]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}
