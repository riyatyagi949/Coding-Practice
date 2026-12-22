/*
 * ==========================================
 * PROBLEM STATEMENT: Minimum Deletions for At Most K Distinct Characters
 * ==========================================
 * Given a lowercase string `s` and an integer `k`, delete the minimum number of
 * characters so that the resulting string has at most `k` distinct characters.
 *
 * Constraints:
 * 1 <= s.length <= 16
 * 1 <= k <= 16
 * `s` consists only of lowercase English letters.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Greedy Frequency Pruning)
 * ==========================================
 * - Approach:
 *   1. Count the frequency of each character `'a'..'z'` in a `freq[26]` array.
 *   2. Collect all non-zero frequencies into a list (or count `distinct = nonZeroCount`).
 *      If `distinct <= k`, return `0`.
 *   3. Sort the non-zero frequencies in ascending order and sum the smallest
 *      `distinct - k` frequencies — removing those characters completely minimizes
 *      deletions while reducing distinct count to `k`.
 *
 * - Complexity:
 *   - Time Complexity: O(n + Sigma log Sigma), where `n = s.length()` and `Sigma = 26`
 *     (effectively O(n) for fixed alphabet).
 *   - Space Complexity: O(Sigma) = O(1) for the frequency array and sorted counts.
 */

import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        Arrays.sort(freq);

        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }
        return deletions;
    }
}
