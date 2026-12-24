/*
 * ==========================================
 * PROBLEM STATEMENT: Bulb Switcher
 * ==========================================
 * Given `n` bulbs initially off, perform `n` rounds where round `i` (`1 <= i <= n`)
 * toggles every `i`-th bulb. Return the number of bulbs that remain on after `n` rounds.
 *
 * Constraints:
 * 0 <= n <= 10^9
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Number Theory — Perfect Squares Count)
 * ==========================================
 * - Approach:
 *   1. Bulb `k` (`1 <= k <= n`) is toggled in round `i` iff `i` divides `k`.
 *   2. Since it starts off, it ends on iff it is toggled an odd number of times — i.e.,
 *      `k` has an odd number of positive divisors.
 *   3. Divisors pair up as `(d, k / d)` except when `d == k / d`, so `k` has an odd
 *      number of divisors iff `k` is a perfect square.
 *   4. The count of perfect squares in `[1, n]` is `floor(sqrt(n))`, which is
 *      `(int) Math.sqrt(n)`.
 *
 * - Complexity:
 *   - Time Complexity: O(1) — single square-root evaluation.
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
