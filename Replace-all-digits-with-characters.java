/*
 * ==========================================
 * PROBLEM STATEMENT: Replace All Digits with Characters
 * ==========================================
 * Given a 0-indexed string `s` with lowercase English letters at even indices and
 * digits (`'0'`-`'9'`) at odd indices, define `shift(c, x)` as the `x`-th character
 * after `c` (`(char) (c + x)`). For every odd index `i`, replace `s[i]` with
 * `shift(s[i - 1], s[i] - '0')` and return the resulting string.
 *
 * Constraints:
 * 1 <= s.length <= 100
 * `s` consists of lowercase English letters and digits.
 * shift(s[i - 1], s[i]) <= 'z' for all odd indices `i`.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Single Pass Character Array Shift)
 * ==========================================
 * - Approach:
 *   1. Convert `s` to a `char[]` buffer `chars` of length `n`.
 *   2. Step through odd indices `i = 1, 3, 5, ... < n`.
 *   3. Compute `shiftCount = chars[i] - '0'` and set `chars[i] = (char) (chars[i - 1] + shiftCount)`.
 *   4. Return `new String(chars)`.
 *
 * - Complexity:
 *   - Time Complexity: O(n), where `n = s.length()` (visits each odd index once).
 *   - Space Complexity: O(n) for the mutable `char[]` buffer and returned `String`.
 */

class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;

        for (int i = 1; i < n; i += 2) {
            int shiftCount = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + shiftCount);
        }

        return new String(chars);
    }
}
