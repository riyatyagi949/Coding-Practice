/*
 * ==========================================
 * PROBLEM STATEMENT: Second Largest Digit in a String
 * ==========================================
 * Given an alphanumeric string `s`, return the second largest distinct numerical
 * digit (`0-9`) present in `s`, or `-1` if no such digit exists.
 *
 * Constraints:
 * 1 <= s.length <= 500
 * `s` consists of only lowercase English letters and digits.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Single-Pass Top-Two Tracking)
 * ==========================================
 * - Approach:
 *   1. Maintain `largest = -1` and `secondLargest = -1`.
 *   2. Scan each character `c` of `s`. If `c` is a digit, parse `d = c - '0'`:
 *      - If `d > largest`: shift `secondLargest = largest`, then set `largest = d`.
 *      - Else if `d < largest && d > secondLargest`: set `secondLargest = d`.
 *      - Duplicate digits equal to `largest` or `secondLargest` are naturally ignored.
 *   3. Return `secondLargest`.
 *
 * - Complexity:
 *   - Time Complexity: O(n), where `n = s.length()`.
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                int digit = c - '0';
                if (digit > largest) {
                    secondLargest = largest;
                    largest = digit;
                } else if (digit < largest && digit > secondLargest) {
                    secondLargest = digit;
                }
            }
        }

        return secondLargest;
    }
}
