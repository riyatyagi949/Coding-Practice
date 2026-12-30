/*
 * ==========================================
 * PROBLEM STATEMENT: Kth Distinct String in an Array
 * ==========================================
 * Given a string array `arr` and an integer `k`, return the `k`-th string that
 * appears exactly once in `arr`, preserving arrival order. If fewer than `k`
 * distinct strings exist, return `""`.
 *
 * Constraints:
 * 1 <= k <= arr.length <= 1000
 * 1 <= arr[i].length <= 5
 * `arr[i]` consists of lowercase English letters.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Two-Pass Frequency Map)
 * ==========================================
 * - Approach:
 *   1. First pass: count occurrences of every string in `arr` using a `HashMap`.
 *   2. Second pass: iterate `arr` in original order; for each string with count `1`,
 *      decrement `k`. Return the string as soon as `k == 0`.
 *   3. If the loop finishes, return `""`.
 *
 * - Complexity:
 *   - Time Complexity: O(n * L), where `n = arr.length` and `L <= 5` is average string length.
 *   - Space Complexity: O(n) for the frequency map.
 */

import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> mp = new HashMap<>();

        for (String str : arr) {
            mp.put(str, mp.getOrDefault(str, 0) + 1);
        }
        for (String str : arr) {
            if (mp.get(str) == 1) {
                k--;
            }
             if (k == 0) {
                return str;
            }
        }
         return "";
    }
}
