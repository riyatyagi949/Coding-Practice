/*
 * ==========================================
 * PROBLEM STATEMENT: Resulting String After Adjacent Removals
 * ==========================================
 * Given a string `s` of lowercase English letters, repeatedly remove the leftmost
 * pair of adjacent characters that are consecutive in the circular alphabet
 * (e.g., `'a'` and `'b'`, `'b'` and `'a'`, or `'a'` and `'z'` / `'z'` and `'a'`),
 * shifting remaining characters left until no such adjacent pair exists.
 * Return the final resulting string.
 *
 * Constraints:
 * 1 <= s.length <= 10^5
 * `s` consists only of lowercase English letters.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Monotonic / Adjacent-Cancellation Stack)
 * ==========================================
 * - Approach:
 *   1. Two characters `c1` and `c2` are consecutive in the circular 26-letter alphabet
 *      when `diff = Math.abs(c1 - c2)` equals `1` or `25`.
 *   2. Scan `s` from left to right using a `StringBuilder` as a character stack:
 *      - If the stack is non-empty and `areConsecutive(stack.peek(), ch)` is `true`,
 *        pop the top character instead of pushing `ch` (simulating immediate removal and
 *        left shift of subsequent characters).
 *      - Otherwise, push `ch` onto the stack.
 *   3. Because every valid removal cancels an adjacent pair in left-to-right order and
 *      exposes the new left neighbor on top of the stack, processing once left-to-right
 *      produces the unique final string without repeated shifts.
 *
 * - Complexity:
 *   - Time Complexity: O(n), where `n = s.length()`, as each character is pushed and at
 *     most popped once.
 *   - Space Complexity: O(n) for the stack buffer and returned string.
 */

class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder stack = new StringBuilder(n);

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int len = stack.length();

            if (len > 0 && areConsecutive(stack.charAt(len - 1), ch)) {
                stack.deleteCharAt(len - 1);
            } else {
                stack.append(ch);
            }
        }

        return stack.toString();
    }

    private boolean areConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}
