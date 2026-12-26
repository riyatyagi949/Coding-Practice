/*
 * ==========================================
 * PROBLEM STATEMENT: Toggle Light Bulbs
 * ==========================================
 * Given an array `bulbs` with values in `1..100`, toggle each listed bulb (initially
 * all off). Return a list of bulb numbers that end up on, sorted in ascending order.
 *
 * Constraints:
 * 1 <= bulbs.length <= 100
 * 1 <= bulbs[i] <= 100
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Boolean State Array)
 * ==========================================
 * - Approach:
 *   1. Maintain `isOn = new boolean[101]` (all `false` initially).
 *   2. For each `bulb` in `bulbs`, flip `isOn[bulb] = !isOn[bulb]`.
 *   3. Scan `i` from `1` to `100` and collect every `i` where `isOn[i]` is `true`
 *      into a `List<Integer>` (naturally ascending).
 *
 * - Complexity:
 *   - Time Complexity: O(n + B), where `n = bulbs.length` and `B = 100` (effectively O(n)).
 *   - Space Complexity: O(B) = O(1) auxiliary space excluding the output list.
 */

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];

        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }
        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                ans.add(i);
            }
        }
         return ans;
    }
}
