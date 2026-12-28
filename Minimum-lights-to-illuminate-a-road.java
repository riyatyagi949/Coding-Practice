/*
 * ==========================================
 * PROBLEM STATEMENT: Minimum Lights to Illuminate a Road
 * ==========================================
 * Given an array `lights` of length `n` representing positions `0 .. n - 1`:
 * - If `lights[i] = v > 0`, a working bulb at `i` illuminates `[max(0, i - v), min(n - 1, i + v)]`.
 * - If `lights[i] = 0`, no working bulb is at `i`.
 * You may install additional bulbs at any positions; each covers `[max(0, j - 1), min(n - 1, j + 1)]`.
 * Return the minimum number of additional bulbs needed so every position is illuminated.
 *
 * Constraints:
 * 1 <= n <= 10^5
 * 0 <= lights[i] <= n
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Difference Array + Greedy Gap Coverage)
 * ==========================================
 * - Approach:
 *   1. Build a difference array `diff` of size `n + 1` to mark initial coverage intervals
 *      `[max(0, i - v), min(n - 1, i + v)]` for every `lights[i] > 0`.
 *   2. Sweep `i` from `0` to `n - 1`, accumulating `coverage += diff[i]`.
 *   3. When `coverage == 0`, position `i` is dark. Install one additional bulb at `j = i + 1`
 *      (clamped to `n - 1`), which covers `[i, min(n - 1, i + 2)]`:
 *      - Increment `ans` and `coverage` (covering `i`).
 *      - Decrement `diff[Math.min(n, i + 3)]` so the extra coverage expires after `i + 2`.
 *
 * - Complexity:
 *   - Time Complexity: O(n) — single interval-marking pass and single sweep.
 *   - Space Complexity: O(n) for the difference array.
 */

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int radius = lights[i];
            if (radius > 0) {
                int left = Math.max(0, i - radius);
                int right = Math.min(n - 1, i + radius);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int addedBulbs = 0;
        int coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            if (coverage == 0) {
                // Place a new bulb at i + 1 to cover [i, i + 2] (clamped to road bounds).
                addedBulbs++;
                coverage++;
                int expireAt = Math.min(n, i + 3);
                diff[expireAt]--;
            }
        }

        return addedBulbs;
    }
}
