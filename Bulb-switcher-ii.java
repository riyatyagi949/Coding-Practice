/*
 * ==========================================
 * PROBLEM STATEMENT: Bulb Switcher II
 * ==========================================
 * Given `n` bulbs initially ON (1..n) and 4 buttons:
 * - Button 1: flip all bulbs
 * - Button 2: flip even-numbered bulbs (2, 4, 6, ...)
 * - Button 3: flip odd-numbered bulbs (1, 3, 5, ...)
 * - Button 4: flip bulbs with label 3k + 1 (1, 4, 7, ...)
 * Perform exactly `presses` button presses and return the number of distinct bulb
 * configurations achievable.
 *
 * Constraints:
 * 1 <= n <= 1000
 * 0 <= presses <= 1000
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (State-Space Symmetry / Parity Reduction)
 * ==========================================
 * - Approach:
 *   1. Button toggles are commutative and idempotent modulo 2: pressing a button twice
 *      cancels out, and Button 1 equals (Button 2 XOR Button 3).
 *   2. Every bulb's state depends only on the parity of the buttons affecting it,
 *      and all bulbs beyond index 6 repeat the pattern of the first 6 bulbs
 *      (lcm(1, 2, 2, 3) = 6). Thus we only need to consider `m = min(n, 6)`.
 *   3. Small cases:
 *      - `presses == 0`: only 1 state (all ON).
 *      - `n == 1`: 2 states for `presses >= 1` (ON or OFF).
 *      - `n == 2`:
 *          - `presses == 1`: 3 states ([0,0], [1,0], [0,1]).
 *          - `presses >= 2`: 4 states (all 2-bit combinations).
 *      - `n >= 3`:
 *          - `presses == 1`: 4 states ([0,0,0], [1,0,1], [0,1,0], [0,1,1]).
 *          - `presses == 2`: 7 states.
 *          - `presses >= 3`: 8 states (all 3-bit basis combinations over {b1, b2, b3, b4}).
 *
 * - Complexity:
 *   - Time Complexity: O(1) — constant-time branch evaluation.
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) {
            return 1;
        }
        if (n == 1) {
            return 2;
        }
        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }
        // n >= 3
        if (presses == 1) {
            return 4;
        }
        return presses == 2 ? 7 : 8;
    }
}
