/*
 * ==========================================
 * PROBLEM STATEMENT: Traffic Signal Color
 * ==========================================
 * Given an integer `timer` representing remaining time on a traffic signal:
 * - `timer == 0` -> `"Green"`
 * - `timer == 30` -> `"Orange"`
 * - `30 < timer <= 90` -> `"Red"`
 * - Otherwise -> `"Invalid"`
 *
 * Constraints:
 * 0 <= timer <= 1000
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Direct Conditional Dispatch)
 * ==========================================
 * - Approach:
 *   Evaluate the exact threshold rules in order and return the matching signal color,
 *   falling back to `"Invalid"` for any other value.
 *
 * - Complexity:
 *   - Time Complexity: O(1) — constant-time comparisons.
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }
        if (timer == 30) {
            return "Orange";
        }
        if (timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }
}
