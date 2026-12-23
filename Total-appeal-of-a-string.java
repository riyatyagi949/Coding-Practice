/*
 * ==========================================
 * PROBLEM STATEMENT: Total Appeal of A String
 * ==========================================
 * The appeal of a string is the number of distinct characters in it.
 * Given a string `s` of lowercase English letters, return the sum of the appeals
 * of all non-empty contiguous substrings of `s`.
 *
 * Constraints:
 * 1 <= s.length <= 10^5
 * `s` consists of lowercase English letters.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Last-Occurrence Contribution DP)
 * ==========================================
 * - Approach:
 *   1. Maintain `last[26]` initialized to `-1`, recording the most recent index where
 *      each character `'a'..'z'` appeared.
 *   2. Let `current` be the sum of appeals of all substrings ending at index `i - 1`.
 *      When extending every such substring by `s[i]`, the only new distinct character
 *      added to a substring `s[l..i]` is `s[i]` itself if `s[i]` does not already
 *      appear in `s[l..i-1]` — i.e., whenever `l > last[c]`.
 *   3. There are `i - last[c]` such starting indices `l`, so:
 *        current += i - last[c]
 *        last[c] = i
 *        total += current
 *   4. Accumulate `total` in `long` to avoid overflow.
 *
 * - Complexity:
 *   - Time Complexity: O(n), where `n = s.length()`.
 *   - Space Complexity: O(1) — fixed `last[26]` array.
 */

import java.util.Arrays;

class Solution {
    private static final int ALPHABET_SIZE = 26;

    public long appealSum(String s) {
        int[] last = new int[ALPHABET_SIZE];
        Arrays.fill(last, -1);

        long currentEndingAppeal = 0L;
        long totalAppeal = 0L;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';
            currentEndingAppeal += i - last[ch];
            last[ch] = i;
            totalAppeal += currentEndingAppeal;
        }

        return totalAppeal;
    }
}
