/*
 * ==========================================
 * PROBLEM STATEMENT: Replace Elements in an Array
 * ==========================================
 * Given a 0-indexed array `nums` of `n` distinct positive integers and `m`
 * operations where `operations[i] = [oldVal, newVal]`, replace `oldVal` with `newVal`
 * in `nums` for each operation (`oldVal` is guaranteed to exist in `nums`, and
 * `newVal` is guaranteed not to exist in `nums` at the time of the operation).
 * Return the resulting array after all operations.
 *
 * Constraints:
 * 1 <= n, m <= 10^5
 * All values in `nums` are distinct.
 * 1 <= nums[i], operations[i][0], operations[i][1] <= 10^6
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Direct Value-to-Index Array Lookup)
 * ==========================================
 * - Approach:
 *   1. Since all values are positive integers up to `10^6`, allocate a `pos` array of
 *      size `1_000_001` mapping each current value `val` to its index in `nums`
 *      (`pos[nums[i]] = i`).
 *   2. For each `[oldVal, newVal]` in `operations`:
 *      - Look up `idx = pos[oldVal]`.
 *      - Update `nums[idx] = newVal`.
 *      - Set `pos[newVal] = idx` and clear `pos[oldVal] = -1`.
 *   3. Return the updated `nums` array directly.
 *
 * - Complexity:
 *   - Time Complexity: O(n + m) — `O(n)` to index `nums` and `O(m)` to apply operations
 *     in `O(1)` time per step without boxing overhead.
 *   - Space Complexity: O(U), where `U = 10^6` is the value domain bound (`~4 MB` for `pos`).
 */

import java.util.Arrays;

class Solution {
    private static final int MAX_VAL = 1_000_000;

    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[MAX_VAL + 1];
        Arrays.fill(pos, -1);

        for (int i = 0; i < nums.length; i++) {
            pos[nums[i]] = i;
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            int idx = pos[oldVal];

            nums[idx] = newVal;
            pos[newVal] = idx;
            pos[oldVal] = -1;
        }

        return nums;
    }
}
